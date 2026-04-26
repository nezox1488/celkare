package org.lwjgl.system;

// Декомпилировано с демаппингом из: org/lwjgl/system/Library.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Library {

    // ========== ПОЛЯ ==========
    public static final java.lang.String JNI_LIBRARY_NAME;
    static final java.lang.String JAVA_LIBRARY_PATH = "java.library.path";
    private static final java.util.regex.Pattern PATH_SEPARATOR;
    private static final java.util.regex.Pattern NATIVES_JAR;

    // ========== МЕТОДЫ ==========

    private Library() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void initialize() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void loadSystem(java.lang.String arg0) throws java.lang.UnsatisfiedLinkError {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.Library.loadSystem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void loadSystem(java.util.function.Consumer arg0, java.util.function.Consumer arg1, java.lang.Class arg2, java.lang.String arg3) throws java.lang.UnsatisfiedLinkError {
        // Байткод инструкций: 177
        // Строковые константы: "Loading library (system): ", "	Success", "	Using SharedLibraryLoader..." и еще 7
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.lwjgl.system.APIUtil.apiLog, java.nio.file.Paths.get и другие...
        // Доступ к полям: org.lwjgl.system.Configuration.DEBUG_LOADER, org.lwjgl.system.APIUtil.DEBUG_STREAM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean loadSystemFromLibraryPath(java.util.function.Consumer arg0, java.lang.Class arg1, java.lang.String arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.system.Configuration.get, org.lwjgl.system.Configuration.getProperty, org.lwjgl.system.Library.loadSystem
        // Доступ к полям: org.lwjgl.system.Configuration.LIBRARY_PATH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean loadSystem(java.util.function.Consumer arg0, java.lang.Class arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4) {
        // Байткод инструкций: 49
        // Строковые константы: "	%s not found in %s=%s", "	Loaded from %s: %s"
        // Вызовы методов: org.lwjgl.system.Library.findFile, java.lang.String.format, org.lwjgl.system.APIUtil.apiLog, java.nio.file.Path.toAbsolutePath, java.nio.file.Path.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static org.lwjgl.system.SharedLibrary loadNative(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.Library.loadNative
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.SharedLibrary loadNative(java.lang.Class arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.Library.loadNative
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.SharedLibrary loadNative(java.lang.Class arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.Library.loadNative
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.lwjgl.system.SharedLibrary loadNative(java.lang.Class arg0, java.lang.String arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 223
        // Строковые константы: "Loading library: ", "	Success", "	Using SharedLibraryLoader..." и еще 5
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.lwjgl.system.APIUtil.apiLog, java.nio.file.Paths.get и другие...
        // Доступ к полям: org.lwjgl.system.Configuration.DEBUG_LOADER, org.lwjgl.system.APIUtil.DEBUG_STREAM, org.lwjgl.system.Configuration.EMULATE_SYSTEM_LOADLIBRARY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.lwjgl.system.SharedLibrary loadNativeFromSystem(java.lang.String arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "	Loaded from system paths", "	Loaded from system paths: ", "	%s not found in system paths"
        // Вызовы методов: org.lwjgl.system.APIUtil.apiCreateLibrary, org.lwjgl.system.SharedLibrary.getPath, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.lwjgl.system.SharedLibrary loadNativeFromLibraryPath(java.lang.Class arg0, java.lang.String arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Configuration.get, org.lwjgl.system.Configuration.getProperty, org.lwjgl.system.Library.loadNative
        // Доступ к полям: org.lwjgl.system.Configuration.LIBRARY_PATH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.lwjgl.system.SharedLibrary loadNative(java.lang.Class arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 49
        // Строковые константы: "	%s not found in %s=%s", "	Loaded from %s: %s"
        // Вызовы методов: org.lwjgl.system.Library.findFile, java.lang.String.format, org.lwjgl.system.APIUtil.apiLog, java.nio.file.Path.toAbsolutePath, java.nio.file.Path.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.SharedLibrary loadNative(java.lang.Class arg0, org.lwjgl.system.Configuration arg1, java.lang.String[] arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.Library.loadNative
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.SharedLibrary loadNative(java.lang.Class arg0, org.lwjgl.system.Configuration arg1, java.util.function.Supplier arg2, java.lang.String[] arg3) {
        // Байткод инструкций: 89
        // Строковые константы: "No default names specified."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.lwjgl.system.Configuration.get, org.lwjgl.system.Library.loadNative, java.util.function.Supplier.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.nio.file.Path findFile(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.regex.Pattern.split, java.nio.file.Paths.get, java.nio.file.Files.isReadable
        // Доступ к полям: org.lwjgl.system.Library.PATH_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void printError(boolean arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "[LWJGL] Failed to load a libra...", "	a) Add the directory that con...", "	a) Install the library or the..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.lwjgl.system.Library.printError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void printError(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "[LWJGL] Enable debug mode with...", "[LWJGL] Enable the SharedLibra..."
        // Вызовы методов: java.io.PrintStream.println, java.lang.Boolean.valueOf, org.lwjgl.system.Configuration.get, java.lang.Boolean.booleanValue
        // Доступ к полям: org.lwjgl.system.APIUtil.DEBUG_STREAM, org.lwjgl.system.Checks.DEBUG, org.lwjgl.system.Configuration.DEBUG_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void checkHash(java.lang.Class arg0, java.nio.file.Path arg1) {
        // Байткод инструкций: 84
        // Строковые константы: ".sha1", "[LWJGL] [ERROR] Incompatible J...", "Failed to verify native librar..."
        // Вызовы методов: java.lang.Class.getClassLoader, java.lang.StringBuilder.<init>, java.nio.file.Path.getFileName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.Library.NATIVES_JAR, org.lwjgl.system.Checks.DEBUG, org.lwjgl.system.APIUtil.DEBUG_STREAM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static byte[] getSHA1(java.net.URL arg0) throws java.io.IOException {
        // Байткод инструкций: 59
        // Вызовы методов: java.net.URL.openStream, java.io.InputStream.read, java.lang.Character.digit, org.lwjgl.system.Library.$closeResource и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static byte[] getSHA1(java.nio.file.Path arg0) throws java.security.NoSuchAlgorithmException, java.io.IOException {
        // Байткод инструкций: 56
        // Строковые константы: "SHA-1"
        // Вызовы методов: java.security.MessageDigest.getInstance, java.nio.file.Files.newInputStream, java.io.InputStream.read, java.security.MessageDigest.update, org.lwjgl.system.Library.$closeResource и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void $closeResource(java.lang.Throwable arg0, java.lang.AutoCloseable arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.AutoCloseable.close, java.lang.Throwable.addSuppressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
