(ns gol.main
  (:gen-class)
  (:require [clojure.edn :as edn]
            [gol.core :as core]
            [gol.seed :as seed]
            [gol.tui :as tui]))

;; Runner

(defn run-game
  [{:keys [seed random height width density
           delay color-live color-dead]
    :or   {height 30
           width 30
           density 0.3
           delay 100
           color-live :blue
           color-dead :yellow}}]
  (let [initial-board (if (or random (nil? seed))
                        (seed/random-board height width density)
                        (seed/file->board seed))]
    (loop [board initial-board]
      (print (tui/render-frame board color-live color-dead))
      (flush)
      (Thread/sleep delay)
      (recur (core/evolve board)))))

;; Entrypoint

(defn -main
  "Run the game"
  [& args]
  (run-game
   (apply hash-map (map edn/read-string args))))
