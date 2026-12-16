(ns day01
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(defn parse-input [input]
  (mapv parse-long (str/split-lines input)))

(def input
  (slurp (io/resource "day01.txt")))

(println
 (->> (parse-input input)
      frequencies
      (sort-by val >)
      (take 3)
      (map key)
      (apply *)))

(println
 (->> (parse-input input)
      frequencies
      (sort-by val <)
      (take 3)
      (map key)
      (apply *)))
