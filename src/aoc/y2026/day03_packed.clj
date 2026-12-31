(ns aoc.y2026.day03-packed
  "Day 3: count the squares whose four corners are all marked with `#`.
  Squares are axis-aligned, and any size from 1 up counts."
  (:require [aoc.util :as u]))

(def example
  "#####
#####
#####
#####
#####")

(def ^:private row-shift
  "Columns stay well under 2^20, so a row and column fit in one long."
  1048576)

(defn- pack ^long [^long row ^long col]
  (+ (* row row-shift) col))

(defn parse
  "The set of positions that hold a `#`, each packed into one long."
  [s]
  (into #{}
        (for [[row line] (map-indexed vector (u/lines s))
              [col ch]   (map-indexed vector line)
              :when (= \# ch)]
          (pack row col))))

(defn- top-edges
  "Every pair of marks in the same row, as [row left-col size].
  Each pair is a possible top edge of a square."
  [points]
  (for [[row packed] (group-by #(quot % row-shift) points)
        :let [cols (sort (map #(rem % row-shift) packed))]
        [left & more] (take-while seq (iterate rest cols))
        right more]
    [row left (- right left)]))

(defn- square?
  "True when the bottom two corners under a top edge are also marked."
  [points [row left size]]
  (let [bottom (+ row size)]
    (and (contains? points (pack bottom left))
         (contains? points (pack bottom (+ left size))))))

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
