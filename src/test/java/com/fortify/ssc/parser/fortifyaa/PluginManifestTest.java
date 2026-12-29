package com.fortify.ssc.parser.fortifyaa;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.InputStream;
import java.net.URL;

import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;

import org.junit.jupiter.api.Test;

/**
 * Validates plugin.xml against the manifest schema bundled with plugin-api, as SSC
 * rejects plugins with a non-conforming manifest (e.g. a description longer than
 * 500 characters) at upload time.
 */
class PluginManifestTest {
	private static final String MANIFEST_XSD = "/schema/pluginmanifest-1.1.xsd";
	private static final String PLUGIN_XML = "/plugin.xml";

	@Test
	void pluginXmlConformsToManifestSchema() throws Exception {
		URL xsd = getClass().getResource(MANIFEST_XSD);
		assertNotNull(xsd, MANIFEST_XSD + " not found on classpath (expected in plugin-api)");
		Schema schema = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI).newSchema(xsd);
		try (InputStream manifest = getClass().getResourceAsStream(PLUGIN_XML)) {
			assertNotNull(manifest, PLUGIN_XML + " not found on classpath");
			schema.newValidator().validate(new StreamSource(manifest));
		}
	}
}
