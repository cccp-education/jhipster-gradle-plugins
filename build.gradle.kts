// CNV-25 — the publishing convention is applied on the root project only to
// expose `verifyCentralPortalCentralized`, which audits `settings.gradle.kts`
// (the mono-repo settings live here, not in the subprojects).
plugins {
    id("education.cccp.build.publishing")
}
