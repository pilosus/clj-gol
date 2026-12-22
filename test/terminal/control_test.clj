(ns terminal.control-test
  (:require [clojure.test :refer [deftest is testing]]
            [terminal.control :as control]))

(def params-clear-screen
  [[:all "\u001b[2J" "Erase all"]
   [:below "\u001b[0J" "Erase below"]
   [:above "\u001b[1J" "Erase above"]
   [:saved-lines "\u001b[3J" "Erase saved lines"]])

(deftest test-clear-screen
  (testing "Clear screen"
    (doseq [[mode expected description] params-clear-screen]
      (testing description
        (is (= expected
               (control/clear-screen mode)))))))

(def params-clear-line
  [[:right "\u001b[0K" "Erase to right"]
   [:left "\u001b[1K" "Erase to left"]
   [:all "\u001b[2K" "Erase all"]])

(deftest test-clear-line
  (testing "Clear line"
    (doseq [[mode expected description] params-clear-line]
      (testing description
        (is (= expected
               (control/clear-line mode)))))))

(deftest test-show-cursor
  (testing "Show cursor"
    (is (= "\u001b[?25h"
           (control/show-cursor)))))

(deftest test-hide-cursor
  (testing "Hide cursor"
    (is (= "\u001b[?25l"
           (control/hide-cursor)))))

(deftest test-alternate-screen-buffer
  (testing "Alternate screen buffer"
    (is (= "\u001b[?1049h"
           (control/alternate-screen-buffer)))))

(deftest test-normal-screen-buffer
  (testing "Normal screen buffer"
    (is (= "\u001b[?1049l"
           (control/normal-screen-buffer)))))

(def params-foreground
  [[:black "\u001b[30m" "Black"]
   [:red "\u001b[31m" "Red"]
   [:green "\u001b[32m" "Green"]
   [:yellow "\u001b[33m" "Yellow"]
   [:blue "\u001b[34m" "Blue"]
   [:magenta "\u001b[35m" "Magenta"]
   [:cyan "\u001b[36m" "Cyan"]
   [:white "\u001b[37m" "White"]
   [:default "\u001b[39m" "Default"]])

(deftest test-foreground
  (testing "Set foreground color"
    (doseq [[color expected description] params-foreground]
      (testing description
        (is (= expected
               (control/foreground color)))
        (control/reset-style)))))

(def params-background
  [[:black "\u001b[40m" "Black"]
   [:red "\u001b[41m" "Red"]
   [:green "\u001b[42m" "Green"]
   [:yellow "\u001b[43m" "Yellow"]
   [:blue "\u001b[44m" "Blue"]
   [:magenta "\u001b[45m" "Magenta"]
   [:cyan "\u001b[46m" "Cyan"]
   [:white "\u001b[47m" "White"]
   [:default "\u001b[49m" "Default"]])

(deftest test-background
  (testing "Set background color"
    (doseq [[color expected description] params-background]
      (testing description
        (is (= expected
               (control/background color)))
        (control/reset-style)))))

(def params-enable-style
  [[:bold "\u001b[1m" "Bold"]
   [:faint "\u001b[2m" "Faint (dim)"]
   [:italic "\u001b[3m" "Italic"]
   [:underline "\u001b[4m" "Underline"]
   [:blink "\u001b[5m" "Blink"]
   [:inverse "\u001b[7m" "Inverse"]
   [:invisible "\u001b[8m" "Invisible"]
   [:strikethrough "\u001b[9m" "Strike through"]])

(deftest test-enable-style
  (testing "Set style"
    (doseq [[color expected description] params-enable-style]
      (testing description
        (is (= expected
               (control/enable-style color)))
        (control/reset-style)))))

(def params-disable-style
  [[:bold "\u001b[22m" "Bold"]
   [:faint "\u001b[22m" "Faint"]
   [:italic "\u001b[23m" "Italic"]
   [:underline "\u001b[24m" "Underline"]
   [:blink "\u001b[25m" "Blink"]
   [:inverse "\u001b[27m" "Inverse"]
   [:invisible "\u001b[28m" "Invisible"]
   [:strikethrough "\u001b[29m" "Strike through"]])

(deftest test-disable-style
  (testing "Reset style"
    (doseq [[color expected description] params-disable-style]
      (testing description
        (is (= expected
               (control/disable-style color)))
        (control/reset-style)))))

(deftest test-reset-style
  (testing "Reset style"
    (is (= "\u001b[0m"
           (control/reset-style)))))

(def params-sgr
  [[[31] "\u001b[31m" "1 element"]
   [[31 42] "\u001b[31;42m" "2 elements"]
   [[31 42 1] "\u001b[31;42;1m" "3 elements"]])

(deftest test-sgr
  (testing "Compose styles"
    (doseq [[params expected description] params-sgr]
      (testing description
        (is (= expected
               (apply control/sgr params)))
        (control/reset-style)))))
