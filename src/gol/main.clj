(ns gol.main
  (:gen-class)
  (:require [gol.core :as core]
            [gol.seed :as seed]
            [gol.tui :as tui]))

;; Runner

(defn run-game
  [{:keys [seed delay color-live color-dead]
    :or   {seed "resources/seeds/basic.txt"
           delay 333
           color-live :blue
           color-dead :yellow}}]
  (loop [board (seed/file->board seed)]
    (tui/clear-screen)
    (tui/print-board board color-live color-dead)
    (Thread/sleep delay)
    (let [next-generation (core/evolve-board board)]
      (recur next-generation))))

;; Entrypoint

(defn -main
  "Run the game"
  [& args]
  (let [seed (or (first args) "resources/seeds/basic.txt")
        delay (try (Integer/parseInt (second args)) (catch Exception _ 100))
        color-live (or (keyword (nth args 2 nil)) :blue)
        color-dead (or (keyword (nth args 3 nil)) :yellow)]
    (run-game {:seed seed
               :delay delay
               :color-live color-live
               :color-dead color-dead})))
