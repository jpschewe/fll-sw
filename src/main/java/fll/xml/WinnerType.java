/*
 * Copyright (c) 2012 INSciTE.  All rights reserved
 * INSciTE is on the web at: http://www.hightechkids.org
 * This code is released under GPL; see LICENSE.txt for details.
 */
package fll.xml;

/**
 * The criteria for determining a winner.
 * 
 * @author jpschewe
 */
public enum WinnerType {

  /**
   * High maximum score is best.
   */
  HIGH("MAX", "DESC"), //
  /**
   * Low minimum score is best.
   */
  LOW("MIN", "ASC"), //
  /**
   * High average score is best.
   */
  AVG_HIGH("AVG", "DESC"), //
  /**
   * Low average score is best.
   */
  AVG_LOW("AVG", "ASC");

  private final String mMinMaxString;

  private final String mSortString;

  WinnerType(final String minMaxString,
             final String sortString) {
    mMinMaxString = minMaxString;
    mSortString = sortString;
  }

  /**
   * @return string for the SQL function that gets the right score (MAX or MIN).
   */
  public String getMinMaxString() {
    return mMinMaxString;
  }

  /**
   * Sort string for SQL ORDER BY clause. This sorts the "best" teams to the
   * top. Null is always last.
   * 
   * @return SQL ASC or DESC
   */
  public String getSortString() {
    return mSortString
        + " NULLS LAST";
  }
}
