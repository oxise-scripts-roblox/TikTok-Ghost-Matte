package app.template.patches.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.SupportedAbi

object Constants {
    val COMPATIBILITY_EXAMPLE = Compatibility(
        name = "TikTok Ghost Matte",
        packageName = "com.zhiliaoapp.musically",
        apkFileType = ApkFileType.APK,
        appIconColor = 0x718675,
        targets = listOf(
            AppTarget(
                version = "48.0.4",
                isExperimental = true
            )
        )
    )

    val COMPATIBILITY_EXAMPLE_2 = Compatibility(
        name = "XYZ app",
        packageName = "com.example.app",
        apkFileType = ApkFileType.APKM,
        appIconColor = 0x00FF45,
        targets = listOf(
            AppTarget(version = null, isExperimental = true),
            AppTarget(version = "1.0.2")
        )
    )

    val COMPATIBILITY_EXAMPLE_3 = Compatibility(
        name = "XYZ app",
        packageName = "com.example.app",
        apkFileType = ApkFileType.APKM,
        appIconColor = 0x00FF45,
        targets = listOf(
            AppTarget(
                version = "1.0.5",
                versionCodes = mapOf(
                    SupportedAbi.ARM64_V8A to 584009457,
                    SupportedAbi.ARMEABI_V7A to 584119423
                )
            )
        )
    )
}