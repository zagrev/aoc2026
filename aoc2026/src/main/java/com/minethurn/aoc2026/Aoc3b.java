/**
 *
 */
package com.minethurn.aoc2026;

import java.awt.Point;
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
public class Aoc3b
{
   /**
    * @param args
    * @throws IOException
    * @throws FileNotFoundException
    */
   public static void main(final String[] args) throws FileNotFoundException, IOException
   {
      final Aoc3b aoc = new Aoc3b();

      try (var input = new BufferedReader(new FileReader("src/main/resources/input3.txt")))
      {
         aoc.readInput(input);
      }

      final int count = aoc.countSquares();
      System.out.println("Number of squares = " + count);
   }

   /**
    * @param ul
    * @param ur
    * @param ll
    * @param lr
    * @param rotate
    */
   public static void rotate(final Point ul, final Point ur, final Point ll, final Point lr, final int rotate)
   {
      ul.x += rotate;
      ur.y += rotate;
      ll.y -= rotate;
      lr.x -= rotate;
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

      // for each size square that fits into the data size
      for (int size = 1; size < length; size++)
      {
         final int maxOffset = length - size;
         // for each row and column of the data
         for (int row = 0; row < maxOffset; row++)
         {
            // for each column, if the square fits into the data
            for (int column = 0; column < maxOffset; column++)
            {
               final Point ul = new Point(column, row);
               final Point ur = new Point(column + size, row);
               final Point ll = new Point(column, row + size);
               final Point lr = new Point(column + size, row + size);

               for (int rotate = 0; rotate < size; rotate++)
               {

                  if (data[ul.y].charAt(ul.x) == '#' //
                        && data[ur.y].charAt(ur.x) == '#' //
                        && data[ll.y].charAt(ll.x) == '#' //
                        && data[lr.y].charAt(lr.x) == '#')
                  {
                     System.out.println(
                           "Found square at " + row + ", " + column + ", rotate " + rotate + ", size = " + size);
                     count++;
                  }
                  rotate(ul, ur, ll, lr, 1);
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
