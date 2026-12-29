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

import java.io.Serializable;

/**
 * CFormatException extends {@link java.io.IOException}
 * is thrown, when IO error occurred
 */
public class CFormatException extends java.io.IOException {

    private static final long serialVersionUID = -7139121221067081482L;

    /**
	 * calling ctor in super {@link java.io.IOException(String)}
	 * @param sMessage {@link String} for exception message
	 */
	public CFormatException(String sMessage) {
		super(sMessage);
	}

	/**
	 * standard ctor called before {@link #initCause(Throwable throwable)}
	 * @param message {@link String} for exception
	 * @param throwable {@link Throwable} inner exception
	 */
	public CFormatException(String message, Throwable throwable) {
		this(message);
		super.initCause(throwable);
	}
		 
}
