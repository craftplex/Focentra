package com.niloy.focentra.data.provider

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.util.Log
import java.security.MessageDigest

internal object DaynexaTrust {

    const val PACKAGE_NAME = "com.niloy.daynexa"
    const val SIGNING_CERTIFICATE_SHA256 =
        "ae83521054a06eb30a41b1a5084d6cab781fcec88de2b39c0bde8bebc205215b"

    fun isTrustedCaller(context: Context, callingUid: Int): Boolean {
        val packageManager = context.packageManager
        val callerPackages = packageManager.getPackagesForUid(callingUid)
        if (callerPackages?.contains(PACKAGE_NAME) != true) return false

        return isTrustedIdentity(callerPackages, signingCertificateSha256(packageManager))
    }

    fun isTrustedInstalledPackage(context: Context): Boolean {
        return isTrustedIdentity(
            arrayOf(PACKAGE_NAME),
            signingCertificateSha256(context.packageManager)
        )
    }

    internal fun isTrustedIdentity(
        packagesForUid: Array<String>?,
        certificateSha256: String?
    ): Boolean {
        return packagesForUid?.contains(PACKAGE_NAME) == true &&
            certificateSha256.equals(SIGNING_CERTIFICATE_SHA256, ignoreCase = true)
    }

    private fun signingCertificateSha256(packageManager: PackageManager): String? {
        val packageInfo = try {
            val flags = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                PackageManager.GET_SIGNING_CERTIFICATES
            } else {
                @Suppress("DEPRECATION")
                PackageManager.GET_SIGNATURES
            }
            packageManager.getPackageInfo(PACKAGE_NAME, flags)
        } catch (e: PackageManager.NameNotFoundException) {
            Log.i("DaynexaTrust", "Daynexa is not installed.")
            return null
        }

        val signatures = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            packageInfo.signingInfo?.apkContentsSigners
        } else {
            @Suppress("DEPRECATION")
            packageInfo.signatures
        }

        return signatures
            ?.asSequence()
            ?.map { signature ->
                MessageDigest.getInstance("SHA-256")
                    .digest(signature.toByteArray())
                    .joinToString("") { byte -> "%02x".format(byte.toInt() and 0xff) }
            }
            ?.firstOrNull { it.equals(SIGNING_CERTIFICATE_SHA256, ignoreCase = true) }
    }
}
