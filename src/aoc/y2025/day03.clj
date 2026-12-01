(ns aoc.y2025.day03
  (:require [aoc.util :as u]))

(def example "987654321111111
811111111111119
234234234234278
818181911112111")

(defn parse [s]
  (mapv (fn [line] (mapv #(Character/digit % 10) line)) (u/lines s)))

(defn max-joltage
  "The biggest number you can make by keeping k of the digits, in order."
  [k digits]
  (->> digits
       ;; When a bigger digit comes in, drop smaller kept digits before it
       ;; while we can still afford to skip digits.
       (reduce (fn [{:keys [kept burns]} d]
                 (loop [kept kept burns burns]
                   (if (and (pos? burns) (seq kept) (< (peek kept) d))
                     (recur (pop kept) (dec burns))
                     {:kept (conj kept d) :burns burns})))
               {:kept [] :burns (- (count digits) k)})
       :kept
       (take k)
       (reduce #(+ (* 10 %1) %2) 0)))

(defn solve [k s]
  (->> s parse (map #(max-joltage k %)) (reduce +)))

(defn part1 [s] (solve 2 s))
(defn part2 [s] (solve 12 s))

(comment
  (part1 example)
  (part1 (u/input 2025 3))
  (part2 example)
  (part2 (u/input 2025 3)))