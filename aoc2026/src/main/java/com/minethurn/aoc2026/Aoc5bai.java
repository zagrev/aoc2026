/**
 *
 */
package com.minethurn.aoc2026;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.List;

import lombok.Data;

/**
 * ### How the Combined Architecture Works 1. **Shared State (`int[][] domains`)** Every open tile holds a **6-bit
 * integer** representing which of the six shapes (`|`, `-`, `F`, `7`, `L`, `J`) are still legal at that coordinate (`0`
 * means `#` wall) [1.2.1]. Because Part 2 is a strict continuation of Part 1, you only parse and run initial
 * propagation once. 2. **Part 1: Fixpoint Local Propagation (`propagateLocal`)** For each direction `d`, `DIR_MASK[d]`
 * identifies which shapes connect toward neighbor `d`, and `OPP_MASK[d]` identifies which shapes on the neighbor
 * connect back. If a neighbor has **no** shapes with `OPP_MASK[d]`, the current cell strips `DIR_MASK[d]`. Conversely,
 * if the neighbor **only** has shapes with `OPP_MASK[d]`, the current cell must keep only `DIR_MASK[d]`. Once the queue
 * empties, `calculateScore` reads every tile where `Integer.bitCount(mask) == 1`, extracts its index via
 * `Integer.numberOfTrailingZeros(mask)`, and multiplies its base print time (`2, 3, 5, 7, 11, 13`) by `(1 + row + 1000
 * * col)`—leaving any still-ambiguous `.` cells out of the Part 1 sum [1.2.1]. 3. **Part 2: Subtour Pruning + MRV
 * Backtracking (`pruneSubtours` & `searchPart2`)** **Preventing early loops:** Without global connectivity checks, DFS
 * wastes time filling small pockets with closed rings [1.2.2]. `pruneSubtours` walks connected chains of
 * already-decided (`bitCount == 1`) cells. If a ring closes early (`openConnections == 0` with `componentSize <
 * totalTraceCells`), it immediately aborts the branch [1.2.2, 1.3.3]. If an open chain's two endpoints sit next to each
 * other (`Manhattan distance == 1`), it strips the shapes that would connect them into a premature cycle [1.2.5].
 * **Minimum Remaining Values (MRV):** Whenever both local propagation and subtour pruning stall, `searchPart2` picks an
 * undecided cell with the fewest remaining bits (usually `2`) and branches on each bit [1.2.2]. Clones use
 * `row.clone()` on primitive `int[]` arrays, keeping memory overhead tiny. (Note: Ensure your `calculateScore` uses
 * `long` rather than `int`, as Part 2 totals easily exceed the 32-bit signed integer limit [1.3.5].)*
 */
@SuppressWarnings("boxing")
@Data
public class Aoc5bai
{

   // Bit positions: 0:'|', 1:'-', 2:'F', 3:'7', 4:'L', 5:'J'
   static final int ALL_SHAPES = 0b111111;
   static final int[] BASE_TIME =
   { 2, 3, 5, 7, 11, 13 };

   // Direction masks: which shapes have an open port facing North, South, West, East
   static final int NORTH_MASK = 1 << 0 | 1 << 4 | 1 << 5; // |, L, J
   static final int SOUTH_MASK = 1 << 0 | 1 << 2 | 1 << 3; // |, F, 7
   static final int WEST_MASK = 1 << 1 | 1 << 3 | 1 << 5; // -, 7, J
   static final int EAST_MASK = 1 << 1 | 1 << 2 | 1 << 4; // -, F, L

   static final int[] DR =
   { -1, 1, 0, 0 }; // North, South, West, East
   static final int[] DC =
   { 0, 0, -1, 1 };
   static final int[] DIR_MASK =
   { NORTH_MASK, SOUTH_MASK, WEST_MASK, EAST_MASK };
   static final int[] OPP_MASK =
   { SOUTH_MASK, NORTH_MASK, EAST_MASK, WEST_MASK };

   /**
    * Sums base_time * (1 + row + 1000 * col) for every cell narrowed to a single shape.
    */
   static long calculateScore(final int[][] domains)
   {
      long total = 0;
      for (int r = 0; r < domains.length; r++)
      {
         for (int c = 0; c < domains[0].length; c++)
         { // Fixed: use domains[0].length
            final int mask = domains[r][c];
            if (Integer.bitCount(mask) == 1)
            {
               final int shapeIdx = Integer.numberOfTrailingZeros(mask);
               final long posFactor = 1L + r + 1000L * c;
               total += BASE_TIME[shapeIdx] * posFactor;
            }
         }
      }
      return total;
   }

   static int[][] cloneGrid(final int[][] src)
   {
      final int[][] dst = new int[src.length][];
      for (int r = 0; r < src.length; r++)
      {
         dst[r] = src[r].clone();
      }
      return dst;
   }

   /**
    * Converts the character grid into 6-bit masks and strips out-of-bounds/wall directions.
    */
   static int[][] initDomains(final char[][] grid)
   {
      final int rows = grid.length;
      final int cols = grid[0].length;
      final int[][] domains = new int[rows][cols];

      for (int r = 0; r < rows; r++)
      {
         for (int c = 0; c < cols; c++)
         {
            final char ch = grid[r][c];
            if (ch == '#')
            {
               domains[r][c] = 0;
               continue;
            }

            int mask = switch (ch)
            {
            case '|' -> 1 << 0;
            case '-' -> 1 << 1;
            case 'F' -> 1 << 2;
            case '7' -> 1 << 3;
            case 'L' -> 1 << 4;
            case 'J' -> 1 << 5;
            default -> ALL_SHAPES; // '.'
            };

            if (r == 0 || grid[r - 1][c] == '#')
            {
               mask &= ~NORTH_MASK;
            }
            if (r == rows - 1 || grid[r + 1][c] == '#')
            {
               mask &= ~SOUTH_MASK;
            }
            if (c == 0 || grid[r][c - 1] == '#')
            {
               mask &= ~WEST_MASK;
            }
            if (c == cols - 1 || grid[r][c + 1] == '#')
            {
               mask &= ~EAST_MASK;
            }

            domains[r][c] = mask;
         }
      }
      return domains;
   }

   /**
    * @param args
    * @throws Exception
    */
   public static void main(final String[] args) throws Exception
   {
      final List<String> lines = Files.readAllLines(Path.of("src/main/resources/input5.txt")).stream()
            .filter(s -> !s.isBlank()).toList();

      final int rows = lines.size();
      final int cols = lines.get(0).length();
      final char[][] grid = new char[rows][cols];
      for (int r = 0; r < rows; r++)
      {
         grid[r] = lines.get(r).toCharArray();
      }

      // Initialize domains and count total non-'#' trace tiles
      final int[][] domains = initDomains(grid);
      int totalTraceCells = 0;
      for (int r = 0; r < rows; r++)
      {
         for (int c = 0; c < cols; c++)
         {
            if (grid[r][c] != '#')
            {
               totalTraceCells++;
            }
         }
      }

      // --- PART 1: Propagate local neighbor constraints to fixpoint ---
      if (!propagateLocal(domains))
      {
         throw new IllegalStateException("Contradiction during Part 1 propagation");
      }
      final long part1Score = calculateScore(domains);
      System.out.println("Part 1: " + part1Score);

      // --- PART 2: Backtrack with subtour pruning to form 1 single loop ---
      final int[][] solved = searchPart2(domains, totalTraceCells);
      if (solved == null)
      {
         throw new IllegalStateException("No valid single-loop solution found");
      }
      final long part2Score = calculateScore(solved);
      System.out.println("Part 2: " + part2Score);
   }

   /**
    * Repeatedly narrows cell domains based on orthogonal neighbor compatibility. Returns false if any non-'#' cell
    * drops to 0 valid candidates.
    */
   static boolean propagateLocal(final int[][] domains)
   {
      final int rows = domains.length;
      final int cols = domains[0].length;
      final boolean[][] inQueue = new boolean[rows][cols];
      final ArrayDeque<Integer> queue = new ArrayDeque<>();

      for (int r = 0; r < rows; r++)
      {
         for (int c = 0; c < cols; c++)
         {
            if (domains[r][c] != 0)
            {
               queue.add(r * cols + c);
               inQueue[r][c] = true;
            }
         }
      }

      while (!queue.isEmpty())
      {
         final int pos = queue.poll();
         final int r = pos / cols;
         final int c = pos % cols;
         inQueue[r][c] = false;

         final int curMask = domains[r][c];
         int newMask = curMask;

         for (int d = 0; d < 4; d++)
         {
            final int nr = r + DR[d];
            final int nc = c + DC[d];
            if (nr < 0 || nr >= rows || nc < 0 || nc >= cols || domains[nr][nc] == 0)
            {
               continue; // Walls already stripped in initDomains
            }

            final int nMask = domains[nr][nc];
            final boolean neighborCanConnect = (nMask & OPP_MASK[d]) != 0;
            final boolean neighborCanDisconnect = (nMask & ~OPP_MASK[d]) != 0;

            // If neighbor CANNOT connect to us, remove our shapes that point to neighbor
            if (!neighborCanConnect)
            {
               newMask &= ~DIR_MASK[d];
            }
            // If neighbor MUST connect to us, remove our shapes that don't point to neighbor
            if (!neighborCanDisconnect)
            {
               newMask &= DIR_MASK[d];
            }
         }

         if (newMask == 0)
         {
            return false; // Contradiction
         }

         if (newMask != curMask)
         {
            domains[r][c] = newMask;
            for (int d = 0; d < 4; d++)
            {
               final int nr = r + DR[d];
               final int nc = c + DC[d];
               if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && domains[nr][nc] != 0 && !inQueue[nr][nc])
               {
                  queue.add(nr * cols + nc);
                  inQueue[nr][nc] = true;
               }
            }
         }
      }
      return true;
   }

   /**
    * Checks resolved chains (cells with 1 remaining candidate). 1. Rejects any closed ring shorter than
    * totalTraceCells. 2. Strips loop-closing shapes from adjacent endpoints of any open chain shorter than
    * totalTraceCells. Returns -1 on contradiction, 0 if unchanged, 1 if domains were narrowed.
    */
   static int pruneSubtours(final int[][] domains, final int totalTraceCells)
   {
      final int rows = domains.length;
      final int cols = domains[0].length;
      final boolean[][] visited = new boolean[rows][cols];
      boolean changed = false;

      for (int r = 0; r < rows; r++)
      {
         for (int c = 0; c < cols; c++)
         {
            if (visited[r][c] || Integer.bitCount(domains[r][c]) != 1)
            {
               continue;
            }

            final ArrayDeque<Integer> stack = new ArrayDeque<>();
            stack.push(r * cols + c);
            visited[r][c] = true;

            int componentSize = 0;
            int openConnections = 0;
            int end1 = -1, end2 = -1;

            while (!stack.isEmpty())
            {
               final int pos = stack.pop();
               final int cr = pos / cols;
               final int cc = pos % cols;
               componentSize++;

               final int mask = domains[cr][cc];
               for (int d = 0; d < 4; d++)
               {
                  if ((mask & DIR_MASK[d]) == 0)
                  {
                     continue;
                  }

                  final int nr = cr + DR[d];
                  final int nc = cc + DC[d];
                  if (Integer.bitCount(domains[nr][nc]) == 1)
                  {
                     if (!visited[nr][nc])
                     {
                        visited[nr][nc] = true;
                        stack.push(nr * cols + nc);
                     }
                  }
                  else
                  {
                     openConnections++;
                     if (end1 == -1)
                     {
                        end1 = pos;
                     }
                     else
                     {
                        end2 = pos;
                     }
                  }
               }
            }

            // Case A: Closed loop shorter than total board
            if (openConnections == 0)
            {
               if (componentSize < totalTraceCells)
               {
                  return -1;
               }
            }
            // Case B: Open chain of length >= 3 (length 2 endpoints are already connected to each other)
            else if (openConnections == 2 && componentSize >= 3 && componentSize < totalTraceCells && end1 != -1
                  && end2 != -1)
            {
               final int r1 = end1 / cols, c1 = end1 % cols;
               final int r2 = end2 / cols, c2 = end2 % cols;
               if (Math.abs(r1 - r2) + Math.abs(c1 - c2) == 1)
               {
                  final int d12 = r2 < r1 ? 0 : r2 > r1 ? 1 : c2 < c1 ? 2 : 3;
                  final int d21 = d12 ^ 1;

                  final int before1 = domains[r1][c1];
                  final int before2 = domains[r2][c2];
                  domains[r1][c1] &= ~DIR_MASK[d12];
                  domains[r2][c2] &= ~DIR_MASK[d21];

                  if (domains[r1][c1] == 0 || domains[r2][c2] == 0)
                  {
                     return -1;
                  }
                  if (domains[r1][c1] != before1 || domains[r2][c2] != before2)
                  {
                     changed = true;
                  }
               }
            }
         }
      }
      return changed ? 1 : 0;
   }

   /**
    * Depth-First Search with Minimum Remaining Values (MRV) heuristic for Part 2.
    */
   static int[][] searchPart2(final int[][] domains, final int totalTraceCells)
   {
      while (true)
      {
         if (!propagateLocal(domains))
         {
            return null;
         }
         final int status = pruneSubtours(domains, totalTraceCells);
         if (status == -1)
         {
            return null;
         }
         if (status == 0)
         {
            break;
         }
      }

      final int rows = domains.length;
      final int cols = domains[0].length; // Fixed: use domains[0].length
      int bestR = -1, bestC = -1, minBits = 7;

      for (int r = 0; r < rows; r++)
      {
         for (int c = 0; c < cols; c++)
         {
            final int bits = Integer.bitCount(domains[r][c]);
            if (bits > 1 && bits < minBits)
            {
               minBits = bits;
               bestR = r;
               bestC = c;
            }
         }
      }

      if (bestR == -1)
      {
         return domains;
      }

      final int candidates = domains[bestR][bestC];
      for (int bit = 0; bit < 6; bit++)
      {
         if ((candidates & 1 << bit) != 0)
         {
            final int[][] copy = cloneGrid(domains);
            copy[bestR][bestC] = 1 << bit;

            final int[][] result = searchPart2(copy, totalTraceCells);
            if (result != null)
            {
               return result;
            }
         }
      }
      return null;
   }
}
