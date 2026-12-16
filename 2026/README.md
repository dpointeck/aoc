# Advent of Code 2026 — Kotlin

Run commands from this directory. The Gradle wrapper downloads Gradle and
Kotlin; you only need a JDK 21.

## Run a day

Save your personal puzzle input as `src/main/resources/day01.txt` (ignored by Git).

```sh
./gradlew run            # day 01
./gradlew run -Pday=02   # any other day
```

## Tests

```sh
./gradlew test
```

## Adding a day

Create `src/main/kotlin/day02/Day02.kt` in `package day02` with a top-level
`main`, and its tests in `src/test/kotlin/day02/Day02Test.kt`. Read input with
`aoc.readInput("day02.txt")`. Gradle finds new tests on its own.

In IntelliJ IDEA, open this directory as a Gradle project; the gutter icons
next to `main` and each test run them directly.
