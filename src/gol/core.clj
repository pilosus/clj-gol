(ns gol.core)

;; Game of Life core logic

(def neighbour-offsets
  [[-1 -1] [-1 0] [-1 1]
   [ 0 -1]        [ 0 1]
   [ 1 -1] [ 1 0] [ 1 1]])


(defn evolve
  [{:keys [board height width]}]
  (let [neighbours (frequencies
                    (for [[row col] board
                          [d-row d-col] neighbour-offsets]
                      [(mod (+ row d-row) height)
                       (mod (+ col d-col) width)]))]
    {:board
     (into #{}
           (for [[cell n] neighbours
                 :when (or (= n 3)
                           (and (= n 2)
                                (contains? board cell)))]
             cell))
     :height height
     :width width}))
