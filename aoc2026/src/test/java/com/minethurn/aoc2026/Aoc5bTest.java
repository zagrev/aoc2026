/**
 *
 */
package com.minethurn.aoc2026;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.converter.ConvertWith;
import org.junit.jupiter.params.provider.CsvSource;

import com.minethurn.aoc2026.Aoc5aTest.PcbConverter;

/**
 *
 */
@SuppressWarnings(
{ "static-method", "boxing" })
class Aoc5bTest
{

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc5b#makeCircuit()}.
    */
   @ParameterizedTest
   @CsvSource(
   { """
         'F7F-.....7
         |||F..|L..
         ..||FJL-..
         ...LJF-..J
         L..7#L..-7
         F..JF-.F7|
         |F7#L..|||
         |||F...JLJ
         ||||..---7
         LJLJL----J', \
         'F7F-7F7F-7
         |||FJ||L7|
         ||||FJL-J|
         |LJLJF---J
         L--7#L---7
         F--JF-7F7|
         |F7#L7||||
         |||F7|LJLJ
         |||||L---7
         LJLJL----J'
         """ })
   void testAddTraces(@ConvertWith(PcbConverter.class) final ArrayList<String> pcb,
         @ConvertWith(PcbConverter.class) final ArrayList<String> expectedPcb)
   {
      final Aoc5b aoc = new Aoc5b();
      aoc.setPcb(pcb);
      Aoc5b.printPcb("before", pcb);
      aoc.addTraces();

      Aoc5b.printPcb("addTraces", pcb, expectedPcb);
      assertEquals(expectedPcb, aoc.getPcb());
   }

   /**
    * Test method for {@link com.minethurn.aoc2026.Aoc5b#isSingleCircuit()}.
    */
   @ParameterizedTest
   @CsvSource(
   { """
         'F7
         LJ', true
         'F-7
         |#|
         L-J', true
         'F-7
         |#|
         L-J', true
         'F7#F7
         |L-J|
         L---J',true
         'F-7#F7
         L7|FJ|
         FJLJFJ
         L7F7L7
         FJ|L7|
         L-J#LJ',true
         'F7F-7F7F-7
         |||FJ||L7|
         ||||FJL-J|
         |LJLJF---J
         L--7#L---7
         F--JF-7F7|
         |F7#L7||||
         |||F7|LJLJ
         |||||L---7
         LJLJL----J',true
         'F7#F7
         ||-||
         LJ-LJ',false
         """ })
   void testIsSingleCircuit(@ConvertWith(PcbConverter.class) final ArrayList<String> pcb, final boolean expectedResult)
   {
      final Aoc5b aoc = new Aoc5b();
      aoc.setPcb(pcb);

      assertEquals(expectedResult, aoc.isSingleCircuit());
   }

}
