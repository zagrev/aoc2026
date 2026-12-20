/**
 *
 */
package com.minethurn.aoc2026;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

/**
 *
 */
@SuppressWarnings("static-method")
class Aoc5baiTest
{
   /**
    * Helper that runs Part 1 and Part 2 against the solver methods.
    */
   private record Result(long part1, long part2)
   {
   }

   /**
    * @param lines
    * @return
    */
   private Result solveBoard(final List<String> lines)
   {
      final int rows = lines.size();
      final int cols = lines.get(0).length();
      final char[][] grid = new char[rows][cols];
      int totalTraceCells = 0;

      for (int r = 0; r < rows; r++)
      {
         grid[r] = lines.get(r).toCharArray();
         for (int c = 0; c < cols; c++)
         {
            if (grid[r][c] != '#')
            {
               totalTraceCells++;
            }
         }
      }

      final int[][] domains = Aoc5bai.initDomains(grid);
      assertTrue(Aoc5bai.propagateLocal(domains), "Part 1 propagation should not fail");
      final long part1 = Aoc5bai.calculateScore(domains);

      final int[][] solved = Aoc5bai.searchPart2(domains, totalTraceCells);
      assertNotNull(solved, "Part 2 should find a single valid loop");
      final long part2 = Aoc5bai.calculateScore(solved);

      return new Result(part1, part2);
   }

   @Test
   void testLargerMainboard()
   {
      final List<String> input = List.of("..........", ".|.F..|...", "..|....-..", "...L.F-..J", "L...#...-.",
            ".....-...|", // Fixed: '.' goes before '|', not after
            "..7#L..|..", "|.........", "..||..-.-.", "..........");

      final Result result = solveBoard(input);

      assertEquals(1_853_455L, result.part1());
      assertEquals(2_663_193L, result.part2());
   }

   @Test
   void testSmallMainboard()
   {
      final List<String> input = List.of("...#..", "......", "F...F.", "L..7..", "......", "...#..");

      final Result result = solveBoard(input);

      assertEquals(290_521L, result.part1());
      assertEquals(662_985L, result.part2());
   }

   @Test
   void testTinyMainboard()
   {
      final List<String> input = List.of("...", ".#.", "...");

      final Result result = solveBoard(input);

      // Fully resolves into F-7 / |#| / L-J in Part 1 alone
      assertEquals(50_104L, result.part1());
      assertEquals(50_104L, result.part2());
   }
}
