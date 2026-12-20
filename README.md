# org.pilosus/clj-gol

Conway's Game of Life: simple, terminal based implementation in Clojure.
See original Python implementation [here](https://github.com/pilosus/gol).

![screencast](https://blog.pilosus.org/images/gol.webp)

## Installation

Download from https://github.com/pilosus/clj-gol

## Usage

Run the project directly, via `:exec-fn` with sensible defaults for
randomly generated board:

    $ clojure -X:run


Pass game options explicitly:

    $ clojure -X:run :random true :height 40 :width 40 :density 0.5 \
      :color-live :yellow :color-dead :black


Use a seed file to initialise the game (mind the quotation marks!):

    $ clojure -X:run :seed '"resources/seeds/basic.txt"' \
        :delay 100 \
        :color-live :green \
        :color-dead :white


## Options

`:seed` is a path to a text file with the seed. Seed must be
represented in a matrix form. Rows are separated by a new line
character. Elements are separated by a single whitespace. Live cells
represented by `1`, dead cells by `0`.

`:random` initialises the board with random living cells when set to
`true`, when `:seed` is omitted and also by default. `:height` and
`:width` define the size of the board. `:density` accepts values from
`0.0` to `1.0` and defines the probability of a cell to be a living
one, e.g. `:density 0.3` means 30% chances of each cell to be a living
cell, i.e. for a board 10 x 10 expect around 30 cells to be living
ones.

`:delay` is a number of milliseconds before iterations.

`:color-live` and `:color-dead` is a color name for live cells and
dead cells respectively. Can be on of the following values: `:black`,
`:blue`, `:cyan`, `:green`, `:magenta`, `:red`, `:reset`, `:white`,
`:yellow`.


## Development

Run the project's tests:

    $ clojure -T:build test

Run the project's CI pipeline and build an uberjar:

    $ clojure -T:build ci

Run that uberjar:

    $ java -jar target/org.pilosus/clj-gol-0.1.1-SNAPSHOT.jar

## License

Copyright © 2023 Vitaly Samigullin

See [LICENSE](https://github.com/pilosus/clj-gol/tree/main/LICENSE)
