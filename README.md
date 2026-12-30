# Advent of Code 2026

My advent-ures in code in [AOC 2026](https://adventofcode.com/2026), predominantly in my favourite language Clojure, but occasionally in something different if I'm feeling advent-urous.

Below is some commentary on the challenges. Look at the source(s) for more detail.

## Day 1

Not much to say about the first puzzle. `frequencies`  and `sort-by` make a welcome appearance and do the heavy lifting.

## Day 2

This one is simple enough if you map the letters to an integer group modulo 6, with a slight twist when it comes to the zero. A simple fold traverses the program in part 1. In part 2, there is a clear pattern to the rearranged programs. Spot that and you're done.

## Day 3

The difficulty lifts a little and we're looking for points that define a square. Some filtering on row and column numbers is straightforward for part 1, but part 2 throws a curve ball in that we need to look for rotated squares as well, and on any angle. 

Some basic geometry helps but the integer grid makes it hard to ensure that your calculated points lie exactly where you need them. Importantly, the puzzle question is also not at all clear on what a rotation looks like for non-trivial cases so the sample answers are not obvious. I'm disappointed with this one, and may come back to it later.

## Day 4

And then there's day 4. At this point I have no idea how to solve this, and I'm resisting the urge to go look at Reddit for clues. I get the problem but have no starting point for how to attack it other than brute force, which I want to avoid. I will give it some thought in my spare moments but for now, will move on. Some days in, I have been thinking about this and understand the problem better, but haven't yet come up with an elegant solution. 

So it turns out that I was way overthinking this, and looking at someone's very simple Haskell solution showed me the way. I turned it into elegant Clojure and parts 1 and 2 popped out quickly.

## Day 5

This one is about building a toy microcontroller. Half the battle is parsing the input, so I pulled out `instaparser` and wrote a grammar for the input data. Part 1 required executing all the possible programs and tallying the outputs. For part 2, Claude and I turned it around to list all the destinations and see how many ways we can get to them. A joint effort.

## Day 6

My thinking on part 1 was that this is a graph problem so I pulled out `ubergraph` to find the point that was the furthest from the perimeter. That worked fine. Part 2 is more of a challenge because we need to assign coordinates for an arbitrary orientation to the graph nodes. We test which orientation (reflections and rotations) fit the given coordinates and then extrapolate the coordinates to the other nodes.

## Day 7

The first challenge in part 1 is to parse the input, so I pulled out `instaparser` again, and got it to generate me a nice tree structure that I could then recurse to find the coordinates of the shovel, which was a nice elegant solution. Part 2, however, is a beast, and everyone is finding it hard. I'm keen to move on, so unlikely to finish this one.

## Day 8

Part 1 is a doddle. We just iterate the algorithm over a few steps and extract the answer. But that's not going to cut it for part 2 of course, given the massive number. So we need to find a formula that gives us the symbol at a given position based on a finite input list. Claude took the lead in developing that formula, and then we plugged it in. Done.


