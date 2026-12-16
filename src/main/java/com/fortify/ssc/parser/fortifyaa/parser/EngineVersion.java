package com.fortify.ssc.parser.fortifyaa.parser;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Maps the FAA release label (for example {@code 27.1-preview2}, {@code 27.1},
 * {@code 27.1-SNAPSHOT}) to the engine version reported to SSC.
 *
 * <p>SSC rejects an upload whose engine version compares lower than that of the
 * previous scan in the application version. SSC splits engine versions on
 * {@code .}, compares numeric parts numerically and anything else as plain text.
 * FAA's release labels don't order correctly under those rules (for example,
 * {@code 27.1-preview2} would rank above {@code 27.1}), so they are encoded as
 * purely numeric parts:</p>
 *
 * <ul>
 * <li>Preview: {@code FAA yy.Q.patch.0.N[.M]}</li>
 * <li>Release: {@code FAA yy.Q.patch.1}</li>
 * <li>Snapshot: {@code FAA 0.yy.Q.patch}, ranking below every preview and
 * release, so snapshot results can't be uploaded to an application version that
 * already contains preview or release results</li>
 * <li>Missing or unrecognized: {@code FAA 0}, ranking below everything else</li>
 * </ul>
 *
 * <p>The {@code FAA } prefix ranks every encoded version above the engine versions
 * stored by earlier plugin versions, which start with {@code FAA (}, so existing
 * application versions accept the new encoding.</p>
 */
public final class EngineVersion {
	private static final String PREFIX = "FAA ";
	static final String UNKNOWN = PREFIX + "0";
	private static final Pattern VERSION_PATTERN = Pattern.compile(
			"(\\d{1,9})\\.(\\d{1,9})(?:\\.(\\d{1,9}))?(?:-preview(\\d{1,9})(?:\\.(\\d{1,9}))?)?(-SNAPSHOT)?",
			Pattern.CASE_INSENSITIVE);

	private EngineVersion() {}

	public static String fromFaaVersion(String faaVersion) {
		Matcher m = faaVersion == null ? null : VERSION_PATTERN.matcher(faaVersion.trim());
		if ( m == null || !m.matches() ) {
			return UNKNOWN;
		}
		String base = number(m.group(1)) + "." + number(m.group(2)) + "." + number(m.group(3));
		if ( m.group(6) != null ) {
			return PREFIX + "0." + base;
		}
		if ( m.group(4) != null ) {
			String preview = PREFIX + base + ".0." + number(m.group(4));
			return m.group(5) == null ? preview : preview + "." + number(m.group(5));
		}
		return PREFIX + base + ".1";
	}

	private static long number(String digits) {
		return digits == null ? 0 : Long.parseLong(digits);
	}
}
