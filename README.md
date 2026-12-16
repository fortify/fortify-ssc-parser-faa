# Fortify SSC Parser Plugin for FAA 


<!-- START-INCLUDE:p.marketing-intro.md -->

[Fortify Application Security](https://www.microfocus.com/en-us/solutions/application-security) provides your team with solutions to empower [DevSecOps](https://www.microfocus.com/en-us/cyberres/use-cases/devsecops) practices, enable [cloud transformation](https://www.microfocus.com/en-us/cyberres/use-cases/cloud-transformation), and secure your [software supply chain](https://www.microfocus.com/en-us/cyberres/use-cases/securing-the-software-supply-chain). As the sole Code Security solution with over two decades of expertise and acknowledged as a market leader by all major analysts, Fortify delivers the most adaptable, precise, and scalable AppSec platform available, supporting the breadth of tech you use and integrated into your preferred toolchain. We firmly believe that your great code [demands great security](https://www.microfocus.com/cyberres/application-security/developer-security), and with Fortify, go beyond 'check the box' security to achieve that.

<!-- END-INCLUDE:p.marketing-intro.md -->



<!-- START-INCLUDE:repo-intro.md -->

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

<!-- END-INCLUDE:repo-intro.md -->


## Resources


<!-- START-INCLUDE:repo-resources.md -->

* **Usage**: [USAGE.md](USAGE.md)
* **Releases**: https://github.com/fortify/fortify-ssc-parser-faa/releases
    * _Development releases may be unstable or non-functional. The `*-thirdparty.zip` file is for informational purposes only and does not need to be downloaded._
* **Sample input files**: [sampleData](sampleData)
* **Source code**: https://github.com/fortify/fortify-ssc-parser-faa
* **Automated builds**: https://github.com/fortify/fortify-ssc-parser-faa/actions
* **Contributing Guidelines**: [CONTRIBUTING.md](CONTRIBUTING.md)
* **Code of Conduct**: [CODE_OF_CONDUCT.md](CODE_OF_CONDUCT.md)
* **License**: [LICENSE.txt](LICENSE.txt)
* **SARIF specification**: https://docs.oasis-open.org/sarif/sarif/v2.1.0/os/sarif-v2.1.0-os.html

<!-- END-INCLUDE:repo-resources.md -->



<!-- START-INCLUDE:h2.support.md -->

## Support

For general assistance, please join the [Fortify Community](https://community.opentext.com/cybersec/fortify/) to get tips and tricks from other users and the OpenText team.
 
OpenText customers can contact our world-class [support team](https://www.opentext.com/support/opentext-enterprise/) for questions, enhancement requests and bug reports. You can also raise questions and issues through your OpenText Fortify representative like Customer Success Manager or Technical Account Manager if applicable.

You may also consider raising questions or issues through the [GitHub Issues page](https://github.com/fortify/fortify-ssc-parser-faa/issues) (if available for this repository), providing public visibility and allowing anyone (including all contributors) to review and comment on your question or issue. Note that this requires a GitHub account, and given public visibility, you should refrain from posting any confidential data through this channel. 

<!-- END-INCLUDE:h2.support.md -->


---

*[This document was auto-generated from README.template.md; do not edit by hand](https://github.com/fortify/shared-doc-resources/blob/main/USAGE.md)*
