(ns aoc.y2025.day03-test
  (:require [aoc.y2025.day03 :as day]
            [clojure.test :refer [deftest is]]))

(deftest part1-example
  (is (= 357 (day/part1 day/example))))

(deftest part2-example
  (is (= 3121910778619 (day/part2 day/example))))
