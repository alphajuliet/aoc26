(ns day01
  (:require [clojure.string :as str]
            [util :as util]))

(defn read-data
  [f]
  (->> f
       slurp
       (str/split-lines)
       (map Integer/parseInt)))

(defn part1
  "Solution for part 1"
  [fname]
  (->> fname
     read-data
     frequencies
     (sort-by val >)
     (take 3)
     keys
     (apply *)))
  
(defn part2
  "Solution for part 2"
  [fname]
  (->> fname
       read-data
       frequencies
       (sort-by val <)
       (take 3)
       keys
       (apply *))) 

(def testf1 "data/day01-test1.txt")
(def inputf1 "data/day01-input1.txt")
(def testf2 "data/day01-test1.txt")
(def inputf2 "data/day01-input1.txt")

(comment
  (part1 testf1)
  (part1 inputf1)

  (part2 testf2)
  (part2 inputf2))

;; The End
