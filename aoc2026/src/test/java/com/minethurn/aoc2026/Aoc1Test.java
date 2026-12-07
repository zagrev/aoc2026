/**
 *
 */
package com.minethurn.aoc2026;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.IOException;

import org.junit.jupiter.api.Test;

/**
 *
 */
@SuppressWarnings("static-method")
class Aoc1Test
{

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc1#getToken(java.lang.String)}.
    */
   @Test
   void testGetTokenAlreadyExists()
   {
      final Aoc1 aoc = new Aoc1();
      final var map = aoc.getAllCounts();
      map.put("1234", aoc.new StringCount("1234"));
      final var sc = aoc.getToken("1234");

      assertNotNull(sc);
      assertEquals("1234", sc.getValue());
      assertEquals(0, sc.getCount().get());
      assertEquals(map.get("1234"), sc);
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc1#getToken(java.lang.String)}.
    */
   @Test
   void testGetTokenNonExistent()
   {
      final Aoc1 aoc = new Aoc1();
      final var map = aoc.getAllCounts();
      final var sc = aoc.getToken("1234");

      assertNotNull(sc);
      assertEquals("1234", sc.getValue());
      assertEquals(0, sc.getCount().get());
      assertEquals(map.get("1234"), sc);
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc1#getTop(int)}.
    */
   @Test
   void testGetTop1()
   {
      final Aoc1 aoc = new Aoc1();
      final var map = aoc.getAllCounts();
      for (int i = 1; i < 5; i++)
      {
         final var sc = aoc.new StringCount("" + i);
         sc.getCount().set(i);
         map.put(sc.getValue(), sc);
      }

      final var list = aoc.getTop(1);
      assertNotNull(list);
      assertEquals(1, list.size());

      final var sc = list.get(0);
      assertEquals("4", sc.getValue());
      assertEquals(4, sc.getCount().get());
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc1#getTop(int)}.
    */
   @Test
   void testGetTop3()
   {
      final Aoc1 aoc = new Aoc1();
      final var map = aoc.getAllCounts();
      for (int i = 1; i < 5; i++)
      {
         final var sc = aoc.new StringCount("" + i);
         sc.getCount().set(i);
         map.put(sc.getValue(), sc);
      }

      final var list = aoc.getTop(3);
      assertNotNull(list);
      assertEquals(3, list.size());

      var sc = list.get(0);
      assertEquals("4", sc.getValue());
      assertEquals(4, sc.getCount().get());

      sc = list.get(1);
      assertEquals("3", sc.getValue());
      assertEquals(3, sc.getCount().get());

      sc = list.get(2);
      assertEquals("2", sc.getValue());
      assertEquals(2, sc.getCount().get());
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc1#readInput(java.lang.String)}.
    *
    * @throws IOException
    */
   @Test
   void testReadInput() throws IOException
   {
      final Aoc1 aoc = new Aoc1();
      final var map = aoc.getAllCounts();

      aoc.readInput("src/test/resources/input1.txt");

      assertEquals(6, map.size());

   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc1#readInput(java.lang.String)}.
    *
    * @throws IOException
    */
   @Test
   void testReadInputValidateTop() throws IOException
   {
      final Aoc1 aoc = new Aoc1();
      final var map = aoc.getAllCounts();

      aoc.readInput("src/test/resources/input1.txt");

      assertEquals(6, map.size());
      final var list = aoc.getTop(3);
      assertEquals("57", list.get(0).getValue());
      assertEquals("43", list.get(1).getValue());
      assertEquals("76", list.get(2).getValue());

      final var product = Integer.parseInt(list.get(0).getValue()) //
            * Integer.parseInt(list.get(1).getValue()) //
            * Integer.parseInt(list.get(2).getValue());

      assertEquals(186276, product);
   }

}
