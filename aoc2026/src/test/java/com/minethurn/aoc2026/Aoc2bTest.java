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
class Aoc2bTest
{

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc2b#calcDistance(java.io.InputStream)}.
    *
    * @throws IOException
    */
   @Test
   void testCalcDistance_b() throws IOException
   {
      final Aoc2b aoc = new Aoc2b();
      final int distance = aoc.calcDistance(new ByteArrayInputStream("b".getBytes()));

      assertEquals(4, distance);
      assertEquals(4, aoc.getCurrentWaypoint());
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc2b#calcDistance(java.io.InputStream)}.
    *
    * @throws IOException
    */
   @Test
   void testCalcDistance_by() throws IOException
   {
      final Aoc2b aoc = new Aoc2b();
      aoc.setCurrentWaypoint(4);
      final int distance = aoc.calcDistance(new ByteArrayInputStream("y".getBytes()));

      assertEquals(4, distance);
      assertEquals(2, aoc.getCurrentWaypoint());
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc2b#calcDistance(java.io.InputStream)}.
    *
    * @throws IOException
    */
   @Test
   void testCalcDistance_g() throws IOException
   {
      final Aoc2b aoc = new Aoc2b();
      final int distance = aoc.calcDistance(new ByteArrayInputStream("g".getBytes()));

      assertEquals(3, distance);
      assertEquals(3, aoc.getCurrentWaypoint());
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc2b#calcDistance(java.io.InputStream)}.
    *
    * @throws IOException
    */
   @Test
   void testCalcDistance_o() throws IOException
   {
      final Aoc2b aoc = new Aoc2b();
      final int distance = aoc.calcDistance(new ByteArrayInputStream("o".getBytes()));

      assertEquals(1, distance);
      assertEquals(1, aoc.getCurrentWaypoint());
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc2b#calcDistance(java.io.InputStream)}.
    *
    * @throws IOException
    */
   @Test
   void testCalcDistance_ob() throws IOException
   {
      final Aoc2b aoc = new Aoc2b();
      aoc.setCurrentWaypoint(1);
      final int distance = aoc.calcDistance(new ByteArrayInputStream("b".getBytes()));

      assertEquals(3, distance);
      assertEquals(4, aoc.getCurrentWaypoint());
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc2b#calcDistance(java.io.InputStream)}.
    *
    * @throws IOException
    */
   @Test
   void testCalcDistance_ov() throws IOException
   {
      final Aoc2b aoc = new Aoc2b();
      aoc.setCurrentWaypoint(1);
      final int distance = aoc.calcDistance(new ByteArrayInputStream("v".getBytes()));

      assertEquals(4, distance);
      assertEquals(5, aoc.getCurrentWaypoint());
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc2b#calcDistance(java.io.InputStream)}.
    *
    * @throws IOException
    */
   @ParameterizedTest
   @CsvSource(value =
   { "obbvb, 25", "roygbv, 31", "vbgyor, 31", "vvvvvv, 35", // "rvbgyo"
         "vbbbo, 25", "rvbgyo, 31", "rvbgyo, 31", "vvvvvv, 35" })
   void testCalcDistance_path(final String path, final int expectedDistance) throws IOException
   {
      final Aoc2b aoc = new Aoc2b();
      final int distance = aoc.calcDistance(new ByteArrayInputStream(path.getBytes()));

      assertEquals(expectedDistance, distance);
      if (path.contains("o"))
      {
         assertEquals(1, aoc.getCurrentWaypoint());
      }
      else if (path.contains("y"))
      {
         assertEquals(2, aoc.getCurrentWaypoint());
      }
      else if (path.contains("g"))
      {
         assertEquals(3, aoc.getCurrentWaypoint());
      }
      else if (path.contains("b"))
      {
         assertEquals(4, aoc.getCurrentWaypoint());
      }
      else if (path.contains("v"))
      {
         assertEquals(5, aoc.getCurrentWaypoint());
      }
      else if (path.contains("r"))
      {
         assertEquals(0, aoc.getCurrentWaypoint());
      }
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc2b#calcDistance(java.io.InputStream)}.
    *
    * @throws IOException
    */
   @Test
   void testCalcDistance_r() throws IOException
   {
      final Aoc2b aoc = new Aoc2b();
      final int distance = aoc.calcDistance(new ByteArrayInputStream("r".getBytes()));

      assertEquals(6, distance);
      assertEquals(0, aoc.getCurrentWaypoint());
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc2b#calcDistance(java.io.InputStream)}.
    *
    * @throws IOException
    */
   @Test
   void testCalcDistance_v() throws IOException
   {
      final Aoc2b aoc = new Aoc2b();
      final int distance = aoc.calcDistance(new ByteArrayInputStream("v".getBytes()));

      assertEquals(5, distance);
      assertEquals(5, aoc.getCurrentWaypoint());
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc2b#calcDistance(java.io.InputStream)}.
    *
    * @throws IOException
    */
   @Test
   void testCalcDistance_y() throws IOException
   {
      final Aoc2b aoc = new Aoc2b();
      final int distance = aoc.calcDistance(new ByteArrayInputStream("y".getBytes()));

      assertEquals(2, distance);
      assertEquals(2, aoc.getCurrentWaypoint());
   }

}
