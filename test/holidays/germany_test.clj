(ns holidays.germany-test
  (:require
   [clojure.test :refer [deftest is]]
   [holidays.germany :as subject]
   [java-time.api :as jt]))

(deftest holidays-test
  (doseq [state [:bb :bw :by :hb :he :hh :mv :ni :nw :rp :sh :sl :sn :st :th]]
        (is (= 21 (count (subject/holidays 2023 state))))))

(deftest valid-holidays-test
  (is (= 12 (count (subject/valid-holidays 2023 :bb))))
  (is (= 10 (count (subject/valid-holidays 2023 :he))))
  (is (= 12 (count (subject/valid-holidays 2023 :by))))

  (is (= 9 (count (subject/valid-holidays 2017 :be))))
  (is (= 10 (count (subject/valid-holidays 2018 :be)))) ;; reformation-day
  (is (= 10 (count (subject/valid-holidays 2019 :be)))) ;; int-womens-day (ab hier)
  (is (= 11 (count (subject/valid-holidays 2020 :be)))) ;; liberation-ns-day (einmalig w2)

  (is (= 10 (count (subject/valid-holidays 2022 :mv))))
  (is (= 11 (count (subject/valid-holidays 2023 :mv))))
 )

(deftest holidays-by-name-test
  (is (subject/holidays-by-name 2019 :be "int-womens-day"))
  )

(deftest holidays-by-name-valid-only-test
  (is (:int-womens-day (subject/valid-holidays 2019 :be)))
  )

(deftest dates-test
  (is (.contains (subject/dates (subject/valid-holidays 2019 :be)) "2019-04-19"))
  )
