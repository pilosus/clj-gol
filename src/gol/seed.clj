(ns gol.seed
  (:require [clojure.string :as string]))

(defn parse-board
  [s]
  (->> s
       string/split-lines
       (mapv (fn [line]
               (mapv (fn [item] (Integer/parseInt item))
                     (string/split line #"\s+"))))))

(defn file->board
  "Slurp text file, parse to a 2D vector of integers (board)"
  [path]
  (parse-board (slurp path)))
