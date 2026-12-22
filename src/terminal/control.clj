;; based on the xterm control sequences manual
;; https://invisible-island.net/xterm/ctlseqs/ctlseqs.html
(ns terminal.control
  "Control terminal with ANSI X3.64/ECMA-48 for escape sequences"
  (:require [clojure.string :as string]))

;; Constants

(def ^:private esc "\u001b")  ;; char 27 or \033

(def ^:private csi (str esc "["))

(def ^:private erase-in-display-modes
  {:below 0
   :above 1
   :all 2
   :saved-lines 3})

(def ^:private erase-in-line-modes
  {:right 0
   :left 1
   :all 2})

(def ^:private foreground-colors
  {:black 30
   :red 31
   :green 32
   :yellow 33
   :blue 34
   :magenta 35
   :cyan 36
   :white 37
   :default 39})

(def ^:private background-colors
  {:black 40
   :red 41
   :green 42
   :yellow 43
   :blue 44
   :magenta 45
   :cyan 46
   :white 47
   :default 49})

(def ^:private style-enable-codes
  {:bold 1
   :faint 2
   :italic 3
   :underline 4
   :blink 5
   :inverse 7
   :invisible 8
   :strikethrough 9})

(def ^:private style-disable-codes
  {:bold 22
   :faint 22
   :italic 23
   :underline 24
   :blink 25
   :inverse 27
   :invisible 28
   :strikethrough 29})

;;
;; Functions
;;

;; Cursor

(defn cursor-position
  "Cursor Position (CUP): move cursor to the given position.
   NB! xterm positions are 1-based with the default one being [1, 1]"
  [row col]
  {:pre [(pos-int? row) (pos-int? col)]}
  (str csi row ";" col "H"))

(defn show-cursor
  "Show cursor (DECTCEM) with Private Mode Set (DECSET)"
  []
  (str csi "?" 25 "h"))

(defn hide-cursor
  "Hide cursor (DECTCEM) with Private Mode Reset (DECRSTT)"
  []
  (str csi "?" 25 "l"))

;; Erasing

(defn clear-screen
  "Erase in Display (ED)"
  ([mode]
   {:pre [(contains? erase-in-display-modes mode)]}
   (str csi (mode erase-in-display-modes) "J"))
  ([]
   (clear-screen :all)))

(defn clear-line
  "Erase in Line (EL): clear the line"
  ([mode]
   {:pre [(contains? erase-in-line-modes mode)]}
   (str csi (mode erase-in-line-modes) "K"))
  ([]
   (clear-line :all)))

;; Screen buffer modes

(defn alternate-screen-buffer
  "Alternate screen buffer

  Normal Screen Buffer allows to scroll back.

  Alternate Screen Buffer is exactly as large as the display. When
  active it doesn't allow to scroll back."
  []
  (str csi "?" 1049 "h"))

(defn normal-screen-buffer
  "Use Normal Screen Buffer and restore cursor"
  []
  (str csi "?" 1 0 4 9 "l"))

;; Colors & Styles

(defn foreground
  "Set foreground color"
  ([color]
   {:pre [(contains? foreground-colors color)]}
   (str csi (color foreground-colors) "m"))
  ([]
   (foreground :default)))

(defn background
  "Set background color"
  ([color]
   {:pre [(contains? background-colors color)]}
   (str csi (color background-colors) "m"))
  ([]
   (background :default)))

(defn enable-style
  "Set style"
  [style]
  {:pre [(contains? style-enable-codes style)]}
  (str csi (style style-enable-codes) "m"))

(defn disable-style
  "Reset style"
  [style]
  {:pre [(contains? style-disable-codes style)]}
  (str csi (style style-disable-codes) "m"))

(defn reset-style
  "Set style to normal (default)"
  []
  (str csi 0 "m"))

(defn sgr
  "General SGR composition for colors and styles"
  [& params]
  (str csi (string/join ";" params) "m"))
