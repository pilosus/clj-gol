(ns gol.tui
  (:require [terminal.control :as control]
            [clojure.string :as string]))

;; Constants

(def cell-char {0 "░" 1 "▓"})

;; Helpers

(defn ->full-board
  "Convert a sparse board to a full board"
  [{:keys [board height width]}]
  (for [row (range height)]
    (for [col (range width)
          :let [v (if (contains? board [row col]) 1 0)]]
      v)))

(defn render-cell
  "Substitute integer value of a cell with a colored character"
  [cell color-live color-dead]
  (let [char (get cell-char cell)
        color (if (= cell 1) color-live color-dead)
        ansi-color (control/foreground color)]
    (format "%s%s" ansi-color char)))

(defn render-row
  "Apply rendering cell to a whole row"
  [row color-live color-dead]
  (let [formatted-row (map #(render-cell % color-live color-dead) row)]
    (string/join " " formatted-row)))

(defn render-board
  "Generate board representation"
  [board color-live color-dead]
  (let [full-board (->full-board board)
        rows (map #(render-row % color-live color-dead) full-board)]
    (string/join "\n" rows)))

;; Entry point

(defn render-frame
  "Compose a complete frame for terminal output"
  [board color-live color-dead]
  (str
   (control/clear-screen)
   (control/cursor-position 1 1)
   ;; TODO render-header      ;; title
   ;; TODO render-statistics  ;; generations, population size, births, deaths
   ;; TODO render-status      ;; running / paused
   ;; TODO render-footer      ;; controls, e.g.[Space] Pause [N] Next [Q] Quit
   (render-board board color-live color-dead)
   (control/reset-style)))
