# Advent of Code 2026

My advent-ures in code in [AOC 2026](https://adventofcode.com/2026), predominantly in my favourite language Clojure, but occasionally in something different if I'm feeling advent-urous.

Below is some commentary on the challenges. Look at the source(s) for more detail.

## Day 1

Not much to say about the first puzzle. `frequencies`  and `sort-by` make a welcome appearance and do the heavy lifting.

## Day 2

This one is simple enough if you map the letters to an integer group modulo 6, with a slight twist when it comes to the zero. A simple fold traverses the program in part 1. In part 2, there is a clear pattern to the rearranged programs. Spot that and you're done.
