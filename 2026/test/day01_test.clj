(ns day01-test
  (:require [clojure.test :refer [deftest is]]
            [day01 :as day01]))

(deftest parse-input-test
  (is (= [57 57 55]
         (day01/parse-input "57\n57\n55\n"))))
