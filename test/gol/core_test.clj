(ns gol.core-test
  (:require [clojure.test :refer [deftest is testing]]
            [gol.core :as core]
            [gol.seed :as seed]))

(def params-evolve
  [[{:board #{}
     :height 5
     :width 5}
    {:board #{}
     :height 5
     :width 5}
    "Empty board"]
   [{:board #{[2 2]}
     :height 5
     :width 5}
    {:board #{}
     :height 5
     :width 5}
    "Single cell dies"]
   [{:board #{[1 1] [1 2] [2 1]}
     :height 5
     :width 5}
    {:board #{[1 1] [1 2] [2 1] [2 2]}
     :height 5
     :width 5}
    "Dead cell with exactly three neighbours becomes alive"]
   [{:board #{[1 1] [1 2]}
     :height 5
     :width 5}
    {:board #{}
     :height 5
     :width 5}
    "Dead cell with two neighbours remains dead"]
   [{:board #{[1 1] [1 2] [2 1] [3 2]}
     :height 5
     :width 5}
    {:board #{[1 1] [1 2] [2 1]}
     :height 5
     :width 5}
    "Dead cell with four neighbours remains dead"]
   [{:board #{[2 3] [3 3] [3 1] [1 2] [3 2]},
     :height 5,
     :width 5}
    {:board #{[2 1] [2 3] [3 2] [3 3] [4 2]},
     :height 5,
     :width 5}
    "Glider"]
   [{:board #{[2 1] [2 2] [2 3]},
     :height 5,
     :width 5}
    {:board #{[1 2] [2 2] [3 2]},
     :height 5,
     :width 5}
    "Blinker"]
   [{:board #{[0 1] [0 2] [0 3]}
     :height 4
     :width 6}
    {:board #{[3 2] [0 2] [1 2]}
     :height 4
     :width 6}
    "Blinker wrapping around a rectangular board"]
   ])

(deftest test-evolve
  (testing "Evolve the board"
    (doseq [[current-board next-board description] params-evolve]
      (testing description
        (is (= (core/evolve current-board)
               next-board))))))
