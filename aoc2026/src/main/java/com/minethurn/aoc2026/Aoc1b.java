/**
 *
 */
package com.minethurn.aoc2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.StringTokenizer;
import java.util.concurrent.atomic.AtomicInteger;

import lombok.Data;

/**
 * Advent of Code day 1 solution
 */
@Data
public class Aoc1b
{
   /**
    * The string value and count of the times it was read
    */
   @Data
   public class StringCount
   {
      /** the value read in */
      private String value;
      /** the number of times the value was encountered in the input */
      private AtomicInteger count;

      /**
       * create a new {@link StringCount} instance with the given value
       *
       * @param value
       */
      public StringCount(final String value)
      {
         this.value = value;
         this.count = new AtomicInteger();
      }

      /**
       * increment the count for this token
       *
       * @return the new value
       */
      public int increment()
      {
         return count.incrementAndGet();
      }
   }

   /**
    * @param args
    * @throws IOException
    */
   public static void main(final String[] args) throws IOException
   {
      final Aoc1b aoc = new Aoc1b();
      aoc.readInput("src/main/resources/input1.txt");
      final var list = aoc.getBottom(3);
      System.out.println(String.format("Bottom 3 = %s", list));

      final var total = list.stream() //
            .map((a) -> Integer.valueOf(a.getValue())) //
            .reduce(Integer.valueOf(1), (b, c) -> Integer.valueOf(c.intValue() * b.intValue()));
      System.out.println(String.format("top 3 items (%s, %s, %s) multiply to %d", //
            list.get(0).getValue(), //
            list.get(1).getValue(), //
            list.get(2).getValue(), //
            total));
   }

   /** all the values and the counts for each */
   private HashMap<String, StringCount> allCounts = new HashMap<>();

   /**
    * get the most frequently encountered <n> values
    *
    * @param n
    * @return a list of the N values with the highest count
    */
   public List<StringCount> getBottom(final int n)
   {
      return allCounts.values().stream().sorted((a, b) -> a.count.get() - b.count.get()).limit(n).toList();
   }

   /**
    * get the {@link StringCount} for the given token. This creates the token if the token has not been seen before.
    *
    * @param token
    * @return The {@link StringCount} for the given token
    */
   public StringCount getToken(final String token)
   {
      var sc = allCounts.get(token);
      if (sc == null)
      {
         sc = new StringCount(token);
         allCounts.put(token, sc);
      }
      return sc;
   }

   /**
    * get the most frequently encountered <n> values
    *
    * @param n
    * @return a list of the N values with the highest count
    */
   public List<StringCount> getTop(final int n)
   {
      return allCounts.values().stream().sorted((a, b) -> b.count.get() - a.count.get()).limit(n).toList();
   }

   /**
    * @param filename
    *           the name of the input file
    * @throws IOException
    */
   public void readInput(final String filename) throws IOException
   {
      try
      {
         final var inputString = Files.readString(Path.of(filename));
         final StringTokenizer tokenizer = new StringTokenizer(inputString);

         String token = null;
         while ((token = tokenizer.nextToken()) != null)
         {
            if (!token.isBlank())
            {
               final StringCount sc = getToken(token);
               sc.increment();
            }
         }

      }
      catch (final NoSuchElementException _)
      {
         // ignore, just EOF
      }
   }
}
