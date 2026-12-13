/**
 *
 */
package com.minethurn.aoc2026;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import lombok.Data;

/**
 *
 */
@Data
public class Aoc3a
{
   /**
    * @param args
    * @throws IOException
    * @throws FileNotFoundException
    */
   public static void main(final String[] args) throws FileNotFoundException, IOException
   {
      final Aoc3a aoc = new Aoc3a();

      try (var input = new BufferedReader(new FileReader("src/main/resources/input3.txt")))
      {
         aoc.readInput(input);
      }

      final int count = aoc.countSquares();
      System.out.println("Number of squares = " + count);
   }

   /** the data */
   private String[] data;

   /**
    * @return the number of squares found in the data
    */
// @SuppressWarnings("boxing")
   public int countSquares()
   {
      int count = 0;
      final int length = data[0].length();

      for (int size = 1; size < length; size++)
      {
         final int maxOffset = length - size;
         for (int row = 0; row < maxOffset; row++)
         {
            final String upper = data[row];
            final String lower = data[row + size];
            for (int column = 0; column < maxOffset; column++)
            {
// System.out.println(String.format("row,col = %d %d, size = %d, line = \"%s\", Found (%c%c%c%c)", row,
// column, size, upper, upper.charAt(column), upper.charAt(column + size), lower.charAt(column),
// lower.charAt(column + size)));
               if (upper.charAt(column) == '#' && upper.charAt(column + size) == '#' //
                     && lower.charAt(column) == '#' && lower.charAt(column + size) == '#')
               {
                  count++;
               }
            }
         }
      }
      return count;
   }

   /**
    * @param input
    * @throws IOException
    */
   public void readInput(final BufferedReader input) throws IOException
   {
      final ArrayList<String> inputLines = new ArrayList<>();
      String line;

      while ((line = input.readLine()) != null)
      {
         if (!line.isBlank())
         {
            inputLines.add(line);
         }
      }

      data = inputLines.toArray(String[]::new);
   }

}
