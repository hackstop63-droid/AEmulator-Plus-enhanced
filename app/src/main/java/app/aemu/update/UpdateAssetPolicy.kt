package app.aemu.update

/** Never cross-install distribution variants. The Enhanced fork uses a distinct package and is not updated with upstream APKs. */
object UpdateAssetPolicy {
    const val UPSTREAM_PACKAGE = "app.aemu.plus"

    fun matches(name: String, applicationId: String): Boolean =
        applicationId == UPSTREAM_PACKAGE && name.endsWith("-$UPSTREAM_PACKAGE.apk", ignoreCase = true)
}
