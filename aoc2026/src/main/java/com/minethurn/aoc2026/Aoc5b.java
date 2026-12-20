/**
 *
 */
package com.minethurn.aoc2026;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.IntStream;

import org.eclipse.jdt.annotation.NonNull;

import lombok.Data;

/**
 *
 */
@Data
public class Aoc5b
{
   /**
    * A connection to a side
    */
   public enum Side
   {
      /** left */
      Left,
      /** Top */
      Top,
      /** right */
      Right,
      /** bottom */
      Bottom
   }

   /**
    * a tile on the PCB
    */
   @Data
   public class Tile
   {
      private char token;
      private Side side1;
      private Side side2;
      private int cost;
   }

   /**
    * @param c
    * @return the time it takes to print the character
    */
   public static int getBasePrintTime(final char c)
   {
      return switch (c)
      {
      case '|' -> 2;
      case '-' -> 3;
      case 'F' -> 5;
      case '7' -> 7;
      case 'L' -> 11;
      case 'J' -> 13;
      default -> 0;
      };
   }

   /**
    * @param args
    * @throws IOException
    * @throws FileNotFoundException
    */
   public static void main(final String[] args) throws FileNotFoundException, IOException
   {
      final Aoc5b aoc = new Aoc5b();

      aoc.readInput("src/main/resources/input5.txt");
      aoc.resolveBrokenTraces();
      aoc.makeCircuit();
      final long printCost = aoc.determinePrintCost();
      System.out.println("print cost = " + printCost);
   }

   /**
    * @param msg
    * @param pcb
    */
   public static void printPcb(final String msg, final ArrayList<String> pcb)
   {
      System.out.println(msg);
      for (final String line : pcb)
      {
         System.out.println(line);
      }
   }

   /**
    * @param msg
    * @param oldPcb
    * @param newPcb
    */
   public static void printPcb(final String msg, final ArrayList<String> oldPcb, final ArrayList<String> newPcb)
   {
      final var changedColor = "\u001b[31m";
      final var normalColor = "\u001b[0m";

      System.out.println(msg);
      for (int row = 0; row < oldPcb.size(); row++)
      {
         final String oldLine = oldPcb.get(row);
         final String newLine = newPcb.get(row);

         for (int col = 0; col < oldLine.length(); col++)
         {
            final char oldChar = oldLine.charAt(col);
            final char newChar = newLine.charAt(col);

            if (oldChar == newChar)
            {
               System.out.print(oldChar);
            }
            else
            {
               System.out.print(changedColor + newChar + normalColor);
            }
         }
         System.out.println();
      }
   }

   /**
    * @param rowAbove
    * @param curRow
    * @param rowBelow
    * @return the modified row
    */
   public static String processCorners(final String rowAbove, final String curRow, final String rowBelow)
   {
      if (rowAbove == null && rowBelow == null)
      {
         throw new IllegalArgumentException("Missing rows above and below");
      }
      if (curRow == null || curRow.isBlank())
      {
         throw new IllegalArgumentException("Invalid row");
      }

      final StringBuilder builder = new StringBuilder(curRow);
      for (int col = 0; col < curRow.length(); col++)
      {
         // if this character has not been set
         if (curRow.charAt(col) == '.')
         {
            // check for tiles that connect from above
            if (rowAbove != null)
            {
               final char charAbove = rowAbove.charAt(col);

               // check for normal left turn
               if (col > 0)
               {
                  final char charLeft = curRow.charAt(col - 1);
                  if ((charAbove == '|' || charAbove == 'F' || charAbove == '7') //
                        && (charLeft == '-' || charLeft == 'F' || charLeft == 'L'))
                  {
                     builder.setCharAt(col, 'J');
                  }
               }

               // check for normal right turn
               if (col < curRow.length() - 1)
               {
                  final char charRight = curRow.charAt(col + 1);
                  if ((charAbove == '|' || charAbove == 'F' || charAbove == '7') //
                        && (charRight == '-' || charRight == 'J' || charRight == '7'))
                  {
                     builder.setCharAt(col, 'L');
                  }
               }
//
// // if there is a blockage below, we have to turn right
// if (col == 0 && rowBelow != null)
// {
// final char charBelow = rowBelow.charAt(col);
// if ((charAbove == '|' || charAbove == 'F' || charAbove == '7') //
// && (charBelow == '-' || charBelow == 'F' || charBelow == '7' || charBelow == '#'))
// {
// builder.setCharAt(0, 'L');
// }
// }
//
// // if the last column, blockages force the lead to go left
// if (col == curRow.length() - 1 && rowBelow != null)
// {
// final char charBelow = rowBelow.charAt(col);
// if ((charAbove == '|' || charAbove == 'F' || charAbove == '7') //
// && (charBelow == '-' || charBelow == 'F' || charBelow == 'L' || charBelow == '#'))
// {
// builder.setCharAt(0, 'J');
// }
// }
            }

            // check for tiles that want to connect from below
            if (rowBelow != null)
            {
               final char charBelow = rowBelow.charAt(col);

               // check for normal left turn
               if (col > 0)
               {
                  final char charLeft = curRow.charAt(col - 1);

                  if ((charLeft == 'F' || charLeft == '-' || charLeft == 'L') //
                        && (charBelow == 'J' || charBelow == 'L' || charBelow == '|'))
                  {
                     builder.setCharAt(col, '7');
                  }
               }

               // check for normal right turn
               if (col < curRow.length() - 1)
               {
                  final char charRight = curRow.charAt(col + 1);

                  if ((charRight == '-' || charRight == 'J' || charRight == '7') //
                        && (charBelow == '|' || charBelow == 'J' || charBelow == 'L'))
                  {
                     builder.setCharAt(col, 'F');
                  }
               }

// // check for blockage left turn
// if (col == curRow.length() - 1 && rowAbove != null)
// {
// final char charAbove = rowAbove.charAt(col);
// if ((charBelow == '|' || charBelow == 'L' || charBelow == 'J') //
// && (charAbove == 'L' || charAbove == '-' || charAbove == 'J' || charAbove == '#'))
// {
// builder.setCharAt(col, '7');
// }
// }
//
// // check for blockage right turn
// if (col == 0 && rowAbove != null)
// {
// final char charAbove = rowAbove.charAt(col);
// if ((charBelow == '|' || charBelow == 'L' || charBelow == 'J') //
// && (charAbove == 'L' || charAbove == '-' || charAbove == 'J' || charAbove == '#'))
// {
// builder.setCharAt(col, 'F');
// }
// }
            }
         }
      }
      return builder.toString();
   }

   /**
    * @param string
    * @return the modified string
    */
   public static String processHorizontal(final String string)
   {
      final StringBuilder builder = new StringBuilder(string);
      for (int i = 1; i < string.length() - 1; i++)
      {
         if (string.charAt(i) == '.')
         {
            final char leftChar = string.charAt(i - 1);
            final char rightChar = string.charAt(i + 1);
            if ((leftChar == 'F' || leftChar == 'L' || leftChar == '-')
                  && (rightChar == 'J' || rightChar == '7' || rightChar == '-'))
            {
               builder.setCharAt(i, '-');
            }
         }
      }
      return builder.toString();
   }

   /**
    * @param top
    * @param middle
    * @param bottom
    * @return the modified string
    */
   public static String processVertical(final String top, final String middle, final String bottom)
   {
      final StringBuilder builder = new StringBuilder(middle);

      for (int col = 0; col < middle.length(); col++)
      {
         final char topChar = top.charAt(col);
         final char middleChar = middle.charAt(col);
         final char bottomChar = bottom.charAt(col);

         if (middleChar == '.')
         {
            if (true && (topChar == '|' || topChar == 'F' || topChar == '7') //
                  && (bottomChar == '|' || bottomChar == 'L' || bottomChar == 'J'))
            {
               builder.setCharAt(col, '|');
            }
         }

      }
      return builder.toString();
   }

   private long lastCount = 0;

   /** the pcb to resolve */
   ArrayList<String> pcb = new ArrayList<>();

   /**
    *
    */
   public void addTraces()
   {
      // TODO Auto-generated method stub

   }

   /**
    * @return the cost to print the current pcb
    */
   public long determinePrintCost()
   {
      long time = 0;
      String line;
      char c;
      long lTime = 0;

      for (int row = 0; row < pcb.size(); row++)
      {
         line = pcb.get(row);
         lTime = 0;
         for (int col = 0; col < line.length(); col++)
         {
            c = line.charAt(col);
            lTime += (1 + row + col * 1000) * getBasePrintTime(c);
         }
         time += lTime;
      }
      return time;
   }

   /**
    * @return {@code true} if all the damaged tiles have be fixed, {@code false} otherwise
    */
   public boolean isDone()
   {
      @SuppressWarnings("null")
      final long countOfDamaged = pcb.stream().flatMapToInt(String::chars).filter(c -> c == '.').count();
      if (countOfDamaged == 0 || lastCount == countOfDamaged)
      {
         return true;
      }

      lastCount = countOfDamaged;
      return false;
   }

   /**
    * @return whether the pcb is a single circuit
    */
   public boolean isSingleCircuit()
   {
      if (!isDone())
      {
         return false;
      }

      final int height = pcb.size();
      final int width = pcb.get(0).length();
      final boolean[][] touched = new boolean[height][width];

      int row = 0;
      int col = 0;

      int startRow = -1;
      int startCol = 0;

      // mark all obstructions and success
      for (row = 0; row < height; row++)
      {
         for (col = 0; col < height; col++)
         {
            if (pcb.get(row).charAt(col) == '#')
            {
               touched[row][col] = true;
            }
            else if (startRow == -1)
            {
               startCol = row;
               startRow = col;
            }
         }
      }
      // reset before next step
      row = startRow;
      col = startCol;

      // TODO if the whole first row is obstruction, we will need to
      char start = pcb.get(row).charAt(col);
      while (start == '#')
      {
         col += 1;
         start = pcb.get(row).charAt(col);
      }
      boolean done = false;

      // walk the circuit. Assume the first character to check will be an 'F' (upper left corner)
      Side lastMove = Side.Top;
      while (!done)
      {
         final char current = pcb.get(row).charAt(col);
         touched[row][col] = true;

         switch (current)
         {
         // we must reach here from top or bottom and we continue in the same direction
         case '|':
            switch (lastMove)
            {
            case Top:
               row -= 1;
               break;

            case Bottom:
               row += 1;
               break;

            default:
               throw new IllegalArgumentException(
                     "Invalid cell found: cell " + row + ", " + col + ", " + current + ", from " + lastMove);
            }
            break;

         // we must reach here from left or right so continue in the same direction
         case '-':
            switch (lastMove)
            {
            case Left:
               col -= 1;
               break;

            case Right:
               col += 1;
               break;

            default:
               throw new IllegalArgumentException(
                     "Invalid cell found: cell " + row + ", " + col + ", " + current + ", from " + lastMove);
            }
            break;

         // we must reach here from a top or left move. update the location and direction
         case 'F':
            switch (lastMove)
            {
            case Top:
               col += 1;
               lastMove = Side.Right;
               break;

            case Left:
               row += 1;
               lastMove = Side.Bottom;
               break;

            default:
               throw new IllegalArgumentException(
                     "Invalid cell found: cell " + row + ", " + col + ", " + current + ", from " + lastMove);
            }
            break;

         // we reach here by moving right or up. Change location in new direction
         case '7':
            switch (lastMove)
            {
            case Right:
               lastMove = Side.Bottom;
               row += 1;
               break;

            case Top:
               lastMove = Side.Left;
               col -= 1;
               break;

            default:
               throw new IllegalArgumentException(
                     "Invalid cell found: cell " + row + ", " + col + ", " + current + ", from " + lastMove);
            }
            break;

         // we reach here from a bottom or left. update location and direction
         case 'L':
            switch (lastMove)
            {
            case Bottom:
               col += 1;
               lastMove = Side.Right;
               break;

            case Left:
               row -= 1;
               lastMove = Side.Top;
               break;

            default:
               throw new IllegalArgumentException(
                     "Invalid cell found: cell " + row + ", " + col + ", " + current + ", from " + lastMove);
            }
            break;

         // we reach this from a right or bottom move. update direction and location
         case 'J':
            switch (lastMove)
            {
            case Bottom:
               col -= 1;
               lastMove = Side.Left;
               break;

            case Right:
               lastMove = Side.Top;
               row -= 1;
               break;

            default:
               throw new IllegalArgumentException(
                     "Invalid cell found: cell " + row + ", " + col + ", " + current + ", from " + lastMove);
            }
            break;

         // something went wrong
         default:
            throw new IllegalArgumentException(
                  "Invalid cell found: cell " + row + ", " + col + ", " + current + ", from " + lastMove);
         }

         // if we have reached the starting location, we have completed a circuit
         if (row == startRow && col == startCol || touched[row][col] == true)
         {
            done = true;
         }
      }

      // stream inception here
      final var result = Arrays.stream(touched).allMatch(x -> IntStream.range(0, x.length).allMatch(i -> x[i]));
      return result;
   }

   /**
    *
    */
   public void makeCircuit()
   {
      while (!isSingleCircuit())
      {
         addTraces();
      }
   }

   /**
    * Look for all locations where two sides are blocked
    */
   public void processBlocked()
   {
      for (int row = 0; row < pcb.size(); row++)
      {
         final String curRow = pcb.get(row);
         final StringBuilder builder = new StringBuilder(curRow);

         for (int col = 0; col < curRow.length(); col++)
         {
            // first, do we need to look at this character?
            if (curRow.charAt(col) == '.')
            {
               boolean blockedLeft = false;
               boolean blockedRight = false;
               boolean blockedAbove = false;
               boolean blockedBelow = false;
               char charAbove = ' ';
               char charLeft = ' ';
               char charBelow = ' ';
               char charRight = ' ';

               if (row == 0)
               {
                  blockedAbove = true;
               }
               else
               {
                  charAbove = pcb.get(row - 1).charAt(col);
                  blockedAbove = charAbove == '#' || charAbove == '-' || charAbove == 'L' || charAbove == 'J';
               }

               if (col == 0)
               {
                  blockedLeft = true;
               }
               else
               {
                  charLeft = curRow.charAt(col - 1);
                  blockedLeft = charLeft == '#' || charLeft == '|' || charLeft == '7' || charLeft == 'J';
               }

               if (row == pcb.size() - 1)
               {
                  blockedBelow = true;
               }
               else
               {
                  charBelow = pcb.get(row + 1).charAt(col);
                  blockedBelow = charBelow == '#' || charBelow == '-' || charBelow == 'F' || charBelow == '7';
               }

               if (col == curRow.length() - 1)
               {
                  blockedRight = true;
               }
               else
               {
                  charRight = curRow.charAt(col + 1);
                  blockedRight = charRight == '#' || charRight == '|' || charRight == 'F' || charRight == 'L';
               }

               if (blockedLeft && blockedAbove)
               {
                  builder.setCharAt(col, 'F');
               }
               else if (blockedLeft && blockedBelow)
               {
                  builder.setCharAt(col, 'L');
               }
               else if (blockedRight && blockedAbove)
               {
                  builder.setCharAt(col, '7');
               }
               else if (blockedRight && blockedBelow)
               {
                  builder.setCharAt(col, 'J');
               }
               else if (blockedAbove && blockedBelow)
               {
                  builder.setCharAt(col, '-');
               }
               else if (blockedLeft && blockedRight)
               {
                  builder.setCharAt(col, '|');
               }
            }
         }

         // add the updated row to the pcb
         pcb.set(row, builder.toString());
      }
   }

   /**
    *
    */
   public void processOnePass()
   {
      ArrayList<String> newPcb = new ArrayList<>();
      for (final String element : pcb)
      {
         newPcb.add(processHorizontal(element));
      }
      setPcb(newPcb);

      newPcb = new ArrayList<>();
      newPcb.add(pcb.get(0));

      for (int row = 1; row < pcb.size() - 1; row++)
      {
         newPcb.add(processVertical(pcb.get(row - 1), pcb.get(row), pcb.get(row + 1)));
      }
      if (pcb.size() > 1)
      {
         newPcb.add(pcb.get(pcb.size() - 1));
      }
      setPcb(newPcb);

      newPcb = new ArrayList<>();
      newPcb.add(processCorners(null, pcb.get(0), pcb.size() > 1 ? pcb.get(1) : null));
      for (int row = 1; row < pcb.size() - 1; row++)
      {
         newPcb.add(processCorners(pcb.get(row - 1), pcb.get(row), pcb.get(row + 1)));
      }
      if (pcb.size() > 1)
      {
         newPcb.add(processCorners(pcb.get(pcb.size() - 2), pcb.get(pcb.size() - 1), null));
      }
      setPcb(newPcb);

      processBlocked();
   }

   /**
    * @param reader
    * @throws IOException
    */
   public void readInput(@NonNull final BufferedReader reader) throws IOException
   {
      String line;
      while ((line = reader.readLine()) != null)
      {
         pcb.add(line);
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

   /**
    * work the PCB until all the broken traces have been fixed
    */
   public void resolveBrokenTraces()
   {
      while (!isDone())
      {
         processOnePass();
      }
   }
}
