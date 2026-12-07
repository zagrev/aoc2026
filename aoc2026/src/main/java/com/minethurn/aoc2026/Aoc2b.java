/**
 *
 */
package com.minethurn.aoc2026;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

import lombok.Data;

/**
 *
 */
@Data
public class Aoc2b
{

   /**
    * @param args
    * @throws IOException
    */
   public static void main(final String[] args) throws IOException
   {
      final Aoc2b aoc = new Aoc2b();
      try (var input = new BufferedInputStream(new FileInputStream("src/main/resources/input2.txt")))
      {
         System.out.println(String.format("Total distance = %d", Integer.valueOf(aoc.calcDistance(input))));
      }

   }

   /** the current waypoint for the robot */
   private int currentWaypoint = 0;
   /** the next waypoint for the robot */
   private int nextWaypoint = 0;

   /**
    * calculate the distance to traverse the input
    *
    * @param input
    * @return the total distance traveled
    * @throws IOException
    */
   public int calcDistance(final InputStream input) throws IOException
   {
      final String path = "roygbv";

      int countR = 0;
      int countO = 0;
      int countY = 0;
      int countG = 0;
      int countB = 0;
      int countV = 0;

      final var bytes = input.readAllBytes();
      for (final byte element : bytes)
      {
         switch (element)
         {
         case (byte) 'r' -> countR++;
         case 'o' -> countO++;
         case 'y' -> countY++;
         case 'g' -> countG++;
         case 'b' -> countB++;
         case 'v' -> countV++;
         default -> throw new IllegalArgumentException("Unexpected value: " + element);
         }
      }
      // I want to sort the input in this order: "rvbgyo"
      final StringBuilder buffer = new StringBuilder(bytes.length);
      buffer.append(String.valueOf("r").repeat(countR));
      buffer.append(String.valueOf("v").repeat(countV));
      buffer.append(String.valueOf("b").repeat(countB));
      buffer.append(String.valueOf("g").repeat(countG));
      buffer.append(String.valueOf("y").repeat(countY));
      buffer.append(String.valueOf("o").repeat(countO));

      final var orderedInput = new ByteArrayInputStream(buffer.toString().getBytes());

      final int[][] distance =
      {
            { 6, 1, 2, 3, 4, 5 },
            { 5, 6, 1, 2, 3, 4 },
            { 4, 5, 6, 1, 2, 3 },
            { 3, 4, 5, 6, 1, 2 },
            { 2, 3, 4, 5, 6, 1 },
            { 1, 2, 3, 4, 5, 6 } };

      int total = 0;

      int c;
      while ((c = orderedInput.read()) != -1)
      {
         nextWaypoint = path.indexOf(c);
         if (nextWaypoint == -1)
         {
            throw new IllegalArgumentException("Invalid character read: " + c);
         }

         total += distance[currentWaypoint][nextWaypoint];
         currentWaypoint = nextWaypoint;
      }
      return total;
   }

}
