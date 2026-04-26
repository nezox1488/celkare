package com.sun.glass.utils;

// Декомпилировано с демаппингом из: com/sun/glass/utils/NativeLibLoader.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class NativeLibLoader {

    // ========== ПОЛЯ ==========
    private static final java.util.HashSet loaded;
    private static boolean verbose;
    private static boolean usingModules;
    private static java.io.File libDir;
    private static java.lang.String libPrefix;
    private static java.lang.String libSuffix;

    // ========== МЕТОДЫ ==========

    public NativeLibLoader() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static synchronized void loadLibrary(java.lang.String arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.HashSet.contains, java.security.AccessController.doPrivileged, java.lang.StackWalker.getCallerClass, com.sun.glass.utils.NativeLibLoader.loadLibraryInternal, java.util.HashSet.add
        // Доступ к полям: com.sun.glass.utils.NativeLibLoader.loaded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static synchronized void loadLibrary(java.lang.String arg0, java.util.List arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.HashSet.contains, java.security.AccessController.doPrivileged, java.lang.StackWalker.getCallerClass, com.sun.glass.utils.NativeLibLoader.loadLibraryInternal, java.util.HashSet.add
        // Доступ к полям: com.sun.glass.utils.NativeLibLoader.loaded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String[] initializePath(java.lang.String arg0) {
        // Байткод инструкций: 88
        // Строковые константы: "", "."
        // Вызовы методов: java.lang.System.getProperty, java.lang.String.length, java.lang.String.indexOf, java.lang.String.substring и другие...
        // Доступ к полям: java.io.File.pathSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void loadLibraryInternal(java.lang.String arg0, java.util.List arg1, java.lang.Class arg2) {
        // Байткод инструкций: 116
        // Строковые константы: "java.library.path", "ios", "os.name" и еще 3
        // Вызовы методов: com.sun.glass.utils.NativeLibLoader.loadLibraryFullPath, java.io.PrintStream.println, com.sun.glass.utils.NativeLibLoader.loadLibraryFromResource, com.sun.glass.utils.NativeLibLoader.initializePath, java.lang.String.endsWith и другие...
        // Доступ к полям: com.sun.glass.utils.NativeLibLoader.verbose, com.sun.glass.utils.NativeLibLoader.usingModules, java.lang.System.err, java.io.File.separator, java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean loadLibraryFromResource(java.lang.String arg0, java.util.List arg1, java.lang.Class arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.utils.NativeLibLoader.installLibraryFromResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean installLibraryFromResource(java.lang.String arg0, java.util.List arg1, java.lang.Class arg2, boolean arg3) {
        // Байткод инструкций: 73
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.glass.utils.NativeLibLoader.installLibraryFromResource, java.lang.System.mapLibraryName и другие...
        // Доступ к полям: com.sun.glass.utils.NativeLibLoader.verbose, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.String cacheLibrary(java.io.InputStream arg0, java.lang.String arg1, java.lang.Class arg2) throws java.io.IOException {
        // Байткод инструкций: 177
        // Строковые константы: "javafx.version", "versionless", "javafx.cachedir" и еще 6
        // Вызовы методов: java.lang.System.getProperty, java.lang.String.isEmpty, java.io.File.<init>, java.io.File.exists, java.io.File.isDirectory и другие...
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] calculateCheckSum(java.io.File arg0) {
        // Байткод инструкций: 77
        // Строковые константы: "MD5"
        // Вызовы методов: java.io.FileInputStream.<init>, java.security.MessageDigest.getInstance, java.security.DigestInputStream.<init>, java.security.DigestInputStream.getMessageDigest, java.security.MessageDigest.reset и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void loadLibraryFullPath(java.lang.String arg0) {
        // Байткод инструкций: 178
        // Строковые константы: "ignored", "NativeLibLoader.class", "jrt:" и еще 18
        // Вызовы методов: java.lang.UnsatisfiedLinkError.<init>, java.lang.Class.getResource, java.net.URL.toString, java.lang.String.startsWith, java.lang.String.indexOf и другие...
        // Доступ к полям: com.sun.glass.utils.NativeLibLoader.usingModules, com.sun.glass.utils.NativeLibLoader.libDir, com.sun.glass.utils.NativeLibLoader.libPrefix, com.sun.glass.utils.NativeLibLoader.libSuffix, com.sun.glass.utils.NativeLibLoader.verbose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Object lambda$static$2() {
        // Байткод инструкций: 5
        // Строковые константы: "javafx.verbose"
        // Вызовы методов: java.lang.Boolean.getBoolean
        // Доступ к полям: com.sun.glass.utils.NativeLibLoader.verbose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.StackWalker lambda$loadLibrary$1() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.StackWalker.getInstance
        // Доступ к полям: java.lang.StackWalker$Option.RETAIN_CLASS_REFERENCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.StackWalker lambda$loadLibrary$0() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.StackWalker.getInstance
        // Доступ к полям: java.lang.StackWalker$Option.RETAIN_CLASS_REFERENCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
