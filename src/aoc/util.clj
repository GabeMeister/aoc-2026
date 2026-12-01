(ns aoc.util
  "Helpers shared by every Advent of Code day."
  (:require [clj-http.client :as http]
            [clojure.java.io :as io]
            [clojure.string :as str]))

(def year 2026)

(defn- input-file [year day]
  (io/file "resources" "aoc" (str year) (format "day%02d.txt" day)))

(defn input
  "Your puzzle input for a day as one string, for this year unless you pass one.
  The first call downloads it using the AOC_SESSION env var and saves it locally,
  so the AoC servers are only hit once per day."
  ([day] (input year day))
  ([year day]
   (let [f (input-file year day)]
     (when-not (.exists f)
       (let [session (or (System/getenv "AOC_SESSION")
                         (throw (ex-info "Set AOC_SESSION to your adventofcode.com session cookie, or paste the input into the file manually."
                                         {:file (str f)})))
             body (:body (http/get (format "https://adventofcode.com/%d/day/%d/input" year day)
                                   {:headers {"Cookie" (str "session=" session)
                                              "User-Agent" "clojure aoc helper"}}))]
         (io/make-parents f)
         (spit f body)))
     (str/trimr (slurp f)))))

(defn lines [s] (str/split-lines s))

(defn parse-ints
  "Every integer in a string, including negatives."
  [s]
  (mapv parse-long (re-seq #"-?\d+" s)))

(defn grid
  "A map of [row col] -> char for a block of text."
  [s]
  (into {} (for [[r line] (map-indexed vector (lines s))
                 [c ch] (map-indexed vector line)]
             [[r c] ch])))
