(ns aoc.y2025.day03
  (:require [aoc.util :as u]
            [clojure.pprint :refer [pprint]]
            [clojure.string :as str]))

(def example "987654321111111
811111111111119
234234234234278
818181911112111")

(defn parse-line [l]
  (mapv #(Character/digit % 10) l))

(defn parse [s]
  (let [lines (u/lines s)]
    (mapv parse-line lines)))

(defn get-largest-joltage [nums-vec]
  (let [num (count nums-vec)]
    (apply max (for [x (range num)
                     y (range (+ x 1) num)]
                 (+ (* 10 (nums-vec x)) (nums-vec y))))))

(defn part1 [s]
  (->> s
       parse
       (mapv get-largest-joltage)
       (apply +)))

(defn get-largest-joltage-reduce [{:keys [kept burns-left]} digit]
  (loop [kept kept burns-left burns-left]
    (if (and (pos? burns-left) (seq kept) (< (peek kept) digit))
      (recur (pop kept) (dec burns-left))
      {:kept (conj kept digit) :burns-left burns-left})))

(defn part2 [s]
  (let [data (parse s)]
    (->> data
         (mapv #(reduce get-largest-joltage-reduce {:kept [] :burns-left (- (count %) 12)} %))
         (mapv :kept)
         (mapv #(take 12 %))
         (mapv str/join)
         (mapv parse-long)
         (reduce + 0))))

(part1 (u/input 3))
(part2 (u/input 3))