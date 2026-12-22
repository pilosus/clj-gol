(ns gol.tui-test
  (:require [clojure.test :refer [deftest is testing]]
            [gol.tui :as tui]))

(def params->full-board
  [[{:board #{[0 0] [0 1] [1 1] [1 2] [2 2]} :height 3 :width 3}
    [[1 1 0]
     [0 1 1]
     [0 0 1]]
    "3 x 3 with living cells"]
   [{:board #{} :height 2 :width 3}
    [[0 0 0]
     [0 0 0]]
    "2 x 3 empty"]])

(deftest test->full-board
  (testing "Generate a full board"
    (doseq [[board expected description] params->full-board]
      (testing description
        (is (= (tui/->full-board board)
               expected))))))

(def params-render-frame
  [
   [{:board #{},
     :height 2,
     :width 2}
    :yellow
    :black
    "\u001b[2J\u001b[1;1H\u001b[30m░ \u001b[30m░\n\u001b[30m░ \u001b[30m░\u001b[0m"
    "Empty board"]
   [{:board #{[1 0]},
     :height 2,
     :width 2}
    :red
    :green
    "\u001b[2J\u001b[1;1H\u001b[32m░ \u001b[32m░\n\u001b[31m▓ \u001b[32m░\u001b[0m"
    "Full board"]])

(deftest test-render-frame
  (testing "Full frame render"
    (doseq [[board
             color-live
             color-dead
             expected
             description] params-render-frame]
      (testing description
        (is (= (tui/render-frame board color-live color-dead)
               expected))))))
