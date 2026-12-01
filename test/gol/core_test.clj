(ns gol.core-test
  (:require [clojure.test :refer [deftest is testing]]
            [gol.core :as core]))

(def params-count-neighbours
  [[[[0 0 0]
     [0 1 0]
     [0 0 0]]
    [1 1]
    0
    "No neighbours"]
   [[[1 0 0]
     [0 1 1]
     [0 1 0]]
    [1 1]
    3
    "Row above col before; same row col after; row below col same"]
   [[[0 0 0 1 1]
     [0 0 0 0 0]
     [0 0 0 0 0]
     [0 0 0 0 0]
     [0 0 0 1 0]]
    [0 3]
    2
    "Modulo division check"]])

(deftest count-neighbours-test
  (testing "Count neighbours according to the Game of Life rules\n"
    (doseq [[board [row col] expected description] params-count-neighbours]
      (testing description
        (is (= expected (core/count-neighbours board row col)))))))

(def params-evolve-board
  [[[[0 0 0 0 0 0]
     [0 0 1 1 0 0]
     [0 1 0 0 1 0]
     [0 0 1 1 0 0]
     [0 0 0 0 0 0]
     [0 0 0 0 0 0]]
    [[0 0 0 0 0 0]
     [0 0 1 1 0 0]
     [0 1 0 0 1 0]
     [0 0 1 1 0 0]
     [0 0 0 0 0 0]
     [0 0 0 0 0 0]]
    "Bee-hive"]
   [[[0 0 0 0 0]
     [0 0 1 0 0]
     [0 0 1 0 0]
     [0 0 1 0 0]
     [0 0 0 0 0]]
    [[0 0 0 0 0]
     [0 0 0 0 0]
     [0 1 1 1 0]
     [0 0 0 0 0]
     [0 0 0 0 0]]
    "Blinker"]
   [[[0 0 0 0 0 0]
     [0 0 0 1 0 0]
     [0 1 0 1 0 0]
     [0 0 1 1 0 0]
     [0 0 0 0 0 0]
     [0 0 0 0 0 0]]
    [[0 0 0 0 0 0]
     [0 0 1 0 0 0]
     [0 0 0 1 1 0]
     [0 0 1 1 0 0]
     [0 0 0 0 0 0]
     [0 0 0 0 0 0]]
    "Glider"]])

(deftest evolve-board-test
  (testing "Evolve board\n"
    (doseq [[board expected description] params-evolve-board]
      (testing description
        (is (= expected (core/evolve-board board)))))))
