/**
 *
 */
package com.minethurn.aoc2026;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

import lombok.Data;

/**
 *
 */
@Data
public class Aoc2a
{

   /**
    * @param args
    * @throws IOException
    */
   public static void main(final String[] args) throws IOException
   {
      final Aoc2a aoc = new Aoc2a();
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
      while ((c = input.read()) != -1)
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
