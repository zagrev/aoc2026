/**
 *
 */
package com.minethurn.aoc2026;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 *
 */
@SuppressWarnings("static-method")
class Aoc6bTest
{

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc6b#calculateSum()}.
    */
   @ParameterizedTest
   @CsvSource("""
         55, 1 2 3 4 5 6 7 8 9 10
         2662, 12 34 56 78 90 123 234 345 456 1234
         """)
   void testCalculateSum(final long expectedSum, final String strings)
   {
      final Aoc6b aoc = new Aoc6b();
      final var tokenizer = new StringTokenizer(strings);
      while (tokenizer.hasMoreTokens())
      {
         aoc.getDisplayValues().add(tokenizer.nextToken());
      }

      final long actualSum = aoc.calculateSum();
      assertEquals(expectedSum, actualSum);
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc6b#divide(java.lang.String, java.lang.String)}.
    */
   @ParameterizedTest
   @CsvSource("""
         8,2,4
         7,2,3
         128,16,8
         1,128,0
         """)
   void testDivide(final String value, final String argument, final String expectedResult)
   {
      assertEquals(expectedResult, Aoc6b.divide(value, argument));
   }

   /**
    * @throws IOException
    */
   @Test
   public void testEverything() throws IOException
   {
      final String input = "[9] [*9] [/2] [1->9] [oct] [bksp]";
      final Aoc6b aoc = new Aoc6b();
      try (var reader = new BufferedReader(new StringReader(input)))
      {
         aoc.readInput(reader);
         aoc.permuteAvailableTokens();
         System.out.println("created " + aoc.getPermutations().size() + " permutations");

         aoc.generateNumbers();
         System.out.println("created " + aoc.getDisplayValues().size() + " displayValues");
         System.out.println("displayValues = " + aoc.getDisplayValues());

         final long sum = aoc.calculateSum();
         System.out.println("sum = " + sum);
      }
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc6b#generateNumbers()}.
    *
    * @param inputTokens
    * @param strings
    * @throws IOException
    */
   @ParameterizedTest
   @CsvSource(
   { """
         4268, [*9] [bksp] [oct] [/2] [9] [0->1] [*7] [5] [1->9]
         """ })
   void testGenerateAllNumbers(final String expectedValue, final String inputTokens) throws IOException
   {
      assertNotNull(expectedValue);
      assertNotNull(inputTokens);
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc6b#generateNumbers()}.
    *
    * @param inputTokens
    * @param strings
    * @throws IOException
    */
   @ParameterizedTest
   @CsvSource(
   { """
         0, [0]
         1, [1]
         2, [2]
         3, [3]
         4, [4]
         5, [5]
         66, [6] [6]
         123, [1] [2] [3]
         81, [9] [*9]
         1, [9] [/9]
         923, [1] [2] [3] [1->9]
         90, [9] [*9] [/2] [4->9]
         5, [9] [*9] [/2] [1->9] [oct] [bksp]
         0, [bksp] [/2]
         1, [9] [oct] [bksp]
         2, [9] [/2] [/2]
         4, [9] [/2]
         5, [9] [oct] [/2]
         8, [9] [*9] [bksp]
         9, [9]
         11, [9] [oct]
         13, [9] [oct] [oct]
         36, [9] [/2] [*9]
         40, [9] [*9] [/2]
         49, [9] [9] [/2]
         81, [9] [*9]
         89, [9] [*9] [1->9]
         99, [9] [9]
         119, [9] [oct] [9]
         121, [9] [*9] [oct]
         143, [9] [9] [oct]
         729, [9] [*9] [*9]
         819, [9] [*9] [9]
         891, [9] [9] [*9]
         999, [9] [9] [9]
         """ })
   void testGenerateNumbers(final String expectedValue, final String inputTokens) throws IOException
   {
      final Aoc6b aoc = new Aoc6b();
      try (var reader = new BufferedReader(new StringReader(inputTokens)))
      {
         aoc.readInput(reader);

         final var list = new ArrayList<List<String>>();
         list.add(aoc.getAvailableTokens());

         aoc.setPermutations(list);
         aoc.generateNumbers();

         final var displayValues = aoc.getDisplayValues();
         assertEquals(1, displayValues.size());

         final String[] actualValue = displayValues.toArray(String[]::new);
         assertEquals(expectedValue, actualValue[0]);
      }
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc6b#multiply(java.lang.String, java.lang.String)}.
    */
   @ParameterizedTest
   @CsvSource("""
         8,2,16
         7,2,14
         128,16,2048
         2048,2,4096
         4096,2,8192
         8192,2,8192
         """)
   void testMultiply(final String value, final String argument, final String expectedResult)
   {
      assertEquals(expectedResult, Aoc6b.multiply(value, argument));
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc6b#octal(java.lang.String)}.
    */
   @ParameterizedTest
   @CsvSource("""
         8,10
         1234,2322
         511,777
         128,200
         123,173
         173,255
         """)
   void testOctal(final String value, final String expectedResult)
   {
      assertEquals(expectedResult, Aoc6b.octal(value));
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc6b#permuteAvailableTokens()}.
    *
    * @throws IOException
    */
   @ParameterizedTest
   @CsvSource(
   { """
         39, [9] [*9] [/2]
         84, [9] [*9] [/2] [1->9]
         258, [9] [*9] [/2] [1->9] [oct] [bksp]
         """ })
   void testPermuteAvailableTokens(final int expectedCount, final String tokens) throws IOException
   {
      final Aoc6b aoc = new Aoc6b();
      try (var reader = new BufferedReader(new StringReader(tokens)))
      {
         aoc.readInput(reader);
         aoc.permuteAvailableTokens();
      }

      assertEquals(expectedCount, aoc.getPermutations().size());
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc6b#divide(java.lang.String, java.lang.String)}.
    *
    * @throws IOException
    */
   @ParameterizedTest
   @CsvSource("""
         1111, [1] [1] [1] [1]
         1234, [1] [2] [3] [4] [5]
         """)
   void testPush(final String expectedResult, final String tokens) throws IOException
   {
      final Aoc6b aoc = new Aoc6b();
      try (var reader = new BufferedReader(new StringReader(tokens)))
      {
         aoc.readInput(reader);

         final var list = new ArrayList<List<String>>();
         list.add(aoc.getAvailableTokens());

         aoc.setPermutations(list);
         aoc.generateNumbers();

         final var displayValues = aoc.getDisplayValues();
         assertEquals(1, displayValues.size());

         final String[] actualValue = displayValues.toArray(String[]::new);
         assertEquals(expectedResult, actualValue[0]);
      }
   }

}
