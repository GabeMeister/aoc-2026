(ns aoc.y2026.day02
  (:require [aoc.util :as u]
            [clojure.pprint :refer [pprint]]
            [clojure.string :as str]))

(def example "roygbvroygbvroygbv")

(def waypoint-distances {"r" {"r" 6 "o" 1 "y" 2 "g" 3 "b" 4 "v" 5}
                         "o" {"r" 5 "o" 6 "y" 1 "g" 2 "b" 3 "v" 4}
                         "y" {"r" 4 "o" 5 "y" 6 "g" 1 "b" 2 "v" 3}
                         "g" {"r" 3 "o" 4 "y" 5 "g" 6 "b" 1 "v" 2}
                         "b" {"r" 2 "o" 3 "y" 4 "g" 5 "b" 6 "v" 1}
                         "v" {"r" 1 "o" 2 "y" 3 "g" 4 "b" 5 "v" 6}})
(map str "ryovvb")
(defn parse [s]
  (map str s))

(defn part1 [s]
  (->> s
       parse
       (reduce (fn [acc w] {:current w
                            :dist (+ (acc :dist) ((waypoint-distances (acc :current)) w))})
               {:current "r" :dist 0})
       :dist))

(defn repeat-letter [l num] (apply str (repeat num l)))

(defn longest-line [waypoint-counts]
  (reduce (fn [final waypoint] (if (contains? waypoint-counts waypoint)
                                 (str final (repeat-letter waypoint (waypoint-counts waypoint)))
                                 final))
          ""
          ["r" "v" "b" "g" "y" "o"]))

(defn part2 [s]
  (->> s
       parse
       frequencies
       longest-line
       part1))

(comment
  (pprint (parse example))
  (part1 example)
  (part1 (u/input 2))
  (part2 example)
  (part2 (u/input 2)))