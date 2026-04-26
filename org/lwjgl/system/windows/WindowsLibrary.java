package org.lwjgl.system.windows;

// Декомпилировано с демаппингом из: org/lwjgl/system/windows/WindowsLibrary.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class WindowsLibrary extends org.lwjgl.system.SharedLibrary$Default {

    // ========== ПОЛЯ ==========
    public static final long HINSTANCE;

    // ========== МЕТОДЫ ==========

    public WindowsLibrary(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.windows.WindowsLibrary.loadLibrary, org.lwjgl.system.windows.WindowsLibrary.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WindowsLibrary(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.SharedLibrary$Default.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long loadLibrary(java.lang.String arg0) {
        // Байткод инструкций: 60
        // Строковые константы: "Failed to load library: ", " (error code = ", ")"
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackPush, org.lwjgl.system.MemoryStack.UTF16, org.lwjgl.system.windows.WinBase.LoadLibrary, org.lwjgl.system.windows.WindowsLibrary.$closeResource, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getFunctionAddress(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.windows.WindowsLibrary.address, org.lwjgl.system.windows.WinBase.GetProcAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void free() {
        // Байткод инструкций: 16
        // Строковые константы: "Failed to unload library: "
        // Вызовы методов: org.lwjgl.system.windows.WindowsLibrary.address, org.lwjgl.system.windows.WinBase.FreeLibrary, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.lwjgl.system.windows.WindowsLibrary.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void $closeResource(java.lang.Throwable arg0, java.lang.AutoCloseable arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.AutoCloseable.close, java.lang.Throwable.addSuppressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
