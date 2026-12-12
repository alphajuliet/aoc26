(ns day05
  (:require [clojure.core.match :refer [match]]
            [clojure.math.combinatorics :as combo]            
            [clojure.string :as str]
            [instaparse.core :as insta]
            [util :as util]))

(def keys
  (insta/parser
    "<Keys> := Key (<Space> Key)* <NL>
    <Key> := <'['> (Load | Mul | Div | Repl | Oct | Bksp) <']'>
    Load := Number
    Mul := <'*'> Number
    Div := <'/'> Number
    Repl := Number <'->'> Number
    Oct := <'oct'>
    Bksp := <'bksp'>
    Number := #'\\d+'
    NL := '\n'
    Space := ' '"))

(defn read-data
  "Return the available instructions"
  [f]
  (->> f
       slurp
       (insta/parse keys)
       (insta/transform {:Number Integer/parseInt})))

(defn repl
  "Replace all instances of the digit a with the digit b"
  [n a b]
  (-> n
      str
      (str/replace (str a) (str b))
      Integer/parseInt))

(defn backspace
  "Remove the rightmost digit. If a single digit, return 0"
  [n]
  (if (< n 10)
    0
    (quot n 10)))

(defn exec
  "Update the current state with an instruction"
  ;; update : Int -> Instr -> Int
  [st inst]
  (match inst
    [:Load n] (+ (* st 10) n)
    [:Mul n] (* st n)
    [:Div n] (int (Math/floor (/ st n)))
    [:Repl a b] (repl st a b)
    [:Oct] (Integer/parseInt (Long/toOctalString st))
    [:Bksp] (backspace st)))

(defn part1
  "Solution for part 1"
  [fname]
  (let [instrs (read-data fname)
        opts (combo/selections instrs 3)]
    (->> opts
         (map #(reduce exec 0 %))
         set
         (apply +))))

(defn end-value-sum 
  "Claude's solution to part 2"
  [instrs]
  (let [^booleans seen (boolean-array 10000)]
    (aset seen 0 true)
    (loop [stack [0]
           total 0]
      (if-let [acc (peek stack)]
        (let [[stack' halts?]
              (reduce (fn [[s halts?] inst]
                        (let [v (exec acc inst)]
                          (cond
                            (>= v 10000) [s true]
                            (aget seen v) [s halts?]
                            :else (do (aset seen v true)
                                      [(conj s v) halts?]))))
                      [(pop stack) false]
                      instrs)]
          (recur stack' (+ total acc)))
        total))))
  
(defn part2
  "Solution for part 2"
  [fname]
  (let [instrs (read-data fname)]
    (end-value-sum instrs))) 

(def testf1 "data/day05-test.txt")
(def inputf1 "data/day05-input.txt")
(def testf2 "data/day05-test.txt")
(def inputf2 "data/day05-input.txt")

(comment
  (part1 testf1)
  (part1 inputf1)

  (part2 testf2)
  (part2 inputf2))

;; The End
