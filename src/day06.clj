(ns day06
  (:require [clojure.string :as str]
            [ubergraph.core :as uber]
            [util :as util]))

(defn read-data
  [f]
  (->> f
       slurp
       str/split-lines
       (mapv #(str/split % #"-"))
       (mapcat (fn [[a b]] (map (fn [piece] [(Integer/parseInt a) piece]) 
                                (mapv Integer/parseInt (str/split b #",")))))))

(defn create-graph
  "Create a graph from the adjacencies"
  [adjs]
  (reduce  
    uber/add-edges
    (uber/graph)
    adjs))

(defn distances-from 
  "BFS to find distances to all the perimeter nodes"
  [g sources]
  (loop [dist  (zipmap sources (repeat 0))
         queue (into clojure.lang.PersistentQueue/EMPTY sources)]
    (if-let [u (peek queue)]
      (let [fresh (remove dist (uber/successors g u))
            dist' (reduce #(assoc %1 %2 (inc (dist u))) dist fresh)]
        (recur dist' (into (pop queue) fresh)))
      dist)))

(defn part1
  "Solution for part 1"
  [fname]
  (let [g (->> fname read-data create-graph)
        perimeter (filter #(< (uber/out-degree g %) 4) (uber/nodes g))
        candidates (distances-from g perimeter)]
    (first (apply max-key val candidates))))
  
(defn part2
  "Solution for part 2"
  [fname]
  (read-data fname))
  
(def testf1 "data/day06-test.txt")
(def inputf1 "data/day06-input.txt")
(def testf2 "data/day06-test.txt")
(def inputf2 "data/day06-input.txt")

(comment
  (part1 testf1)
  (part1 inputf1)

  (part2 testf2)
  (part2 inputf2))

;; The End
