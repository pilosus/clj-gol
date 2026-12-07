(ns gol.tui
  (:require [clojure.string :as string]))

;; TUI representation

(def ANSI-COLORS
  {:reset "\u001B[0m"
   :black "\u001B[30m"
   :red "\u001B[31m"
   :green "\u001B[32m"
   :yellow "\u001B[33m"
   :blue "\u001B[34m"
   :magenta "\u001B[35m"
   :cyan "\u001B[36m"
   :white "\u001B[37m"})

(def CELL-CHAR {0 "░" 1 "▓"})

(defn clear-screen
  "Clear terminal screen and move cursor to the top left corner"
  []
  (print (str (char 27) "[2J"))
  (print (str (char 27) "[;H")))

(defn format-cell
  "Substitute integer value of a cell with a character and colorize"
  [cell color-live color-dead]
  (let [char (get CELL-CHAR cell)
        color (if (= cell 1) color-live color-dead)
        ansi-color (get ANSI-COLORS color)]
    (format "%s%s" ansi-color char)))

(defn format-row
  [row color-live color-dead]
  (let [formatted-row (map #(format-cell % color-live color-dead) row)]
    (string/join " " formatted-row)))

(defn sparse-board->full
  [{:keys [board height width]}]
  (let [full-board (for [row (range height)]
           (for [col (range width)
                 :let [v (if (contains? board [row col]) 1 0)]]
             v))]
    full-board))

(defn print-board
  "Print board"
  [board color-live color-dead]
  (let [full-board (sparse-board->full board)
        rows (map #(format-row % color-live color-dead) full-board)
        result (string/join "\n" rows)]
    (println result)))
