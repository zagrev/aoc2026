/**
 *
 */
package com.minethurn.aoc2026;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayInputStream;
import java.io.IOException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 *
 */
@SuppressWarnings("static-method")
class Aoc2aTest
{

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc2a#calcDistance(java.io.InputStream)}.
    *
    * @throws IOException
    */
   @Test
   void testCalcDistance_b() throws IOException
   {
      final Aoc2a aoc = new Aoc2a();
      final int distance = aoc.calcDistance(new ByteArrayInputStream("b".getBytes()));

      assertEquals(4, distance);
      assertEquals(4, aoc.getCurrentWaypoint());
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc2a#calcDistance(java.io.InputStream)}.
    *
    * @throws IOException
    */
   @Test
   void testCalcDistance_by() throws IOException
   {
      final Aoc2a aoc = new Aoc2a();
      aoc.setCurrentWaypoint(4);
      final int distance = aoc.calcDistance(new ByteArrayInputStream("y".getBytes()));

      assertEquals(4, distance);
      assertEquals(2, aoc.getCurrentWaypoint());
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc2a#calcDistance(java.io.InputStream)}.
    *
    * @throws IOException
    */
   @Test
   void testCalcDistance_g() throws IOException
   {
      final Aoc2a aoc = new Aoc2a();
      final int distance = aoc.calcDistance(new ByteArrayInputStream("g".getBytes()));

      assertEquals(3, distance);
      assertEquals(3, aoc.getCurrentWaypoint());
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc2a#calcDistance(java.io.InputStream)}.
    *
    * @throws IOException
    */
   @Test
   void testCalcDistance_o() throws IOException
   {
      final Aoc2a aoc = new Aoc2a();
      final int distance = aoc.calcDistance(new ByteArrayInputStream("o".getBytes()));

      assertEquals(1, distance);
      assertEquals(1, aoc.getCurrentWaypoint());
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc2a#calcDistance(java.io.InputStream)}.
    *
    * @throws IOException
    */
   @Test
   void testCalcDistance_ob() throws IOException
   {
      final Aoc2a aoc = new Aoc2a();
      aoc.setCurrentWaypoint(1);
      final int distance = aoc.calcDistance(new ByteArrayInputStream("b".getBytes()));

      assertEquals(3, distance);
      assertEquals(4, aoc.getCurrentWaypoint());
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc2a#calcDistance(java.io.InputStream)}.
    *
    * @throws IOException
    */
   @Test
   void testCalcDistance_ov() throws IOException
   {
      final Aoc2a aoc = new Aoc2a();
      aoc.setCurrentWaypoint(1);
      final int distance = aoc.calcDistance(new ByteArrayInputStream("v".getBytes()));

      assertEquals(4, distance);
      assertEquals(5, aoc.getCurrentWaypoint());
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc2a#calcDistance(java.io.InputStream)}.
    *
    * @throws IOException
    */
   @ParameterizedTest
   @CsvSource(value =
   { "obbvb, 16", "roygbv, 11", "vbgyor, 30", "vvvvvv, 35" })
   void testCalcDistance_path(final String path, final int expectedDistance) throws IOException
   {
      final Aoc2a aoc = new Aoc2a();
      final int distance = aoc.calcDistance(new ByteArrayInputStream(path.getBytes()));

      final var endingWaypointChar = path.charAt(path.length() - 1);
      final var endingWaypoint = switch (endingWaypointChar)
      {
      case 'r' -> 0;
      case 'o' -> 1;
      case 'y' -> 2;
      case 'g' -> 3;
      case 'b' -> 4;
      case 'v' -> 5;
      default -> throw new IllegalArgumentException("Invalid ending waypoint: " + endingWaypointChar);
      };

      assertEquals(expectedDistance, distance);
      assertEquals(endingWaypoint, aoc.getCurrentWaypoint());
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc2a#calcDistance(java.io.InputStream)}.
    *
    * @throws IOException
    */
   @Test
   void testCalcDistance_r() throws IOException
   {
      final Aoc2a aoc = new Aoc2a();
      final int distance = aoc.calcDistance(new ByteArrayInputStream("r".getBytes()));

      assertEquals(6, distance);
      assertEquals(0, aoc.getCurrentWaypoint());
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc2a#calcDistance(java.io.InputStream)}.
    *
    * @throws IOException
    */
   @Test
   void testCalcDistance_v() throws IOException
   {
      final Aoc2a aoc = new Aoc2a();
      final int distance = aoc.calcDistance(new ByteArrayInputStream("v".getBytes()));

      assertEquals(5, distance);
      assertEquals(5, aoc.getCurrentWaypoint());
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc2a#calcDistance(java.io.InputStream)}.
    *
    * @throws IOException
    */
   @Test
   void testCalcDistance_y() throws IOException
   {
      final Aoc2a aoc = new Aoc2a();
      final int distance = aoc.calcDistance(new ByteArrayInputStream("y".getBytes()));

      assertEquals(2, distance);
      assertEquals(2, aoc.getCurrentWaypoint());
   }

}
