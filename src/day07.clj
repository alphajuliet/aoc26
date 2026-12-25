(ns day07
  (:require [clojure.string :as str]
            [instaparse.core :as insta]
            [util :as util]))

(defn v-add
  "Vector add"
  [v1 v2]
  (mapv + v1 v2))

(defn v-mid
  "Midpoint of two vectors"
  [v1 v2]
  (mapv #(/ % 2) (v-add v1 v2)))

(def instructions
  (insta/parser 
    "Instr := Line+
    <Line> := (IsAt | IsFrom | Between) <NL>
    IsAt := Location <' is at '> Coord
    IsFrom := Location <' is '> Coord <' from '> Location
    Between := Location <' is between '> Location <' and '> Location
    Location := #'[A-Z]+'
    Coord := Number <','> Number
    Number := ('+'|'-')? #'\\d+'
    Space := ' '
    NL := '\n'"))

(defn read-data
  [f]
  (->> f
       slurp
       (insta/parse instructions)
       (insta/transform 
         {:Number (comp Integer/parseInt str)
          :Coord vector
          :Location keyword
          :IsAt #(hash-map %1 [:IsAt %2])
          :IsFrom #(hash-map %1 [:IsFrom %2 %3])
          :Between #(hash-map %1 [:Between %2 %3])
          :Instr (partial apply merge)})))

(defn find-coord
  "Recursively find the coordinate of a given node."
  [tree node]
  (let [[instr & args] (tree node)]
    (case instr
      :IsAt (first args)
      :IsFrom (v-add (first args) (find-coord tree (second args)))
      :Between (v-mid (find-coord tree (first args)) (find-coord tree (second args)))
      :else [0 0])))

(defn part1
  "Solution for part 1"
  [fname]
  (let [instrs (read-data fname)]
    (find-coord instrs :SHOVEL)))
  
(defn part2
  "Solution for part 2"
  [fname]
  (let [instrs (read-data fname)]
    instrs))

(def testf "data/day07-test.txt")
(def inputf "data/day07-input.txt")

(comment
  (part1 testf)
  (part1 inputf)

  (part2 testf)
  (part2 inputf))

;; The End
