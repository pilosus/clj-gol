(ns gol.main
  (:gen-class)
  (:require [clojure.edn :as edn]
            [gol.core :as core]
            [gol.seed :as seed]
            [gol.tui :as tui]
            [terminal.control :as control]))

;; Runner

(defn- init-terminal! []
  (print (str (control/alternate-screen-buffer)
              (control/hide-cursor)))
  (flush))

(defn- restore-terminal! []
  (print (str (control/reset-style)
              (control/normal-screen-buffer)
              (control/show-cursor)))
  (flush))

(defn- register-jvm-shutdown-hook!
  "Register a new virtual-machine shutdown signal hook"
  []
  (let [hook (Thread. restore-terminal!)]
    (.addShutdownHook (java.lang.Runtime/getRuntime) hook)
    hook))

(defn- unregister-jvm-shutdown-hook!
  [hook]
  (.removeShutdownHook (Runtime/getRuntime) hook))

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
                        (seed/file->board seed))
        hook (register-jvm-shutdown-hook!)]

    (try
      (init-terminal!)

      ;; Simulation
      (loop [board initial-board]
        (print (tui/render-frame board color-live color-dead))
        (flush)
        (Thread/sleep delay)
        (recur (core/evolve board)))
      (finally
        (restore-terminal!)
        (unregister-jvm-shutdown-hook! hook)))))

;; Entrypoint

(defn -main
  "Run the game"
  [& args]
  (run-game
   (apply hash-map (map edn/read-string args))))
