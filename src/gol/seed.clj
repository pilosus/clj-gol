(ns gol.seed
  (:require [clojure.string :as string]))

(defn parse-board
  [s]
  (->> s
       string/split-lines
       (mapv (fn [line]
               (mapv (fn [item] (Integer/parseInt item))
                     (string/split line #"\s+"))))))

(defn- ->sparse-vec
  [v]
  (->> v
       (map-indexed (fn [idx item] [idx item]))
       (filter (fn [[idx item]] (not= 0 item)))
       (mapv (fn [[idx _]] idx))))

(defn ->sparse-board
  [board]
  (->> board
       (map-indexed
        (fn [idx v]
          (map (fn [i]
                 [idx i]) (->sparse-vec v))))
       (apply concat)
       (into #{})))


(defn file->board
  "Slurp text file, parse to a 2D vector of integers (board)"
  [path]
  (let [board (->> path
              slurp
              parse-board)
        ]
    {:board (->sparse-board board)
     :height (count board)
     :width (count (first board))}))


(defn random-board
  "Generate a random sparse board of given size and density"
  [height width density]
  {:pre [(pos-int? height)
         (pos-int? width)
         (<= 0.0 density 1.0)]}
  {:board (into #{} (for [row (range height)
                          col (range width)
                          :when (< (rand) density)]
                      [row col]))
   :height height
   :width width})
