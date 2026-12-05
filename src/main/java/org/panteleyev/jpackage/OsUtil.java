// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
package org.panteleyev.jpackage;

import static org.gradle.internal.os.OperatingSystem.current;

final class OsUtil {
    private OsUtil() {
    }

    static boolean isWindows() {
        return current().isWindows();
    }

    static boolean isMac() {
        return current().isMacOsX();
    }

    static boolean isLinux() {
        return current().isLinux();
    }
}
