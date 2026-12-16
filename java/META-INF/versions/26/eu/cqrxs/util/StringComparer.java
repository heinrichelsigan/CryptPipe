/**
 * @author           <a href="mailto:heinrich.elsigan@cqrxs.eu">Heinrich Elsigan</a>
 * @version          V 2.26.428
 * @since            API 27 Oreo 8.1
 *
 * eu.cqrxs.util.CException
 * Coded 2021-2033 by <a href="mailto:he@area23.at">Heinrich Elsigan</a>
 * <a href="https://heinrichelsigan.area23.at">heinrichelsigan.area23.at</a>
 */

package eu.cqrxs.util;

import java.util.Comparator;

/**
 * StringComparer implements {@link java.util.Comparator}
 * compares 2 strings
 */
public class StringComparer implements Comparator<String> {

	@Override
	public int compare(String s, String t1) {
		return s.compareToIgnoreCase(t1);
	}

	@Override
	public Comparator<String> reversed() {
		return Comparator.super.reversed();
	}

}
