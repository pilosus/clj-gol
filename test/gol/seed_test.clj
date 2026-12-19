(ns gol.seed-test
  (:require [clojure.test :refer [deftest is testing]]
            [gol.seed :as seed]))

(def params-file->board
  [["resources/seeds/glider.txt"
    {:board #{[2 3] [3 3] [3 1] [1 2] [3 2]},
     :height 5,
     :width 5}
    "Glider"]
   ["resources/seeds/blinker.txt"
    {:board #{[2 1] [2 2] [2 3]},
     :height 5,
     :width 5}
    "Blinker"]])

(deftest test-file->board
  (testing "Parse text file into board map"
    (doseq [[path board description] params-file->board]
      (testing description
        (is (= (seed/file->board path)
               board))))))
