(ns aoc.y2026.day03-clean
  "Day 3: count the squares whose four corners are all marked with `#`.
  Squares are axis-aligned, and any size from 1 up counts."
  (:require [aoc.util :as u]))

(def example
  "#####
#####
#####
#####
#####")

(defn parse
  "The set of [row col] positions that hold a `#`."
  [s]
  (into #{}
        (for [[row line] (map-indexed vector (u/lines s))
              [col ch]   (map-indexed vector line)
              :when (= \# ch)]
          [row col])))

(defn- top-edges
  "Every pair of marks in the same row, as [row left-col size].
  Each pair is a possible top edge of a square."
  [points]
  (for [[row marks] (group-by first points)
        :let [cols (sort (map second marks))]
        [left & more] (take-while seq (iterate rest cols))
        right more]
    [row left (- right left)]))

(defn- square?
  "True when the bottom two corners under a top edge are also marked."
  [points [row left size]]
  (let [bottom (+ row size)]
    (and (contains? points [bottom left])
         (contains? points [bottom (+ left size)]))))

(defn count-squares
  "How many squares have all four corners in `points`."
  [points]
  (count (filter #(square? points %) (top-edges points))))

(defn part1 [s]
  (count-squares (parse s)))

(defn part2 [_s]
  nil)

(comment
  (part1 example)
  (part1 (u/input 3)))
