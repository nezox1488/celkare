package org.lwjgl.system;

// Декомпилировано с демаппингом из: org/lwjgl/system/LibraryResource.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class LibraryResource {

    // ========== МЕТОДЫ ==========

    private LibraryResource() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.nio.file.Path load(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.LibraryResource.load
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.file.Path load(java.lang.Class arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.LibraryResource.load
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.nio.file.Path load(java.lang.Class arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 200
        // Строковые константы: "Loading library resource: ", "Failed to locate library resou...", "	Success" и еще 4
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.lwjgl.system.APIUtil.apiLog, java.nio.file.Paths.get и другие...
        // Доступ к полям: org.lwjgl.system.Configuration.DEBUG_LOADER, org.lwjgl.system.APIUtil.DEBUG_STREAM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.nio.file.Path loadFromLibraryPath(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.Configuration.get, org.lwjgl.system.Configuration.getProperty, org.lwjgl.system.LibraryResource.load
        // Доступ к полям: org.lwjgl.system.Configuration.LIBRARY_PATH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.nio.file.Path load(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 41
        // Строковые константы: "	%s not found in %s=%s", "	Loaded from %s: %s"
        // Вызовы методов: org.lwjgl.system.Library.findFile, java.lang.String.format, org.lwjgl.system.APIUtil.apiLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.file.Path load(java.lang.Class arg0, org.lwjgl.system.Configuration arg1, java.lang.String[] arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.LibraryResource.load
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.file.Path load(java.lang.Class arg0, org.lwjgl.system.Configuration arg1, java.util.function.Supplier arg2, java.lang.String[] arg3) {
        // Байткод инструкций: 85
        // Строковые константы: "No default names specified."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.lwjgl.system.Configuration.get, org.lwjgl.system.LibraryResource.load, java.util.function.Supplier.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void printError() {
        // Байткод инструкций: 3
        // Строковые константы: "[LWJGL] Failed to load a libra..."
        // Вызовы методов: org.lwjgl.system.Library.printError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
