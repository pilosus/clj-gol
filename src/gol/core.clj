(ns gol.core)

;; Game of Life core logic

(defn get-cell
  "Return value of the cell given the board and row and column indices"
  [board row col]
  (let [r (nth board row)
        c (nth r col)]
    c))

(defn count-neighbours
  "Return number of live cells that are neighbours for a given cell"
  [board row col]
  (let [rows (count board)
        cols (-> board first count)
        row-above (mod (dec row) rows)
        row-below (mod (inc row) rows)
        col-before (mod (dec col) cols)
        col-after (mod (inc col) cols)]
    (+
     ;; row above
     (get-cell board row-above col-before)
     (get-cell board row-above col)
     (get-cell board row-above col-after)
     ;; same row
     (get-cell board row col-before)
     (get-cell board row col-after)
     ;; row below
     (get-cell board row-below col-before)
     (get-cell board row-below col)
     (get-cell board row-below col-after))))

(defn next-cell
  "Return next generation of the cell"
  [board row col]
  (let [neighbours (count-neighbours board row col)
        current (get-cell board row col)]
    (cond
      ;; reproduction
      (and (= current 0) (= neighbours 3)) 1
      ;; death
      (and (= current 1)
           (or (< neighbours 2)
               (> neighbours 3))) 0
      ;; status quo
      :else current)))

(defn evolve-board
  "Return a new board with the new generation of cells"
  [board]
  (reduce
   ;; process indexed rows first
   (fn [init-val coll-val]
     (let [[row-idx row] coll-val]
       (conj
        init-val
        (reduce
         ;; process pairs [[col-idx element]]
         (fn [init-val-inner coll-val-inner]
           (let [[col-idx _] coll-val-inner
                 next-gen (next-cell board row-idx col-idx)]
             (conj init-val-inner next-gen)))
         [] ;; init-val-inner
         (map-indexed vector row)))))
   [] ;; init-val
   (map-indexed vector board)))
