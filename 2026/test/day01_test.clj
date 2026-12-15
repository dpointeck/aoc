(ns day01-test
  (:require [clojure.test :refer [deftest is]]
            [day01 :as day01]))

(deftest parse-input-test
  (is (= ["hello" "world"]
         (day01/parse-input "hello\nworld\n"))))
