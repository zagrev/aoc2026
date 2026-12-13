/**
*
*/
package com.minethurn.aoc2026;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.Point;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.converter.ConvertWith;
import org.junit.jupiter.params.provider.CsvSource;

/**
 *
 */
@SuppressWarnings("static-method")
class Aoc3bTest
{

   /**
    * @param ul
    * @param ur
    * @param ll
    * @param lr
    * @param size
    *           the size of the box
    */
   private void printBox(final Point ul, final Point ur, final Point ll, final Point lr, final int size)
   {
      final char[][] box = new char[size][size];
      for (int row = 0; row < size; row++)
      {
         for (int col = 0; col < size; col++)
         {
            box[row][col] = '.';
         }
      }

      box[ul.y][ul.x] = '#';
      box[ll.y][ll.x] = '#';
      box[ur.y][ur.x] = '#';
      box[lr.y][lr.x] = '#';

      for (int r = 0; r < size; r++)
      {
         System.out.println(new String(box[r]));
      }
   }

   /**
    *
    */
   private void printData(final Aoc3b aoc)
   {
      final String[] data = aoc.getData();
      for (final String element : data)
      {
         System.out.println(element);
      }
   }

   @ParameterizedTest
   @CsvSource(
   { """
         '#...#..
         .......
         ..#...#
         .......
         #...#..
         .......
         ..#...#',4
         '.##..
         .##.#
         .....
         #.##.
         ..##.',3
         '#.#.#
         .....
         #.#.#
         .....
         #.#.#',6
         '#####
         #####
         #####
         #####
         #####',50
         """ })
   void testOne(@ConvertWith(LinesToArrayConverter.class) final String[] data, final int expectedCount)
   {
      final Aoc3b aoc = new Aoc3b();
      aoc.setData(data);
      printData(aoc);
      final int count = aoc.countSquares();

      assertEquals(expectedCount, count);
   }

   @ParameterizedTest
   @CsvSource(
   { """
         '.#...
         ....#
         .....
         #....
         ...#.',1
         '....#..
         .......
         #......
         .......
         ......#
         .......
         ..#....',1
         '#..#..#
         .......
         .......
         #..#..#
         .......
         .......
         #..#..#',6
         '..#....
         ....#..
         .#....#
         ...#...
         #....#.
         ..#....
         ....#..',6
         '#.###
         .##.#
         ##.##
         .#.#.
         .##.#',5
         '#######
         #######
         #######
         #######
         #######
         #######
         #######',196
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
         .##.#', 5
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
         ..#...#',4
         '.##..
         .##.#
         .....
         #.##.
         ..##.',3
         '#.#.#
         .....
         #.#.#
         .....
         #.#.#',6
         '#####
         #####
         #####
         #####
         #####',50
         """ })
   void testOneLargeSquare(@ConvertWith(LinesToArrayConverter.class) final String[] data, final int expectedCount)
   {
      final Aoc3b aoc = new Aoc3b();
      aoc.setData(data);
      final int count = aoc.countSquares();

      assertEquals(expectedCount, count);
   }

   @ParameterizedTest
   @CsvSource("""
         5, 0, 0, 0, 4, 0, 0, 4, 4, 4
         5, 1, 1, 0, 4, 1, 0, 3, 3, 4
         5, 2, 2, 0, 4, 2, 0, 2, 2, 4
         5, 3, 3, 0, 4, 3, 0, 1, 1, 4
         5, 4, 4, 0, 4, 4, 0, 0, 0, 4
         """)
   public void testRotate(final int size, final int rotate, //
         final int expectedUlX, final int expectedUlY, //
         final int expectedUrX, final int expectedUrY, //
         final int expectedLlX, final int expectedLlY, //
         final int expectedLrX, final int expectedLrY)
   {
      final int row = 0;
      final int column = 0;

      // starting coordinates
      // ul = 0,0 ur = 0,4
      // ll = 4,0 lr = 4,4
      final Point ul = new Point(column, row);
      final Point ur = new Point(column + size - 1, row);
      final Point ll = new Point(column, row + size - 1);
      final Point lr = new Point(column + size - 1, row + size - 1);

      System.out.println("testRotate: size = " + size + ", rotate = " + rotate);
      printBox(ul, ur, ll, lr, size);
      System.out.println("-".repeat(size));

      Aoc3b.rotate(ul, ur, ll, lr, rotate);
      printBox(ul, ur, ll, lr, size);

      assertEquals(expectedUlY, ul.y);
      assertEquals(expectedUlX, ul.x);

      assertEquals(expectedUrY, ur.y);
      assertEquals(expectedUrX, ur.x);

      assertEquals(expectedLlY, ll.y);
      assertEquals(expectedLlX, ll.x);

      assertEquals(expectedLrY, lr.y);
      assertEquals(expectedLrX, lr.x);
   }
}
