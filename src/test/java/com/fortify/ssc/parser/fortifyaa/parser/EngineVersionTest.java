package com.fortify.ssc.parser.fortifyaa.parser;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class EngineVersionTest {
	@ParameterizedTest
	@CsvSource(nullValues = "null", value = {
		"27.1-preview2,          FAA 27.1.0.0.2",
		"26.4-preview4.1,        FAA 26.4.0.0.4.1",
		"27.1,                   FAA 27.1.0.1",
		"26.4.0,                 FAA 26.4.0.1",
		"27.1.1,                 FAA 27.1.1.1",
		"27.1-SNAPSHOT,          FAA 0.27.1.0",
		"26.4-preview5-SNAPSHOT, FAA 0.26.4.0",
		"26.4.0-SNAPSHOT,        FAA 0.26.4.0",
		"' 27.1 ',               FAA 27.1.0.1",
		"null,                   FAA 0",
		"'',                     FAA 0",
		"27.1-beta,              FAA 0",
		"9999999999.1,           FAA 0",
	})
	void testFromFaaVersion(String faaVersion, String expected) {
		assertEquals(expected, EngineVersion.fromFaaVersion(faaVersion));
	}
}
