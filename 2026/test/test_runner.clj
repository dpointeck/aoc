(ns test-runner
  (:require [clojure.test :as test]
            [day01-test]))

(defn -main [& _]
  ;; Add each new day's test namespace here and to :require above.
  (let [{:keys [fail error]} (test/run-tests 'day01-test)]
    (System/exit (if (zero? (+ fail error)) 0 1))))
