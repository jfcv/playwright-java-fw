# 🚀 Playwright Java Framework - Automation

An enterprise-grade UI test automation framework built using Playwright Java, structured around the Page Object Model (POM), and orchestrated by the TestNG test runner lifecycle layer.

* `src/main/java/`: Houses reusable UI interaction blueprints and descriptive abstractions.
* `pages/BoostrapFormPage.java`: Page Object Model (POM) encapsulating form locators and element interaction strategies.


* `src/test/java/`: Houses framework execution logic and verification asserts.
* `BaseTest.java`: Orchestrates parent browser setups, context configurations, global optimizations, and artifact cleanups.
* `FormTest.java`: Clean, sequential test methods strictly isolated from boilerplate infrastructure code via inheritance.



The project separates core application models from executable test runner lifecycles using standard Maven paradigms.

---

### ⚠️ Technical Features & Architecture Notice

Take into account that the current implementation prioritizes execution efficiency, modularity, and complete browser state isolation within a controlled testing environment:

* **Browser Architecture Isolation**: Implements localized sandboxing mapping out clean `Playwright -> Browser -> BrowserContext -> Page` sequences.
* **Page Object Model (POM)**: Decoupled business logic from elements, driving reusability and minimizing script maintenance.
* **Advanced Locators & Auto-waiting**: Prioritizes semantic roles and user-facing properties while relying on native element readiness gates to completely eliminate flake-prone custom sleep timers.
* **Network Interception & Optimization**: Configured custom route intercepts (`page.route`) to block expensive graphics (`.png`, `.jpg`, `.jpeg`, `.svg`) globally, maximizing execution speed and dropping bandwidth overhead.
* **State Persistence**: Serializes authentication structures via JSON state profiles (`auth_state.json`) to retain application session states cleanly.
* **Unified Tracing Engine**: Records atomic flight logs (including screenshots, action timelines, and network traces) exported directly to a standalone `trace.zip` packet.
* **TestNG Lifecycle Architecture**: Leverages annotation blocks (`@BeforeClass`, `@AfterClass`) to structure automation flows without polluting testing files.

---

### 💻 Environment Requirements & Commands

Ensure the minimum versions are present on your target system path before starting execution:

* **Java JDK**: `17` or greater
* **Apache Maven**: `3.8+`

To verify setup, run the following commands in your terminal:

```bash
java --version
mvn --version

```
