/**
 * @author           <a href="mailto:heinrich.elsigan@cqrxs.eu">Heinrich Elsigan</a>
 * @version          V 2.26.428
 * @since            API 27 Oreo 8.1
 *
 * eu.cqrxs.util.Fortune
 * Coded 2021-2033 by <a href="mailto:he@area23.at">Heinrich Elsigan</a>
 * <a href="https://heinrichelsigan.area23.at">heinrichelsigan.area23.at</a>
 */

package eu.cqrxs.util;

import java.io.*;
import java.lang.String;
import java.util.ArrayList;
import java.util.List;

/**
 * Fortune - an always unfinished static fortunes shuffle
 */
public class Fortune {

	public final static java.lang.String[] fortunesJar = getFortunesFromJJar();

	/**
	 * getFortunesFromJJar() read all fortunes from jar included fortunes.u8
	 * @return {@link String[]} all fortunes from fortunes.u8 included in jar
	 */
	public static String[] getFortunesFromJJar() {

		String encoding = "UTF-8", inputFileName = "fortunes.u8", jarPath = "eu/cqrxs/util/fortunes.u8";
		InputStream inputStream;
		InputStreamReader streamReader;

		try {
			inputStream = ClassLoader.getSystemClassLoader().getSystemResourceAsStream(jarPath);
		} catch (Exception exJarInStream) {
			DbgWriter.msgInfoEx("getFortunesFromJar()", exJarInStream, false);
			inputStream = null;
		}
		if (inputStream == null) {
			File file = new File(inputFileName);
			try {
				inputStream = new FileInputStream(file);
			} catch (Exception exFileStream) {
				DbgWriter.msgInfoEx("getFortunesFromJar()", exFileStream, false);
			}
		}
		if (inputStream == null)
			return fortunes;

		try {
			streamReader = new InputStreamReader(inputStream, encoding);
		} catch (Exception inStreamReadEx) {
			DbgWriter.msgInfoEx("getFortunesFromJar() InputStreamReader", inStreamReadEx, false);
			return fortunes;
		}

		BufferedReader in = new BufferedReader(streamReader);
		List<String> fortuneList = new ArrayList<>();
		String fortune = "";
		try {
			for (String line; (line = in.readLine()) != null; ) {
				// do something with the line
				if (line.startsWith("%") && fortune != null && !fortune.isEmpty()) {
					fortuneList.add(fortune);
					fortune = "";
				} else {
					fortune = (line.contains("\n")) ? fortune.concat(line) : fortune.concat(line + "\n");
				}
			}
			if (fortune != null && !fortune.isEmpty()) {
				fortuneList.add(fortune);
			}
		} catch (Exception inReadEx) {
			DbgWriter.msgInfoEx("getFortunesFromJar() readLine()", inReadEx, false);
		}

		try {
			in.close();
			streamReader.close();
			inputStream.close();
		} catch (Exception exClose) {
			DbgWriter.msgInfoEx("getFortunesFromJar() closing", exClose, false);
		}

		if (fortuneList.isEmpty())
			return fortunes;

		int cnt = fortuneList.size();
		return fortuneList.toArray(new String[cnt]);
	}

	/**
	 * getFortune
	 * @return ra single fortune
	 */
	public static java.lang.String getFortune() {
		java.util.Random rand = new java.util.Random();
		int r = rand.nextInt();

		// try to get fortune from fortunes.u8 included in jar file
		if (fortunesJar != null && fortunesJar.length > 1) {
			r = (r < 0) ? ((0 - r) % fortunesJar.length) : (r % fortunesJar.length);
			return fortunesJar[r];
		}
		// get fortune from final static String[] fortunes in java
		r = (r < 0) ? ((0 - r) % fortunes.length) : (r % fortunes.length);
		return fortunes[r];
	}

	/**
	 * getFortunes
	 * @return  all fortunes from jar included fortunes.u8 or final static linked in fortunes
	 */
	public static java.lang.String[] getFortunes() {
		return (fortunesJar != null && fortunesJar.length > 1) ? fortunesJar : fortunes;
	}


	/**
	 * final static java.lang.String[] fortunes
	 */
	public final static java.lang.String[] fortunes = {
		"You have not to bear an ounce of guilt.\n\n\t-- Major Tom (came from acorn, passed dos / windows, went to linux / aix)\n", 
		"Word Perfect is a good word processor.  It just doesn't run on any os.\n",
		"When Alan Cox came to Auditorium Maximum at TU Vienna,\nthe entire Auditorium was plain full.\n\n\t-mArch\n",
		"Without GNU tar I couldn't survive 2 minutes on Solaris, HPUX and Irix.\n\n\t-- Martin from gs (ghostscript)\n",
		"Mike is an excellent programmer and scientist, but always sells himself under market value,\nbut everyone else is happy then, because some money is still there for risk buffer of others.\n\n\t-- Mr. president Wolfman\n",
		"FW_ALLOW_SOURCE_SQUENCH: ... otherwise you will be open to a DDOS attack, so choose your poison.\n\t-- SuSE kernel\n",
		"I don't know, what will happen, if we fork() a next step application.\n\t-- Thomas B.\n",
		"\tI have the right to choose my OS in lab, I said:\n\t\t\"I don't want Mikey Mouse DOS, I choose linux,\n\t\tbut that couldn't damage anything.\n\t\tNext day DOS will be still intact here again.\"\n\n\tAssistant Prof. didn't believe me,\n\tbut at midnight DOS was reinstalled\n\tper dhcp, bootp, tftp from the server.\n\n\ttom@logic 1992 @EPROG LAB \n\tclaiming freedom of operation systems act!\n\n(I saw it with my own eyes)\n",
		"\tGod created the albino\npigementation fault (core dump)\n\n\t-- me myself (zen@area23.at)\n",
		"AT&T believed the world is a 32bit VAX little endian.\n\n\t-- mike@rainbow\n",
		"Software is like sex, if it's free it's better.\n\n\t-- Linus Torvalds\n",
		"Try `stty 0' -- it works much better.\n",
		"Trap full -- please empty.\n",
		"Tomorrow's computers some time next month.\n\n\t-- DEC\n",
		"To communicate is the beginning of understanding.\n\n\t-- AT&T\n",
		"Those who can't write, write manuals.\n",
		"Those who can't LaTex, write manuals in word\n",
		"This file will self-destruct in five minutes.\n",
		"* * * * * THIS TERMINAL IS IN USE * * * * *\n",
        "I'm a Lisp variable -- bind me!\n",
		"Be warned that typing \fBkillall \fIname\fP may not have the desired\neffect on non-Linux systems, especially when done by a privileged user.\n\t-- From the killall manual page\n",
        "How does RL relate to the psychology of animal behavior?\n\nBroadly speaking, RL works as a pretty good model of instrumental learning, though a detailed argument for this has never been publically made (the closest to this is probably Barto, Sutton and Watkins, 1990). On the other hand, the links between classical (or Pavlovian) conditioning and temporal-difference (TD) learning (one of the central elements of RL) are close and widely acknowledged (see Sutton and Barto, 1990).\n\n Ron Sun has developed hybrid models combining high-level and low-level skill learning, based in part on RL, which make contact with psychological data (see Sun, Merrill, and Peterson, 2001).\nhttp://incompleteideas.net/RL-FAQ.html"
	};

}
