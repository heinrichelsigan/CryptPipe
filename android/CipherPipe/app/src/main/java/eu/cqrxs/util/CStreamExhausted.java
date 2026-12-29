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
// package jdk.unsupported;
// package sun.misc;

/**
 * CStreamExhausted extends {@link java.io.IOException}
 * This exception is thrown when EOF is reached
 */
public class CStreamExhausted extends java.io.IOException {

    private static final long serialVersionUID = -5889118049525891904L;

    /*
     * StreamExhausted is thrown when EOF is reached"
     */
    public CStreamExhausted()  {
        this("CStreamExhausted is thrown when EOF is reached.");
    }

    /**
	 * calling ctor in super {@link java.io.IOException(String)}
	 * @param sMessage {@link String} for exception message
	 */
	public CStreamExhausted(String sMessage) {
        super(sMessage);
    }

	/**
	 * standard ctor called before {@link #initCause(Throwable throwable)}
	 * @param message {@link String} for exception
	 * @param throwable {@link Throwable} inner exception
	 */
	public CStreamExhausted(String message, Throwable throwable) {
		this(message);
		super.initCause(throwable);
	}
		 
}
