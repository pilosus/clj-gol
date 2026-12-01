(ns gol.seed
  (:require [clojure.string :as string]))

(defn file->board
  "Slurp text file, parse to a 2D vector of integers (board)"
  [path]
  (let [vectors (->> path
                     slurp
                     string/split-lines
                     (map #(string/split % #"\s+")))]
    (loop [vs (seq vectors)
           result []]
      (if vs
        (let [v (first vs)
              ints (mapv #(Integer/parseInt %) v)]
          (recur (next vs) (conj result ints)))
        result))))
