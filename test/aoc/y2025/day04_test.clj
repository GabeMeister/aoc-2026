(ns aoc.y2025.day04-test
  (:require [aoc.y2025.day04 :as day]
            [clojure.test :refer [deftest is]]))

(deftest part1-example
  ;; Swap nil for the answer the puzzle gives for its example.
  (is (= nil (day/part1 day/example))))
