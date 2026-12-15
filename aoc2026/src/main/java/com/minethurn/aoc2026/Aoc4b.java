/**
 *
 */
package com.minethurn.aoc2026;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

import org.eclipse.jdt.annotation.NonNull;

import lombok.Data;

/**
 *
 */
@Data
public class Aoc4b
{
   /**
    * @param pattern
    * @return the minimum number of characters required to
    */
   public static int calcMatches(final String pattern)
   {
      if (pattern.isBlank())
      {
         throw new IllegalArgumentException("Empty pattern");
      }

      int segmentLength = 0;
      boolean valid = false;

      // starting with a length of 1, check if this segment successfully repeats for the whole string
      for (segmentLength = 1; !valid && segmentLength <= pattern.length(); segmentLength++)
      {
         valid = true;

         // scan across the segment
         for (int offset = 0; valid && offset < segmentLength; offset++)
         {
            var c = '?';
            // check that each character in the segment matches every character in the pattern at the same segment
            // offset
            for (int i = offset; valid && i < pattern.length(); i += segmentLength)
            {
               final var p = pattern.charAt(i);
               if (p != '?')
               {
                  if (c == '?')
                  {
                     c = p;
                  }
                  else if (p != c)
                  {
                     valid = false;
                  }
               }
            }
         }
      }
      return segmentLength - 1;
   }

   /**
    * @param pattern
    * @return the min-length pattern
    */
   public static String findMinPattern(final String pattern)
   {
      int i = 0;
      boolean found = false;
      String minPattern = "";

      for (i = 1; i < pattern.length() + 1 && !found; i++)
      {
         minPattern = pattern.substring(0, i);
         boolean segmentMatch = true;

         int j = i;
         while (j < pattern.length() && segmentMatch == true)
         {
            if (j + minPattern.length() + 1 < pattern.length())
            {
               final String patternSegment = pattern.substring(j, j + minPattern.length());
               segmentMatch = patternSegment.equals(minPattern);
            }
            else
            {
               final int compareLength = Math.min(minPattern.length(), pattern.length() - j);
               final String patternSegment = pattern.substring(j, j + compareLength);
               segmentMatch = patternSegment.equals(minPattern.substring(0, compareLength));
            }

            j += minPattern.length();
         }
         found = segmentMatch;
      }
      return minPattern;
   }

   /**
    * @param string
    * @return the minimum string matching the pattern
    */
   public static String findStringMatchingPattern(final String string)
   {
      // TODO Auto-generated method stub
      return "";
   }

   /**
    * @param args
    * @throws IOException
    * @throws FileNotFoundException
    */
   public static void main(final String[] args) throws FileNotFoundException, IOException
   {
      final Aoc4b aoc = new Aoc4b();

      aoc.readInput("src/main/resources/input4.txt");
      aoc.calcMatches();
      final int count = aoc.getTotal().get();
      System.out.println("Total required = " + count);

   }

   private ArrayList<String> data = new ArrayList<>();

   private AtomicInteger total = new AtomicInteger();

   /**
    */
   public void calcMatches()
   {
      for (final String pattern : data)
      {
         final int count = calcMatches(pattern);
         System.out.println("pattern:" + pattern + " = " + count);
         total.addAndGet(count);
      }
   }

   /**
    * @param reader
    * @throws IOException
    */
   public void readInput(@NonNull final BufferedReader reader) throws IOException
   {
      String line;
      final StringBuilder builder = new StringBuilder();
      while ((line = reader.readLine()) != null)
      {
         builder.append(line);
      }

      data.add(builder.toString());
   }

   /**
    * @param filename
    * @throws IOException
    * @throws FileNotFoundException
    */
   public void readInput(final String filename) throws FileNotFoundException, IOException
   {
      try (var reader = new BufferedReader(new FileReader(filename)))
      {
         readInput(reader);
      }
   }

}
