(ns aoc.y2026.day01
  (:require [aoc.util :as u]
            [clojure.pprint :refer [pprint]]
            [clojure.string :as str]))

(def example "57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76")


(defn parse [s]
  (mapv parse-long (u/lines s)))

(defn frequent-nums [cmp nums]
  (->> nums
       frequencies
       (sort-by val cmp)
       (take 3)
       (mapv first)
       (reduce *)))

(defn part1 [s]
  (->> s
       parse
       (frequent-nums >)))

(defn part2 [s]
  (->> s parse (frequent-nums <)))

(def real-input (u/input 1))

(comment
  (pprint (parse example))
  (part1 example)
  (part1 real-input)
  (part2 example)
  (part2 real-input))

(parse real-input)