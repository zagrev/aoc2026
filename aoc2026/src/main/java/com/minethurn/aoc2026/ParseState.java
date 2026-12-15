/**
 *
 */
package com.minethurn.aoc2026;

/**
 *
 */
public enum ParseState
{
   /**
    * Looking for the first non-wildcard character in a sub-pattern
    */
   FIND_START,
   /**
    * Having found a character, looking for the first wildcard in case we have multiple non-wildcards
    */
   FIND_START_WILDCARD,
   /**
    * Having found the first wildcard, we are continuing to scan for the first non-wildcard to end the sub-pattern
    */
   FIND_END,
   /**
    * Found the non-wildcard, so we continue while the characters are non-wildcards
    */
   FIND_END_WILDCARD
}
