(ns day04
  (:require [clojure.string :as str]
            [util :as util]))

(defn read-data
  [f]
  (->> f
       slurp
       str/split-lines))

(defn uniform?
  "True if all non-wildcard characters in `cs` are equal."
  [cs]
  (let [cs (remove #{\?} cs)]
    (or (empty? cs) (apply = cs))))

(defn can-print-in?
  "True if `s` can be printed by a repeating stamp of length `n`,
  where \\? matches any character."
  [n s]
  (every? #(uniform? (take-nth n (drop % s)))
          (range n)))

(defn find-stamp-length
  "Iterate to find the stamp length"
  [s]
  (let [n (count s)]
    (some #(when (can-print-in? % s) %) 
          (range 1 (inc n)))))

(defn part1
  "Solution for part 1"
  [fname]
  (->> fname 
       read-data
       (map find-stamp-length)
       (apply +)))
  
(defn part2
  "Solution for part 2"
  [fname]
  (->> fname
       read-data
       str/join
       find-stamp-length))
  
(def testf1 "data/day04-test.txt")
(def inputf1 "data/day04-input.txt")
(def testf2 "data/day04-test2.txt")
(def inputf2 "data/day04-input.txt")

(comment
  (part1 testf1)
  (part1 inputf1)

  (part2 testf2)
  (part2 inputf2))

;; The End
