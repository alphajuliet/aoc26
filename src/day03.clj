(ns day03
  (:require [clojure.string :as str] 
            [util :as u]))

(defn read-data
  "Find all the coords of '#'"
  [f]
  (let [d (->> f 
               slurp 
               str/split-lines
               (map #(str/split % #"")))]
    (u/mat-find-all d "#")))

(defn find-corners
  "Find opposite corners of squares"
  [mat [r1 c1]]
  (let [x2 (filter #(and (= r1 (first %)) (< c1 (second %))) mat)
        x3 (filter #(and (= c1 (second %)) (< r1 (first %))) mat)]
    (for [[_ c2] x2
          [r2 _] x3
          :when (= (- r2 r1) (- c2 c1))
          :when (some #{[r2 c2]} mat)]
       [[r1 c1] [r2 c2]])))

(defn part1
  "Solution for part 1"
  [fname]
  (let [pts (read-data fname)]
    (->> pts
       (map #(find-corners pts %))
       (remove empty?)
       (apply concat)
       count)))

(defn part2
  "Solution for part 2"
  [fname]
  (read-data fname))

(def testf1 "data/day03-test.txt")
(def inputf1 "data/day03-input.txt")
(def testf2 "data/day03-test.txt")
(def inputf2 "data/day03-input.txt")

(comment
  (part1 testf1)
  (part1 inputf1)

  (part2 testf2)
  (part2 inputf2))

;; The End
