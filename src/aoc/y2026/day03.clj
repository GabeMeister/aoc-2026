(ns aoc.y2026.day03
  (:require [aoc.util :as u]
            [clojure.pprint :refer [pprint]]
            [clojure.string :as str]))

(def example "#####
#####
#####
#####
#####")

(defn parse [s]
  (mapv #(mapv str %) (u/lines s)))

;; [
;;  ["#" "." "." "#"]
;;  ["." "#" "#" "#"]
;;  ["." "." "." "#"]
;;  ["." "." "#" "."]
;; ]

;; The position mapped to the lengths of all potential side lengths
#_({[0 0] [3] [1 1] [1 2]} [0 0])

(first (keep-indexed (fn [i val] (if (= val 3) i nil)) [1 2 3 4 5 4]))

;; Assumed 1-away from the corner
(defn side-lengths-from-corner [row-rest]
  (vec (remove nil?
               (map-indexed (fn [i v] (when (= "#" v) (+ 1 i)))
                            row-rest))))

(defn corner-to-sides [coord grid]
  (let [col-idx (last coord)
        row (grid (first coord))
        side-lengths (side-lengths-from-corner (subvec row (+ 1 col-idx)))]
    [coord side-lengths]))

(defn grid-to-set [grid]
  (into #{} (for [[row-idx r] (map-indexed vector grid)
                  [col-idx coord] (map-indexed vector r)
                  :when (= coord "#")]
              (if (= "#" coord) [row-idx col-idx] nil))))

(defn corner-side-length-map [grid]
  (let [grid-set (grid-to-set grid)]
    {:grid-set grid-set
     :corner-map (mapv #(corner-to-sides % grid) grid-set);; (remove nil? (map-indexed (fn [i row] (corner-to-sides i row)) grid))
     }))

(defn square-corners [coord length]
  (let [x (coord 0)
        y (coord 1)]
    [[x y] [(+ length x) y] [x (+ length y)] [(+ length x) (+ length y)]]))

;; corner-mapping is a 2-element vector with first element being the mapping,
;; and second element being the list of side lengths
(defn coordinates-for-square-exist? [{:keys [grid-set corner length]}]
  (let [corners (square-corners corner length)]
    (every? #(grid-set %) corners)))

(coordinates-for-square-exist? {:grid-set #{[0 0] [0 1] [1 1] [1 0]}
                                :corner [0 0]
                                :length 2})

(defn row-square-count [coord lengths grid-set]
  (reduce (fn [sum length]
            (if (coordinates-for-square-exist? {:grid-set grid-set :corner coord :length length})
              (+ 1 sum)
              sum)) 0 lengths))

(defn square-count [{:keys [corner-map grid-set]}]
  (mapv (fn [[coord lengths]] (row-square-count coord lengths grid-set)) corner-map))

(defn part1 [s]
  (->> s
       parse
       corner-side-length-map
       square-count
       (reduce +)))

(defn part2 [s]
  nil)

(comment
  (pprint (parse example))
  (part1 example)
  (part1 (u/input 3))
  (part2 example)
  (part2 (u/input 3)))

(part1 (u/input 3))
;; Make a set of all coordinates
;; Read first pound sign as "starter" coordinates.
;; Record lengths of pound signs after for each starter.
;; Map over starters and the following signs, compute the 4 square coordinates from that
;; For each, check if all 4 points exist in the set
;; Count them