package com.cleanroommc.relauncher.download.schema;

import com.cleanroommc.platformutils.Architecture;
import com.cleanroommc.platformutils.OperatingSystem;
import com.cleanroommc.platformutils.Platform;
import com.cleanroommc.relauncher.CleanroomRelauncher;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class VersionRulesTest {

    private static final Platform LINUX_X64 = Platform.of(OperatingSystem.LINUX, Architecture.X64);
    private static final Platform LINUX_ARM64 = Platform.of(OperatingSystem.LINUX, Architecture.ARM64);
    private static final Platform WINDOWS_X86 = Platform.of(OperatingSystem.WINDOWS, Architecture.X86);
    private static final Platform FREEBSD_X64 = Platform.of(OperatingSystem.FREE_BSD, Architecture.X64);

    private static Version.Library library(String classifier, String os, String arch) {
        String url = "https://repo.maven.apache.org/maven2/org/lwjgl/lwjgl/3.4.3/lwjgl-3.4.3-" + classifier + ".jar";
        Version version = CleanroomRelauncher.GSON.fromJson(
                "{\"libraries\":[{\"name\":\"org.lwjgl:lwjgl:3.4.3:" + classifier + "\","
                        + "\"downloads\":{\"artifact\":{\"url\":\"" + url + "\"}},"
                        + "\"rules\":[{\"action\":\"allow\",\"os\":{\"name\":\"" + os + "\",\"arch\":\"" + arch + "\"}}]}]}",
                Version.class);
        return version.libraries.get(0);
    }

    @Test
    void classpathNativesMatchOnlyTheirArchitecture() {
        Version.Library linux = library("natives-linux", "linux", "x64");
        Version.Library linuxArm = library("natives-linux-arm64", "linux", "arm64");
        Version.Library windowsX86 = library("natives-windows-x86", "windows", "x86");
        Version.Library freebsd = library("natives-freebsd", "freebsd", "x64");

        assertTrue(linux.isValidForOS(LINUX_X64));
        assertFalse(linux.isValidForOS(LINUX_ARM64));
        assertFalse(linuxArm.isValidForOS(LINUX_X64));
        assertTrue(linuxArm.isValidForOS(LINUX_ARM64));
        assertTrue(windowsX86.isValidForOS(WINDOWS_X86));
        assertFalse(windowsX86.isValidForOS(LINUX_X64));
        assertTrue(freebsd.isValidForOS(FREEBSD_X64));
        assertFalse(freebsd.isValidForOS(LINUX_X64));
    }

    @Test
    void anotherArchitecturesJarIsNeverTreatedAsANative() {
        assertNull(library("natives-linux-arm64", "linux", "arm64").getNative(LINUX_X64));
        Version.Library linux = library("natives-linux", "linux", "x64");
        assertEquals(linux.downloads.artifact, linux.getNative(LINUX_X64));
    }

}
