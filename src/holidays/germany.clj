(ns holidays.germany
  (:require [java-time.api :as jt]
            [easter-day :as ed]))

(defn holidays [year state]
  (let [easter (ed/easter-sunday year)
        easter-day (jt/local-date year (:month easter) (:day easter))]
      (hash-map
       :new-years-day {:name "new-years-day"
        :date (jt/local-date year 1 1)
        :valid true}
       :epiphany {:name "epiphany"
                  :date (jt/local-date year 1 6)
                  :valid (#{:bw :by :st} state)}
       :int-womens-day {:name "int-womens-day"
                        :date (jt/local-date year 3 8)
                        :valid (or (and (= state :be) (>= year 2019))
                                   (and (= state :mv) (>= year 2023)))}
       :good-friday {:name "good-friday"
                     :date (jt/minus easter-day (jt/days 2))
                     :valid true}
       :easter-sunday {:name "easter-sunday"
                       :date easter-day
                       :valid (= state :bb)}                        ;; rather useless, but it is an officale holiday at least in bb
       :easter-monday {:name "easter-monday"
                       :date (jt/plus easter-day (jt/days 1))
                       :valid true}
       :labor-day {:name "labor-day"
                   :date (jt/local-date year 5 1)
                   :valid true}
       :libernation-ns-day {:name "liberation-ns-day"
                            :date (jt/local-date year 05 8)
                            :valid (and (= state :be) (= year 2020))}
       :ascension-day {:name "ascension-day"
                       :date (jt/plus easter-day (jt/days 39))
                       :valid true}                                 ;; 39 days after easter sunday
       :whit-sunday {:name "whit-sunday"
                     :date (jt/plus easter-day (jt/days 49))
                     :valid (= state :bb)}                        ;; 7 * 7 (seven weeks after easter sunday), it is an official holiday
       :whit-modnay {:name "whit-monday"
                     :date (jt/plus easter-day (jt/days 50))
                     :valid true}
       :corpus-christi {:name "corpus-christi"
                        :date (jt/plus easter-day (jt/days 60))
                        :valid (#{:bw :by :he :nw :rp :sl} state)}
       :augsburg-peace {:name "augsburg-peace"
                        :date (jt/local-date year 8 8)
                        :valid nil}                                  ;; only in Augsburg, not added to any state but can be added on demand, eg. (pp/pprint (filter #(= (:name %) "augsburg-peace") (all-holidays 2023 :be)))
       :assumption-day {:name "assumption-day"
                        :date (jt/local-date year 8 15)
                        :valid (= state :sl)}
       :world-children-day {:name "world-children-day"
                            :date (jt/local-date year 9 20)
                            :valid (and (= state :th) (>= year 2019))}
       :reunification-day {:name "reunification-day"
                           :date (jt/local-date year 10 3)
                           :valid true}
       :reformation-day {:name "reformation-day"
                         :date (jt/local-date year 10 31)
                         :valid (or (#{:bb :mv :sn :st :th} state)
                                    (and (#{:hb :sh :ni :hh} state) (>= year 2018))
                                    (= year 2018))}
       :all-saints-day {:name "all-saints-day"
                        :date (jt/local-date year 11 1)
                        :valid (#{:bw :by :nw :rp :sl} state)}
       :penance-day {:name "penance-day"
                     :date (jt/adjust (jt/local-date year 11 23) :previous-day-of-week :wednesday)
                     :valid (or (and (<= year 1994) (#{:bw :by :hb :he :hh :ni :nw :rp :sh :sl} state))
                                (= state :sn))}
       :christmas-day {:name "christmas-day"
                       :date (jt/local-date year 12 25)
                       :valid true}
       :boxing-day {:name "boxing-day"
                    :date (jt/local-date year 12 26)
                    :valid true}
       )
      )
    )

(defn valid-holidays
  ([holis]
   (into {} (filter #(-> % val (:valid)) holis)))
  ([year state]
    (valid-holidays (holidays year state))))

(defn holidays-by-name
  ([year state name]
    (holidays-by-name name (holidays year state)))
  ([name holis]
   (filter #(-> % val (= :name name)) holis)))

(defn dates
  ([holis]
   (map (fn [[k v]] (jt/format "yyyy-MM-dd" (get v :date))) holis))
   )
