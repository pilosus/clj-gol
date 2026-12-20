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

(deftest test-random-board-boundaries
  (testing "Empty board"
    (is (empty? (:board (seed/random-board 10 10 0.0)))))

  (testing "Completely populated board"
    (is (= 100 (count (:board (seed/random-board 10 10 1.0)))))))


(deftest test-random-board-properties
  (let [{:keys [board height width]} (seed/random-board 10 20 0.5)]
    (is (set? board))
    (is (= height 10))
    (is (= width 20))

    (is (every? (fn [[row col]]
                  (and (<= 0 row (dec height))
                       (<= 0 col (dec width))))
                board))))


(deftest test-random-board-density
  (testing "Random value below density"
    (with-redefs [clojure.core/rand (constantly 0.3)]
      (is (= #{[0 0]}
             (:board (seed/random-board 1 1 0.5))))))

  (testing "Random value above density"
    (with-redefs [clojure.core/rand (constantly 0.7)]
      (is (= #{}
             (:board (seed/random-board 1 1 0.5)))))
    )
  )
