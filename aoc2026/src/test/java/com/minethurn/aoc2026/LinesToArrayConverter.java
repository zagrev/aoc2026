/**
 *
 */
package com.minethurn.aoc2026;

import org.junit.jupiter.params.converter.ArgumentConversionException;
import org.junit.jupiter.params.converter.SimpleArgumentConverter;

/**
 *
 */
public class LinesToArrayConverter extends SimpleArgumentConverter
{

   @Override
   protected Object convert(final Object source, final Class<?> targetType) throws ArgumentConversionException
   {
      if (source == null)
      {
         return new String[0];
      }
      if (source instanceof final String str && targetType == String[].class)
      {
         // Splits on \n or \r\n
         return str.split("\\R");
      }
      throw new ArgumentConversionException("Cannot convert " + source + " to " + targetType);
   }
}
