(ns gol.core)

;; Game of Life core logic

(def neighbour-offsets
  [[-1 -1] [-1 0] [-1 1]
   [ 0 -1]        [ 0 1]
   [ 1 -1] [ 1 0] [ 1 1]])


(defn evolve
  [{:keys [board height width]}]
  (let [neighbours (frequencies
                    (for [[x y] board
                          [dx dy] neighbour-offsets]
                      [(mod (+ x dx) width)
                       (mod (+ y dy) height)]))]
    {:board
     (into #{}
           (for [[cell n] neighbours
                 :when (or (= n 3)
                           (and (= n 2)
                                (contains? board cell)))]
             cell))
     :height height
     :width width}))
