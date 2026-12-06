(ns day03
  (:require [clojure.string :as str] 
            [util :as u]))

(def average (comp #(/ % 2) +))

(defn read-data
  "Find all the coords of '#'"
  [f]
  (let [d (->> f 
               slurp 
               str/split-lines
               (map #(str/split % #"")))
        n (count d)]
    [n (u/mat-find-all d "#")]))

(defn find-corners
  "Find opposite corners of squares"
  [pts [r1 c1]]
  (let [x2 (filter #(and (= r1 (first %)) (< c1 (second %))) pts)
        x3 (filter #(and (= c1 (second %)) (< r1 (first %))) pts)]
    (for [[_ c2] x2
          [r2 _] x3
          :when (= (- r2 r1) (- c2 c1))
          :when (some #{[r2 c2]} pts)]
       [[r1 c1] [r2 c2]])))

(defn find-squares
  "Find squares in any orientation"
  [pts] 
  (for [[r1 c1] pts
        [r2 c2] pts
        :when (and (not= r1 r2) (not= c1 c2))
        :when (and (>= r2 r1) (>= c2 c1))
        :let [[rmid cmid] [(average r1 r2) (average c1 c2)]
              [dr dc] [(- r2 r1) (- c2 c1)]
              [pr pc] [(- (/ dc 2)) (/ dr 2)]
              [r3 c3] [(+ rmid pr) (+ cmid pc)]
              [r4 c4] [(- rmid pr) (- cmid pc)]]
        :when (and (some #{[r3 c3]} pts) 
                   (some #{[r4 c4]} pts))]
    [[r1 c1] [r2 c2]]))

(defn count-squares
  [pts]
  (->> pts
       (map #(find-corners pts %))
       (remove empty?)
       (apply concat)
       count))

(comment
  (let [[n z] (read-data testf1)]
    (find-squares z)))
    

(defn part1
  "Solution for part 1"
  [fname]
  (let [[_ pts] (read-data fname)]
    (count-squares pts)))

(defn part2
  "Solution for part 2"
  [fname]
  (let [[n pts] (read-data fname)]
    (->> pts
         find-squares
         count)))

(def testf1 "data/day03-test.txt")
(def inputf1 "data/day03-input.txt")
(def testf2 "data/day03-test.txt")
(def inputf2 "data/day03-input.txt")

(comment
  (part1 testf1)
  (part1 inputf1)

  (part2 testf2)
  (part2 inputf2))
  ;; not 1333

;; The End
