(ns gol.tui-test
  (:require [clojure.test :refer [deftest is testing]]
            [gol.tui :as tui]))

(def params-print-board
  [[{:board #{[2 3] [3 3] [3 1] [1 2] [3 2]},
     :height 5,
     :width 5}
    :red
    :green
    "[32m░ [32m░ [32m░ [32m░ [32m░\n[32m░ [32m░ [31m▓ [32m░ [32m░\n[32m░ [32m░ [32m░ [31m▓ [32m░\n[32m░ [31m▓ [31m▓ [31m▓ [32m░\n[32m░ [32m░ [32m░ [32m░ [32m░\n"
    "Glider"]
   [{:board #{[2 1] [2 2] [2 3]},
     :height 5,
     :width 5}
    :yellow
    :blue
    "[34m░ [34m░ [34m░ [34m░ [34m░\n[34m░ [34m░ [34m░ [34m░ [34m░\n[34m░ [33m▓ [33m▓ [33m▓ [34m░\n[34m░ [34m░ [34m░ [34m░ [34m░\n[34m░ [34m░ [34m░ [34m░ [34m░\n"
    "Blinker"]])

(deftest test-print-board
  (testing "Print a board to the stdout"
    (doseq [[board
             color-live
             color-dead
             printed-board
             description] params-print-board]
      (testing description
        (is (= (with-out-str (tui/print-board board color-live color-dead))
               printed-board))))))
