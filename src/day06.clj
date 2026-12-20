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

(defn corner-coords
  "Coordinates {node [x y]} in an arbitrary orientation, from two adjacent corners."
  [g]
  (let [nodes   (uber/nodes g)
        n       (long (Math/round (Math/sqrt (count nodes))))
        m       (dec n)
        corners (filter #(= 2 (uber/out-degree g %)) nodes)
        a       (first corners)
        da      (distances-from g [a])
        b       (first (filter #(= (da %) m) corners))
        db      (distances-from g [b])]
    (assert (= (* n n) (count nodes)) "Node count is not a perfect square")
    (assert (= 4 (count corners)) "Expected exactly 4 corner nodes")
    (into {}
          (for [v nodes]
            [v [(quot (+ (- (da v) (db v)) m) 2)
                (quot (- (+ (da v) (db v)) m) 2)]]))))

(defn orient
  "Maps arbitrary-orientation 0-indexed coords onto the anchors' coordinate
   system: picks the one grid symmetry + translation that fits all anchors."
  [coords anchors]
  (let [n    (long (Math/round (Math/sqrt (count coords))))
        m    (dec n)
        ts   [(fn [[x y]] [x y])
              (fn [[x y]] [(- m x) y])
              (fn [[x y]] [x (- m y)])
              (fn [[x y]] [(- m x) (- m y)])
              (fn [[x y]] [y x])
              (fn [[x y]] [(- m y) x])
              (fn [[x y]] [y (- m x)])
              (fn [[x y]] [(- m y) (- m x)])]
        fits (for [t ts
                   :let  [offsets (distinct
                                   (for [[node [gx gy]] anchors
                                         :let [[tx ty] (t (coords node))]]
                                     [(- gx tx) (- gy ty)]))]
                   :when (= 1 (count offsets))]   ; all anchors agree on one offset
               [t (first offsets)])]
    (assert (= 1 (count fits))
            (str "Expected exactly one consistent orientation, found " (count fits)
                 ". Are the anchors non-collinear and correct?"))
    (let [[t [ox oy]] (first fits)]
      (update-vals coords
                   (fn [xy] (let [[x y] (t xy)] [(+ x ox) (+ y oy)]))))))

(defn all-coords [g anchors]
  (orient (corner-coords g) anchors))

(defn part1
  "Solution for part 1"
  [fname]
  (let [g (->> fname read-data create-graph)
        perimeter (filter #(< (uber/out-degree g %) 4) (uber/nodes g))
        candidates (distances-from g perimeter)]
    (first (apply max-key val candidates))))
  
(defn part2
  "Solution for part 2"
  [fname refs locn]
  (let [g (->> fname read-data create-graph)
        coords (all-coords g refs)]
    (coords locn)))
  
(def testf1 "data/day06-test.txt")
(def inputf1 "data/day06-input.txt")
(def testf2 "data/day06-test.txt")
(def inputf2 "data/day06-input.txt")

(def refs-test  {1 [11 20], 2 [10 22], 3 [12 20]})
(def refs-input {1 [47 30], 2 [29 59], 3 [56 35]})

(comment
  (part1 testf1)
  (part1 inputf1)

  (part2 testf2 refs-test 7)
  (part2 inputf2 refs-input 2026))

;; The End
