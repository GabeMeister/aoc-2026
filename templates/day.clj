(ns aoc.yYYYY.dayNN
  (:require [aoc.util :as u]
            [clojure.pprint :refer [pprint]]
            [clojure.string :as str]))

(def example "")

(defn parse [s]
  (u/lines s))

(defn part1 [s]
  nil)

(defn part2 [s]
  nil)

(comment
  (pprint (parse example))
  (part1 example)
  (part1 (u/input N))
  (part2 example)
  (part2 (u/input N)))
