package com.fortify.ssc.parser.fortifyaa.parser;

import java.io.IOException;
import java.util.Date;

import org.apache.commons.lang3.StringUtils;

import com.fortify.plugin.api.ScanBuilder;
import com.fortify.plugin.api.ScanData;
import com.fortify.plugin.api.ScanEntry;
import com.fortify.plugin.api.ScanParsingException;
import com.fortify.util.ssc.parser.json.ScanDataStreamingJsonParser;

/**
 * This class parses the SARIF JSON to set the various {@link ScanBuilder}
 * properties for the Fortify AA parser plugin.
 */
public class ScanParser {
	public static final String MSG_UNSUPPORTED_INPUT_FILE_VERSION = "Unsupported input file version";
	private final ScanData scanData;
	private final ScanEntry scanEntry;
    private final ScanBuilder scanBuilder;
    private String version;
    private int numFiles = 0;
    private String agent;
    private String agentVersion;
    private String driverVersion;
    private String scanLabel;
    private Integer elapsedSeconds;
    
	public ScanParser(final ScanData scanData, final ScanEntry scanEntry, final ScanBuilder scanBuilder) {
		this.scanData = scanData;
		this.scanEntry = scanEntry;
		this.scanBuilder = scanBuilder;
	}
	
	public final void parse() throws ScanParsingException, IOException {
		new ScanDataStreamingJsonParser()
			.handler("/version", jp -> version=jp.getValueAsString())
			.handler("/runs/*/invocations/*/endTimeUtc", jp -> scanBuilder.setScanDate(jp.readValueAs(Date.class)))
			.handler("/runs/*/invocations/*/machine", jp -> scanBuilder.setHostName(jp.getValueAsString()))
			.handler("/runs/*/tool/driver/version", jp -> driverVersion=jp.getValueAsString())
			.handler("/runs/*/invocations/*/properties/agent", jp -> agent=jp.getValueAsString())
			.handler("/runs/*/invocations/*/properties/agentVersion", jp -> agentVersion=jp.getValueAsString())
			.handler("/runs/*/invocations/*/properties/elapsedSeconds", jp -> elapsedSeconds=jp.getValueAsInt())
			.handler("/runs/*/automationDetails/guid", jp -> scanBuilder.setBuildId(jp.getValueAsString()))
			.handler("/runs/*/automationDetails/id", jp -> scanLabel=jp.getValueAsString())
			.handler("/runs/*/artifacts", jp -> numFiles+=jp.countArrayEntries())
			.parse(scanData, scanEntry);
		
		if ( !"2.1.0".equals(version) ) {
			throw new ScanParsingException(MSG_UNSUPPORTED_INPUT_FILE_VERSION+": "+version);
		}
		String faaVersion = StringUtils.isNotBlank(agentVersion) ? agentVersion : driverVersion;
		scanBuilder.setEngineVersion(EngineVersion.fromFaaVersion(faaVersion));
		if ( StringUtils.isBlank(scanLabel) ) {
			scanLabel = StringUtils.isBlank(agent) ? faaVersion
					: StringUtils.isBlank(faaVersion) ? agent : faaVersion + " / " + agent;
		}
		if ( StringUtils.isNotBlank(scanLabel) ) {
			scanBuilder.setScanLabel(scanLabel);
		}
		if ( elapsedSeconds != null ) {
			scanBuilder.setElapsedTime(elapsedSeconds);
		}
		if ( numFiles > 0 ) {
			scanBuilder.setNumFiles(numFiles);
		}
		scanBuilder.completeScan();
	}
}
