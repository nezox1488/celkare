package org.apache.commons.lang3;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/SystemUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SystemUtils {

    // ========== ПОЛЯ ==========
    private static final java.lang.String OS_NAME_WINDOWS_PREFIX = "Windows";
    private static final java.lang.String USER_HOME_KEY = "user.home";
    private static final java.lang.String USER_DIR_KEY = "user.dir";
    private static final java.lang.String JAVA_IO_TMPDIR_KEY = "java.io.tmpdir";
    private static final java.lang.String JAVA_HOME_KEY = "java.home";
    public static final java.lang.String AWT_TOOLKIT;
    public static final java.lang.String FILE_ENCODING;
    public static final java.lang.String FILE_SEPARATOR;
    public static final java.lang.String JAVA_AWT_FONTS;
    public static final java.lang.String JAVA_AWT_GRAPHICSENV;
    public static final java.lang.String JAVA_AWT_HEADLESS;
    public static final java.lang.String JAVA_AWT_PRINTERJOB;
    public static final java.lang.String JAVA_CLASS_PATH;
    public static final java.lang.String JAVA_CLASS_VERSION;
    public static final java.lang.String JAVA_COMPILER;
    public static final java.lang.String JAVA_ENDORSED_DIRS;
    public static final java.lang.String JAVA_EXT_DIRS;
    public static final java.lang.String JAVA_HOME;
    public static final java.lang.String JAVA_IO_TMPDIR;
    public static final java.lang.String JAVA_LIBRARY_PATH;
    public static final java.lang.String JAVA_RUNTIME_NAME;
    public static final java.lang.String JAVA_RUNTIME_VERSION;
    public static final java.lang.String JAVA_SPECIFICATION_NAME;
    public static final java.lang.String JAVA_SPECIFICATION_VENDOR;
    public static final java.lang.String JAVA_SPECIFICATION_VERSION;
    private static final org.apache.commons.lang3.JavaVersion JAVA_SPECIFICATION_VERSION_AS_ENUM;
    public static final java.lang.String JAVA_UTIL_PREFS_PREFERENCES_FACTORY;
    public static final java.lang.String JAVA_VENDOR;
    public static final java.lang.String JAVA_VENDOR_URL;
    public static final java.lang.String JAVA_VERSION;
    public static final java.lang.String JAVA_VM_INFO;
    public static final java.lang.String JAVA_VM_NAME;
    public static final java.lang.String JAVA_VM_SPECIFICATION_NAME;
    public static final java.lang.String JAVA_VM_SPECIFICATION_VENDOR;
    public static final java.lang.String JAVA_VM_SPECIFICATION_VERSION;
    public static final java.lang.String JAVA_VM_VENDOR;
    public static final java.lang.String JAVA_VM_VERSION;
    public static final java.lang.String LINE_SEPARATOR;
    public static final java.lang.String OS_ARCH;
    public static final java.lang.String OS_NAME;
    public static final java.lang.String OS_VERSION;
    public static final java.lang.String PATH_SEPARATOR;
    public static final java.lang.String USER_COUNTRY;
    public static final java.lang.String USER_DIR;
    public static final java.lang.String USER_HOME;
    public static final java.lang.String USER_LANGUAGE;
    public static final java.lang.String USER_NAME;
    public static final java.lang.String USER_TIMEZONE;
    public static final boolean IS_JAVA_1_1;
    public static final boolean IS_JAVA_1_2;
    public static final boolean IS_JAVA_1_3;
    public static final boolean IS_JAVA_1_4;
    public static final boolean IS_JAVA_1_5;
    public static final boolean IS_JAVA_1_6;
    public static final boolean IS_JAVA_1_7;
    public static final boolean IS_JAVA_1_8;
    public static final boolean IS_JAVA_1_9;
    public static final boolean IS_JAVA_9;
    public static final boolean IS_OS_AIX;
    public static final boolean IS_OS_HP_UX;
    public static final boolean IS_OS_400;
    public static final boolean IS_OS_IRIX;
    public static final boolean IS_OS_LINUX;
    public static final boolean IS_OS_MAC;
    public static final boolean IS_OS_MAC_OSX;
    public static final boolean IS_OS_MAC_OSX_CHEETAH;
    public static final boolean IS_OS_MAC_OSX_PUMA;
    public static final boolean IS_OS_MAC_OSX_JAGUAR;
    public static final boolean IS_OS_MAC_OSX_PANTHER;
    public static final boolean IS_OS_MAC_OSX_TIGER;
    public static final boolean IS_OS_MAC_OSX_LEOPARD;
    public static final boolean IS_OS_MAC_OSX_SNOW_LEOPARD;
    public static final boolean IS_OS_MAC_OSX_LION;
    public static final boolean IS_OS_MAC_OSX_MOUNTAIN_LION;
    public static final boolean IS_OS_MAC_OSX_MAVERICKS;
    public static final boolean IS_OS_MAC_OSX_YOSEMITE;
    public static final boolean IS_OS_MAC_OSX_EL_CAPITAN;
    public static final boolean IS_OS_FREE_BSD;
    public static final boolean IS_OS_OPEN_BSD;
    public static final boolean IS_OS_NET_BSD;
    public static final boolean IS_OS_OS2;
    public static final boolean IS_OS_SOLARIS;
    public static final boolean IS_OS_SUN_OS;
    public static final boolean IS_OS_UNIX;
    public static final boolean IS_OS_WINDOWS;
    public static final boolean IS_OS_WINDOWS_2000;
    public static final boolean IS_OS_WINDOWS_2003;
    public static final boolean IS_OS_WINDOWS_2008;
    public static final boolean IS_OS_WINDOWS_2012;
    public static final boolean IS_OS_WINDOWS_95;
    public static final boolean IS_OS_WINDOWS_98;
    public static final boolean IS_OS_WINDOWS_ME;
    public static final boolean IS_OS_WINDOWS_NT;
    public static final boolean IS_OS_WINDOWS_XP;
    public static final boolean IS_OS_WINDOWS_VISTA;
    public static final boolean IS_OS_WINDOWS_7;
    public static final boolean IS_OS_WINDOWS_8;
    public static final boolean IS_OS_WINDOWS_10;
    public static final boolean IS_OS_ZOS;

    // ========== МЕТОДЫ ==========

    public static java.io.File getJavaHome() {
        // Байткод инструкций: 6
        // Строковые константы: "java.home"
        // Вызовы методов: java.lang.System.getProperty, java.io.File.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.File getJavaIoTmpDir() {
        // Байткод инструкций: 6
        // Строковые константы: "java.io.tmpdir"
        // Вызовы методов: java.lang.System.getProperty, java.io.File.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean getJavaVersionMatches(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.SystemUtils.isJavaVersionMatch
        // Доступ к полям: org.apache.commons.lang3.SystemUtils.JAVA_SPECIFICATION_VERSION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean getOSMatches(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.SystemUtils.isOSMatch
        // Доступ к полям: org.apache.commons.lang3.SystemUtils.OS_NAME, org.apache.commons.lang3.SystemUtils.OS_VERSION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean getOSMatchesName(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.SystemUtils.isOSNameMatch
        // Доступ к полям: org.apache.commons.lang3.SystemUtils.OS_NAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.String getSystemProperty(java.lang.String arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "Caught a SecurityException rea...", "'; the SystemUtils property va..."
        // Вызовы методов: java.lang.System.getProperty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.PrintStream.println
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.File getUserDir() {
        // Байткод инструкций: 6
        // Строковые константы: "user.dir"
        // Вызовы методов: java.lang.System.getProperty, java.io.File.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.File getUserHome() {
        // Байткод инструкций: 6
        // Строковые константы: "user.home"
        // Вызовы методов: java.lang.System.getProperty, java.io.File.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isJavaAwtHeadless() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Boolean.toString, java.lang.String.equals
        // Доступ к полям: java.lang.Boolean.TRUE, org.apache.commons.lang3.SystemUtils.JAVA_AWT_HEADLESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isJavaVersionAtLeast(org.apache.commons.lang3.JavaVersion arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.JavaVersion.atLeast
        // Доступ к полям: org.apache.commons.lang3.SystemUtils.JAVA_SPECIFICATION_VERSION_AS_ENUM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isJavaVersionMatch(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.String.startsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isOSMatch(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.commons.lang3.SystemUtils.isOSNameMatch, org.apache.commons.lang3.SystemUtils.isOSVersionMatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isOSNameMatch(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.String.startsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isOSVersionMatch(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 40
        // Строковые константы: "\.", "\."
        // Вызовы методов: org.apache.commons.lang3.StringUtils.isEmpty, java.lang.String.split, java.lang.Math.min, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public SystemUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
