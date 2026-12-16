This Fortify SSC parser plugin imports the results produced by the **Fortify
Agentic Analyzer (FAA)** — OpenText's AI-powered SAST capability that finds
vulnerabilities complementary to traditional data-flow SAST. The analyzer emits
its findings as **SARIF 2.1.0**; this plugin reads that SARIF and displays the
findings in Fortify Software Security Center (SSC) under the `FORTIFY_AA` engine
type.

The plugin is a lightly-customized derivative of Fortify's standard SARIF parser
plugin ([`fortify-ssc-parser-sarif`](https://github.com/fortify/fortify-ssc-parser-sarif)),
tailored to the specific, fixed shape of FAA's SARIF output (Fortify taxonomy
categories, `fortify-severity`, stable instance fingerprints, and a single
canonical sink location per finding).

### Limitations

* **SARIF 2.1.0 only**
  The plugin parses the SARIF 2.1.0 produced by the Fortify Agentic Analyzer.
  Other SARIF versions are rejected.

* **One engine type per application version**
  Due to limitations in the SSC parser framework, results from different scan
  engines cannot be merged into a single SSC application version. Upload FAA
  results to an application version dedicated to the `FORTIFY_AA` engine type.

* **Engine version ordering**
  SSC rejects results from an older engine version than the previous scan in
  the same application version. The plugin therefore reports the FAA version in
  an SSC-comparable form, ranking previews before the corresponding release
  (for example, `27.1-preview2` becomes `FAA 27.1.0.0.2` and `27.1` becomes
  `FAA 27.1.0.1`), regardless of the agent or model used. Snapshot builds (for
  example, `27.1-SNAPSHOT` becomes `FAA 0.27.1.0`) rank below all previews and
  releases: snapshot results can be followed by preview or release results, but
  can't be uploaded to an application version that already contains preview or
  release results.

* **Scan label**
  When `automationDetails.id` is absent or blank, the plugin uses the original
  FAA version and agent/model as the SSC scan label, for example
  `27.1-preview2 / FAA (Pi+Sonnet5)`. An explicit `automationDetails.id` takes
  precedence. If only the version or agent is available, that value is used alone.
