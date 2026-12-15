# Advent of Code 2026 — Clojure

Run commands from this directory.

## REPL

```sh
clj
```

Save your personal puzzle input as `resources/inputs/day01.txt` (ignored by Git).

```clojure
(require '[day01 :as day01]
         '[clojure.java.io :as io])

(def input
  (-> (io/resource "inputs/day01.txt")
      slurp
      day01/parse-input))

(day01/part1 input)
(day01/part2 input)

;; Reload after editing the solution:
(require 'day01 :reload)
```

## Tests

```sh
clojure -M:test
```

For a REPL with test namespaces available:

```sh
clj -A:test
```

Add each new day as `src/day02.clj` and `test/day02_test.clj`, and register
its test namespace in `test/test_runner.clj`.
