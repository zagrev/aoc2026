/**
 *
 */
package com.minethurn.aoc2026;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.StringTokenizer;

import org.eclipse.jdt.annotation.NonNull;

import lombok.Data;

/**
 *
 */
@Data
public class Aoc6b
{

   /**
    * @param <T>
    * @param items
    * @param targetLength
    * @param current
    * @param result
    */
   public static <T> void backtrack(final List<T> items, final int targetLength, final List<T> current,
         final List<List<T>> result)
   {

      if (current.size() == targetLength)
      {
         result.add(new ArrayList<>(current));
         return;
      }

      for (int i = 0; i < items.size(); i++)
      {
         current.add(items.get(i));

         backtrack(items, targetLength, current, result);

         // Backtrack
         current.remove(current.size() - 1);
      }
   }

   /**
    * @param sequence
    * @return the new displayValue
    */
   public static String calculateDisplayValue(final List<String> sequence)
   {
      System.out.println(sequence);
      String displayValue = "0";

      for (final var op : sequence)
      {
         final String c = op.substring(1, 2);
         // handle "->" specially
         if (op.length() == 6 && "->".equals(op.substring(2, 4)))
         {
            displayValue = displayValue.replace(c, op.substring(4, 5));
         }
         else
         {
            displayValue = switch (c)
            {
            case "0" -> push(displayValue, "0");
            case "1" -> push(displayValue, "1");
            case "2" -> push(displayValue, "2");
            case "3" -> push(displayValue, "3");
            case "4" -> push(displayValue, "4");
            case "5" -> push(displayValue, "5");
            case "6" -> push(displayValue, "6");
            case "7" -> push(displayValue, "7");
            case "8" -> push(displayValue, "8");
            case "9" -> push(displayValue, "9");
            case "*" -> multiply(displayValue, op.substring(2, 3));
            case "/" -> divide(displayValue, op.substring(2, 3));
            case "o" -> octal(displayValue);
            case "b" -> displayValue.length() == 1 ? "0" : displayValue.substring(0, displayValue.length() - 1);
            default -> throw new IllegalArgumentException("Invalid operation: " + op);
            };
         }
      }
      return displayValue;
   }

   /**
    * @param value
    * @param argument
    * @return the new display value
    */
   public static String divide(final String value, final String argument)
   {
      final long result = Long.parseLong(value);
      final long arg = Long.parseLong(argument);
      return "" + result / arg;
   }

   /**
    * @param args
    * @throws IOException
    * @throws FileNotFoundException
    */
   public static void main(final String[] args) throws FileNotFoundException, IOException
   {
      final Aoc6b aoc = new Aoc6b();
      aoc.readInput("src/main/resources/input6.txt");
      System.out.println("Tokens = " + aoc.getAvailableTokens());

      aoc.permuteAvailableTokens();
      System.out.println("created " + aoc.getPermutations().size() + " permutations");

      aoc.generateNumbers();
      System.out.println("created " + aoc.getDisplayValues().size() + " displayValues");

      final long sum = aoc.calculateSum();
      System.out.println("sum = " + sum);
   }

   /**
    * @param value
    * @param argument
    * @return the new display value
    */
   public static String multiply(final String value, final String argument)
   {
      final long init = Long.parseLong(value);
      final long arg = Long.parseLong(argument);
      final var result = "" + init * arg;

      if (result.length() > 4)
      {
         return value;
      }
      return result;
   }

   /**
    * @param value
    * @return the octal display value
    */
   public static String octal(final String value)
   {
      final long result = Long.parseLong(value);
      var octal = Long.toOctalString(result);
      if (octal.length() > 4)
      {
         octal = octal.substring(0, 4);
      }
      return octal;
   }

   /**
    * @param displayValue
    * @param string
    * @return the updated display value
    */
   public static String push(final String displayValue, final String string)
   {
      if (displayValue.equals("0"))
      {
         return string;
      }
      if (displayValue.length() == 4)
      {
         return displayValue;
      }
      return displayValue + string;
   }

   private ArrayList<String> availableTokens = new ArrayList<>();

   private List<List<String>> permutations = new ArrayList<>();

   private HashSet<String> displayValues = new HashSet<>();

   private int maxTokenLength = 3;

   /**
    * @return the sum of all the generated values
    */
   public long calculateSum()
   {
      return displayValues.stream().mapToLong(Long::valueOf).sum();
   }

   /**
    *
    */
   public void generateNumbers()
   {
      String displayValue = "0";

      for (final var sequence : getPermutations())
      {
         displayValue = calculateDisplayValue(sequence);
         getDisplayValues().add(displayValue);
         displayValue = "0";
      }
   }

   /**
    */
   public void permuteAvailableTokens()
   {
      permutations.clear();

      final int limit = Math.min(maxTokenLength, availableTokens.size());

      for (int targetLength = 1; targetLength <= limit; targetLength++)
      {
         backtrack(availableTokens, targetLength, new ArrayList<>(), permutations);
      }
   }

   /**
    * @param reader
    * @throws IOException
    */
   public void readInput(@NonNull final BufferedReader reader) throws IOException
   {
      availableTokens.clear();

      final String input = reader.readAllAsString();
      final StringTokenizer tokenizer = new StringTokenizer(input);
      while (tokenizer.hasMoreTokens())
      {
         availableTokens.add(tokenizer.nextToken());
      }
   }

   /**
    * @param string
    * @throws IOException
    * @throws FileNotFoundException
    */
   public void readInput(final String string) throws FileNotFoundException, IOException
   {
      try (var reader = new BufferedReader(new FileReader(string)))
      {
         readInput(reader);
      }
   }

}
