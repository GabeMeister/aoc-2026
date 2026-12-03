(ns aoc.y2025.day04
  (:require [aoc.util :as u]
            [clojure.pprint :refer [pprint]]
            [clojure.string :as str]))

(def example "..@@.@@@@.
@@@.@.@.@@
@@@@@.@.@@
@.@@@@..@.
@@.@@@@.@@
.@@@@@@@.@
.@.@.@.@@@
@.@@@.@@@@
.@@@@@@@@.
@.@.@@@.@.")

(defn rolls-set [positions]
  (set (remove nil? (for [x (range (count positions))
                          y (range (count (nth positions 0)))]
                      (if (= "@" (get-in positions [x y]))
                        [x y]
                        nil)))))

(defn parse [s]
  (->> s
       u/lines
       (mapv #(mapv str %))
       rolls-set))

(defn get-surrounding-rolls [roll]
  (for [x [-1 0 1]
        y [-1 0 1]
        :when (not= [x y] [0 0])]
    [(+ (roll 0) x) (+ (roll 1) y)]))

(defn is-roll-accessible [roll rolls]
  (let [surrounding (get-surrounding-rolls roll)
        num-surrounding (count (filter #(rolls %) surrounding))]
    (< num-surrounding 4)))

(defn accessible-rolls-count [rolls]
  (count (filter #(is-roll-accessible % rolls) rolls)))

(defn part1 [s]
  (->> s
       parse
       accessible-rolls-count))

(defn part2 [s]
  nil)

(def real-input (u/input 2025 4))

(comment
  (pprint (parse example))
  (part1 example)
  (part1 real-input)
  (part2 example)
  (part2 real-input))

(part1 real-input)