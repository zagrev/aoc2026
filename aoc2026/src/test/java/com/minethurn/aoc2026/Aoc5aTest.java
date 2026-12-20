/**
 *
 */
package com.minethurn.aoc2026;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.converter.ArgumentConversionException;
import org.junit.jupiter.params.converter.ConvertWith;
import org.junit.jupiter.params.converter.SimpleArgumentConverter;
import org.junit.jupiter.params.provider.CsvSource;

/**
 *
 */
@SuppressWarnings(
{ "static-method", "boxing" })
class Aoc5aTest
{
   /**
    *
    */
   public static class PcbConverter extends SimpleArgumentConverter
   {

      @Override
      protected Object convert(final Object source, final Class<?> targetType) throws ArgumentConversionException
      {
         if (source == null)
         {
            return new String[0];
         }
         if (source instanceof final String str && targetType == ArrayList.class)
         {
            // Splits on \n or \r\n
            final var list = new ArrayList<String>();
            for (final String l : str.split("\\R"))
            {
               list.add(l);
            }
            return list;
         }
         throw new ArgumentConversionException("Cannot convert " + source + " to " + targetType);
      }
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc5a#isDone()}.
    */
   @ParameterizedTest
   @CsvSource(
   { """
         '...
         ...
         ...', false
         '#F-7
         FJF-J', true
         """ })
   void testIsDone(@ConvertWith(PcbConverter.class) final ArrayList<String> testPcb, final boolean expectedResult)
   {
      final Aoc5a aoc = new Aoc5a();
      aoc.setPcb(testPcb);
      assertEquals(expectedResult, aoc.isDone());
   }

   @Test
   public void testMath()
   {
      final int row = 25;
      final int col = 2;
      final int cTime = 13;
      final int result = (1 + row + col * 1000) * cTime;
      assertEquals(26338, result);
   }

   @ParameterizedTest
   @CsvSource(
   { """
         F, 5
         .F,5005
         ..F,10005
         '.
         F',10
         '.
         .
         F',15
         '.-',3003
         '..-',6003
         'F-',3008
         'F-7
         |#|
         L-J',50104
         'F-7#F7
         L.....
         F..JF.
         L..7..
         F.....
         L-J#LJ',290521
         """ })
   public void testPrintTime(@ConvertWith(PcbConverter.class) final ArrayList<String> pcb, final int expectedCost)
   {
      final Aoc5a aoc = new Aoc5a();
      aoc.setPcb(pcb);
      final long actualCost = aoc.determinePrintCost();

      assertEquals(expectedCost, actualCost);
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc5a#processFirstLine()}.
    */
   @ParameterizedTest
   @CsvSource(
   { """
         #.#, #.#
         ..#, ..#
         |.#, |.#
         -.#, -.#
         F.#, F.#
         7.#, 7.#
         L.#, L.#
         J.#, J.#
         """, """
         #.., #..
         ..., ...
         |.., |..
         -.., -..
         F.., F..
         7.., 7..
         L.., L..
         J.., J..
         """, """
         #.|, #.|
         ..|, ..|
         |.|, |.|
         -.|, -.|
         F.|, F.|
         7.|, 7.|
         L.|, L.|
         J.|, J.|
         """, """
         #.-, #.-
         ..-, ..-
         |.-, |.-
         -.-, ---
         F.-, F--
         7.-, 7.-
         L.-, L--
         J.-, J.-
         """, """
         #.F, #.F
         ..F, ..F
         |.F, |.F
         -.F, -.F
         F.F, F.F
         7.F, 7.F
         L.F, L.F
         J.F, J.F
         """, """
         #.7, #.7
         ..7, ..7
         |.7, |.7
         -.7, --7
         F.7, F-7
         7.7, 7.7
         L.7, L-7
         J.7, J.7
         """, """
         #.L, #.L
         ..L, ..L
         |.L, |.L
         -.L, -.L
         F.L, F.L
         7.L, 7.L
         L.L, L.L
         J.L, J.L
         """, """
         #.J, #.J
         ..J, ..J
         |.J, |.J
         -.J, --J
         F.J, F-J
         7.J, 7.J
         L.J, L-J
         J.J, J.J
         """, """
         #|J, #|J
         |.J, |.J
         ||J, ||J
         |-J, |-J
         F|J, F|J
         7|J, 7|J
         L|J, L|J
         J|J, J|J
         """ })
   void testProcessHorizontal(final String testTopLine, final String expectedResult)
   {
      final String actualResult = Aoc5a.processHorizontal(testTopLine);

      assertEquals(expectedResult, actualResult);
   }

   @ParameterizedTest
   @CsvSource(
   { """
         '...#..
         ......
         F...F.
         L..7..
         ......
         ...#..', \
         'F.7#F7
         L.....
         F..JF.
         L..7..
         F.....
         L.J#LJ'
         'F-7#F7
         L.....
         F..JF.
         L..7..
         F.....
         L-J#LJ', \
         'F-7#F7
         L.....
         F..JF.
         L..7..
         F.....
         L-J#LJ'
         """ })
   void testProcessOnePass(@ConvertWith(PcbConverter.class) final ArrayList<String> pcb,
         @ConvertWith(PcbConverter.class) final ArrayList<String> expectedResult)
   {
      final Aoc5a aoc = new Aoc5a();
      aoc.setPcb(pcb);

      Aoc5a.printPcb("initial", pcb);

      aoc.processOnePass();
      Aoc5a.printPcb("after one pass", aoc.getPcb());

      assertEquals(expectedResult, aoc.getPcb());
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc5a#processFirstLine()}.
    */
   @ParameterizedTest
   @CsvSource(
   { """
         #, ., #, .
         ., ., #, .
         |, ., #, .
         -, ., #, .
         F, ., #, .
         7, ., #, .
         L, ., #, .
         J, ., #, .
         """, """
         #, ., ., .
         ., ., ., .
         |, ., ., .
         -, ., ., .
         F, ., ., .
         7, ., ., .
         L, ., ., .
         J, ., ., .
         """, """
         #, ., |, .
         ., ., |, .
         |, ., |, |
         -, ., |, .
         F, ., |, |
         7, ., |, |
         L, ., |, .
         J, ., |, .
         """, """
         #, ., -, .
         ., ., -, .
         |, ., -, .
         -, ., -, .
         F, ., -, .
         7, ., -, .
         L, ., -, .
         J, ., -, .
         """, """
         #, ., F, .
         ., ., F, .
         |, ., F, .
         -, ., F, .
         F, ., F, .
         7, ., F, .
         L, ., F, .
         J, ., F, .
         """, """
         #, ., 7, .
         ., ., 7, .
         |, ., 7, .
         -, ., 7, .
         F, ., 7, .
         7, ., 7, .
         L, ., 7, .
         J, ., 7, .
         """, """
         #, ., L, .
         ., ., L, .
         |, ., L, |
         -, ., L, .
         F, ., L, |
         7, ., L, |
         L, ., L, .
         J, ., L, .
         """, """
         #, ., J, .
         ., ., J, .
         |, ., J, |
         -, ., J, .
         F, ., J, |
         7, ., J, |
         L, ., J, .
         J, ., J, .
         """ })
   void testProcessVertical(final String top, final String middle, final String bottom, final String expectedResult)
   {
      final String actualResult = Aoc5a.processVertical(top, middle, bottom);

      assertEquals(expectedResult, actualResult);
   }

   @ParameterizedTest
   @CsvSource(
   { """
         '..........
         .|.F..|...
         ..|....-..
         ...L.F-..J
         L...#...-.
         .....-...|
         ..7#L..|..
         |.........
         ..||..-.-.
         ..........', \
         'F7F-.....7
         |||F..|L..
         ..||FJL-..
         ...LJF-..J
         L..7#L..-7
         F..JF-.F7|
         |F7#L..|||
         |||F...JLJ
         ||||..---7
         LJLJL----J'
         """ })
   void testResolve(@ConvertWith(PcbConverter.class) final ArrayList<String> pcb,
         @ConvertWith(PcbConverter.class) final ArrayList<String> expectedResult)
   {
      final Aoc5a aoc = new Aoc5a();
      aoc.setPcb(pcb);

      Aoc5a.printPcb("initial", pcb);
      var count = 0;

      while (!aoc.isDone())
      {
         count++;
         final var oldPcb = aoc.getPcb();

         aoc.processOnePass();
         Aoc5a.printPcb("after pass " + count, oldPcb, aoc.getPcb());
      }
      Aoc5a.printPcb("after resolve", aoc.getPcb(), expectedResult);

      assertEquals(expectedResult, aoc.getPcb());
   }
}
