(ns day08
  (:require [clojure.string :as str]
            [util :as util]))

(defn read-data
  [f]
  (let [input (->> f slurp str/split-lines)
        seed (-> input first (str/split #":") second str/trim)
        start (-> input second (str/split #":") second str/trim Integer/parseInt)
        length (-> input last (str/split #":") second str/trim Integer/parseInt)]
    [seed start length]))

(defn extend-str
  "Extend the current password"
  [s a]
  (let [src (subs s a (inc (* 2 a)))]
    (str s (str/join (reverse src)))))

(defn generate-pwd
  "Extend the seed until long enough to extract the password"
  [s start length]
  (loop [s s
         i 0]
    (let [s' (extend-str s i)]
      (if (> (count s') (+ start length))
        (subs s' start (+ start length))
        (recur s' (inc i))))))

(defn source-index 
  "Use an iterative formula for the index of the input at the nth position"
  [m n]
  (if (<= n m)
    n
    (let [k (- n m)
          i (quot (inc (long (Math/sqrt (- (* 8 k) 7)))) 2)]
      (recur m (- (+ m (quot (* i (+ i 3)) 2)) n)))))

(defn part1
  "Solution for part 1"
  [fname]
  (let [[s a b] (read-data fname)]
    (generate-pwd s (dec a) b)))

(defn part2
  "Solution for part 2"
  [fname]
  (let [[s a b] (read-data fname)
        m (count s)
        indices (for [i (range b)] (source-index m (+ i a 100000000000000N)))]
    (->> indices
         (map #(nth s (dec (int %))))
         str/join)))

(def testf1 "data/day08-test.txt")
(def inputf1 "data/day08-input.txt")
(def testf2 "data/day08-test.txt")
(def inputf2 "data/day08-input.txt")

(comment
  (part1 testf1)
  (part1 inputf1)

  (part2 testf2)
  (part2 inputf2))

;; The End
