/**
 *
 */
package com.minethurn.aoc2026;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.converter.ConvertWith;
import org.junit.jupiter.params.provider.CsvSource;

/**
 *
 */
@SuppressWarnings("static-method")
class Aoc3aTest
{

   @ParameterizedTest
   @CsvSource(
   { """
         '#...#
         .....
         .....
         .....
         #...#', 1
         '.#..#
         .....
         .....
         .#..#
         .....',1
         '.....
         .....
         .##..
         .##..
         .....',1
         '#.###
         .##.#
         ##.##
         .#.#.
         .##.#', 1
         '#..#
         .##.
         .##.
         #..#',2
         '#...#
         .....
         ..#.#
         .....
         #.#.#',2
         '#...#..
         .......
         ..#...#
         .......
         #...#..
         .......
         ..#...#',2
         '.##..
         .##.#
         .....
         #.##.
         ..##.',2
         '#.#.#
         .....
         #.#.#
         .....
         #.#.#',5
         '#####
         #####
         #####
         #####
         #####',30
         """ })
   void testOneLargeSquare(@ConvertWith(LinesToArrayConverter.class) final String[] data, final int expectedCount)
   {
      final Aoc3a aoc = new Aoc3a();
      aoc.setData(data);
      final int count = aoc.countSquares();

      assertEquals(expectedCount, count);
   }

}
