package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/NativeLibraryLoader.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class NativeLibraryLoader {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final java.lang.String NATIVE_RESOURCE_HOME = "META-INF/native/";
    private static final java.io.File WORKDIR;
    private static final boolean DELETE_NATIVE_LIB_AFTER_LOADING;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public static void loadFirstAvailable(java.lang.ClassLoader arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 57
        // Строковые константы: "Unable to load the library '{}...", "Failed to load any of the give..."
        // Вызовы методов: java.util.ArrayList.<init>, io.netty.util.internal.NativeLibraryLoader.load, java.util.List.add, io.netty.util.internal.logging.InternalLogger.debug, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: io.netty.util.internal.NativeLibraryLoader.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String calculatePackagePrefix() {
        // Байткод инструкций: 38
        // Строковые константы: "io!netty!util!internal!NativeL...", "Could not find prefix added to..."
        // Вызовы методов: java.lang.Class.getName, java.lang.String.replace, java.lang.String.endsWith, java.lang.String.format, java.lang.UnsatisfiedLinkError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void load(java.lang.String arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 301
        // Строковые константы: "{} cannot be loaded from java....", "META-INF/native/", ".jnilib" и еще 7
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.NativeLibraryLoader.calculatePackagePrefix, java.lang.String.replace, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.util.internal.NativeLibraryLoader.logger, io.netty.util.internal.NativeLibraryLoader.WORKDIR, io.netty.util.internal.NativeLibraryLoader.DELETE_NATIVE_LIB_AFTER_LOADING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void loadLibrary(java.lang.ClassLoader arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 58
        // Строковые константы: "Successfully loaded the librar...", "Unable to load the library '{}...", "Unable to load the library '{}..." и еще 1
        // Вызовы методов: io.netty.util.internal.NativeLibraryLoader.tryToLoadClass, io.netty.util.internal.NativeLibraryLoader.loadLibraryByHelper, io.netty.util.internal.logging.InternalLogger.debug, io.netty.util.internal.NativeLibraryUtil.loadLibrary, io.netty.util.internal.ThrowableUtil.addSuppressed и другие...
        // Доступ к полям: io.netty.util.internal.NativeLibraryLoader.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void loadLibraryByHelper(java.lang.Class arg0, java.lang.String arg1, boolean arg2) throws java.lang.UnsatisfiedLinkError {
        // Байткод инструкций: 56
        // Строковые константы: " should be a wrapper throwable"
        // Вызовы методов: io.netty.util.internal.NativeLibraryLoader$1.<init>, java.security.AccessController.doPrivileged, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.util.internal.NativeLibraryLoader.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Class tryToLoadClass(java.lang.ClassLoader arg0, java.lang.Class arg1) throws java.lang.ClassNotFoundException {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.Class.getName, java.lang.Class.forName, io.netty.util.internal.NativeLibraryLoader.classToByteArray, io.netty.util.internal.NativeLibraryLoader$2.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static byte[] classToByteArray(java.lang.Class arg0) throws java.lang.ClassNotFoundException {
        // Байткод инструкций: 93
        // Строковые константы: ".class"
        // Вызовы методов: java.lang.Class.getName, java.lang.String.lastIndexOf, java.lang.String.substring, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void closeQuietly(java.io.Closeable arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.Closeable.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private NativeLibraryLoader() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
