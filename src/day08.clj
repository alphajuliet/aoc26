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
  (let [src (subs s a (+ a (inc a)))]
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

(defn part1
  "Solution for part 1"
  [fname]
  (let [[s a b] (read-data fname)]
    (generate-pwd s (dec a) b)))

(defn part2
  "Solution for part 2"
  [fname]
  (read-data fname))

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
