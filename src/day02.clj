(ns day02
  (:require [clojure.string :as str]
            [util :as util]))

(defn read-data
  [f]
  (-> f
      slurp
      str/trim-newline
      (str/split #"")))

(def waypoints ["r" "o" "y" "g" "b" "v"])

(defn distance
  "Measure the distance traversed when running the program"
  [program]
  (->> program
       (reductions 
         (fn [[posn dist] next]
           (if (= posn next)
             [next (+ 6 dist)]
             [next (+ dist (mod (- next posn) 6))]))
         [0 0])
       last
       last)) 

(defn part1
  "Solution for part 1"
  [fname]
  (->> fname
       read-data
       (mapv #(.indexOf waypoints %))
       distance))

(defn part2
  "Solution for part 2"
  [fname]
  (let [a (->> fname
               read-data
               (mapv #(.indexOf waypoints %))
               (sort >))
        [b c] (partition-by #(not (zero? %)) a)]
    (distance (concat c b))))

(def testf1 "data/day02-test.txt")
(def inputf1 "data/day02-input.txt")
(def testf2 "data/day02-test2.txt")
(def inputf2 "data/day02-input2.txt")

(comment
  (part1 testf1)
  (part1 inputf1)

  (part2 testf2)
  (part2 inputf2))

;; The End
