(ns aoc.yYYYY.dayNN-test
  (:require [aoc.yYYYY.dayNN :as day]
            [clojure.test :refer [deftest is]]))

(deftest part1-example
  ;; Swap nil for the answer the puzzle gives for its example.
  (is (= nil (day/part1 day/example))))
