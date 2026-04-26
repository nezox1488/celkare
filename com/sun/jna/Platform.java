package com.sun.jna;

// Декомпилировано с демаппингом из: com/sun/jna/Platform.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class Platform {

    // ========== ПОЛЯ ==========
    public static final int UNSPECIFIED = -1;
    public static final int MAC = 0;
    public static final int LINUX = 1;
    public static final int WINDOWS = 2;
    public static final int SOLARIS = 3;
    public static final int FREEBSD = 4;
    public static final int OPENBSD = 5;
    public static final int WINDOWSCE = 6;
    public static final int AIX = 7;
    public static final int ANDROID = 8;
    public static final int GNU = 9;
    public static final int KFREEBSD = 10;
    public static final int NETBSD = 11;
    public static final boolean RO_FIELDS;
    public static final boolean HAS_BUFFERS;
    public static final boolean HAS_AWT;
    public static final boolean HAS_JAWT;
    public static final java.lang.String MATH_LIBRARY_NAME;
    public static final java.lang.String C_LIBRARY_NAME;
    public static final boolean HAS_DLL_CALLBACKS;
    public static final java.lang.String RESOURCE_PREFIX;
    private static final int osType;
    public static final java.lang.String ARCH;

    // ========== МЕТОДЫ ==========

    private Platform() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static final int getOSType() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.jna.Platform.osType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final boolean isMac() {
        // Байткод инструкций: 8
        // Доступ к полям: com.sun.jna.Platform.osType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean isAndroid() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.jna.Platform.osType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean isLinux() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.jna.Platform.osType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean isAIX() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.jna.Platform.osType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean isAix() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.jna.Platform.isAIX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean isWindowsCE() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.jna.Platform.osType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean isWindows() {
        // Байткод инструкций: 13
        // Доступ к полям: com.sun.jna.Platform.osType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean isSolaris() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.jna.Platform.osType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean isFreeBSD() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.jna.Platform.osType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean isOpenBSD() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.jna.Platform.osType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean isNetBSD() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.jna.Platform.osType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean isGNU() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.jna.Platform.osType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean iskFreeBSD() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.jna.Platform.osType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean isX11() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.jna.Platform.isWindows, com.sun.jna.Platform.isMac
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean hasRuntimeExec() {
        // Байткод инструкций: 12
        // Строковые константы: "J9", "java.vm.name"
        // Вызовы методов: com.sun.jna.Platform.isWindowsCE, java.lang.System.getProperty, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean is64Bit() {
        // Байткод инструкций: 49
        // Строковые константы: "sun.arch.data.model", "com.ibm.vm.bitmode", "64" и еще 6
        // Вызовы методов: java.lang.System.getProperty, java.lang.String.equals
        // Доступ к полям: com.sun.jna.Platform.ARCH, com.sun.jna.Native.POINTER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean isIntel() {
        // Байткод инструкций: 9
        // Строковые константы: "x86"
        // Вызовы методов: java.lang.String.startsWith
        // Доступ к полям: com.sun.jna.Platform.ARCH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean isPPC() {
        // Байткод инструкций: 9
        // Строковые константы: "ppc"
        // Вызовы методов: java.lang.String.startsWith
        // Доступ к полям: com.sun.jna.Platform.ARCH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean isARM() {
        // Байткод инструкций: 4
        // Строковые константы: "arm"
        // Вызовы методов: java.lang.String.startsWith
        // Доступ к полям: com.sun.jna.Platform.ARCH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean isSPARC() {
        // Байткод инструкций: 4
        // Строковые константы: "sparc"
        // Вызовы методов: java.lang.String.startsWith
        // Доступ к полям: com.sun.jna.Platform.ARCH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.lang.String getCanonicalArchitecture(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 68
        // Строковые константы: "powerpc", "ppc", "powerpc64" и еще 13
        // Вызовы методов: java.lang.String.toLowerCase, java.lang.String.trim, java.lang.String.equals, java.lang.System.getProperty и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isSoftFloat() {
        // Байткод инструкций: 25
        // Строковые константы: "/proc/self/exe"
        // Вызовы методов: java.io.File.<init>, java.io.File.getCanonicalPath, com.sun.jna.ELFAnalyser.analyse, com.sun.jna.ELFAnalyser.isArmSoftFloat, java.lang.Class.getName
        // Доступ к полям: java.util.logging.Level.FINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.lang.String getNativeLibraryResourcePrefix() {
        // Байткод инструкций: 15
        // Строковые константы: "jna.prefix", "os.arch", "os.name"
        // Вызовы методов: java.lang.System.getProperty, com.sun.jna.Platform.getOSType, com.sun.jna.Platform.getNativeLibraryResourcePrefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String getNativeLibraryResourcePrefix(int arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Platform.isSoftFloat, com.sun.jna.Platform.getNativeLibraryResourcePrefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String getNativeLibraryResourcePrefix(int arg0, java.lang.String arg1, java.lang.String arg2, boolean arg3) {
        // Байткод инструкций: 147
        // Строковые константы: "arm", "arm", "android-" и еще 11
        // Вызовы методов: com.sun.jna.Platform.getCanonicalArchitecture, java.lang.String.startsWith, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
