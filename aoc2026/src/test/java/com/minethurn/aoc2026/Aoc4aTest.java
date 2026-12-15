/**
 *
 */
package com.minethurn.aoc2026;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 *
 */
@SuppressWarnings("static-method")
class Aoc4aTest
{

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc4a#calcMatches(java.lang.String)}.
    *
    * @throws IOException
    */
   @ParameterizedTest
// @CsvSource(
// { """
// rgbrgbrgbr, rgb
// ?rv, v
// o??v???y, ovyvo
// ??bg?v??, bvbg
// ??b?????, b
// ???, r
// """ })
   @CsvSource(
   { """
         rgbrgbrgbr, 3
         ?rv, 2
         o??v???y, 5
         ??bg?v??, 4
         ??b?????, 1
         ???, 1
         """ })

   void testCalcMatchesString(final String pattern, final int expectedMin) throws IOException
   {
// final Aoc4a aoc = new Aoc4a();
// try (final var reader = new BufferedReader(new StringReader(pattern)))
// {
// aoc.readInput(reader);
// }
      final var actualMin = Aoc4a.calcMatches(pattern);

      assertEquals(expectedMin, actualMin);
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc4a#calcMatches(java.lang.String)}.
    *
    * @throws IOException
    */
   @ParameterizedTest
// @CsvSource(
// { """
// rgbrgbrgbr, rgb
// ?rv, v
// o??v???y, ovyvo
// ??bg?v??, bvbg
// ??b?????, b
// ???, r
// """ })
   @CsvSource(
   { """
         rgbrgbrgbr, rgb
         vrv, vr
         ovyvoovy, ovyvo
         bvbgbvb, bvbg
         bbbbbbbb, b
         abcabcd, abcabcd
         """ })

   void testFindminPattern(final String pattern, final String expectedMin) throws IOException
   {
// final Aoc4a aoc = new Aoc4a();
// try (final var reader = new BufferedReader(new StringReader(pattern)))
// {
// aoc.readInput(reader);
// }
      final var actualMin = Aoc4a.findMinPattern(pattern);

      assertEquals(expectedMin, actualMin);
   }

}
