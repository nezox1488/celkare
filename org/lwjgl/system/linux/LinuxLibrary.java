package org.lwjgl.system.linux;

// Декомпилировано с демаппингом из: org/lwjgl/system/linux/LinuxLibrary.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LinuxLibrary extends org.lwjgl.system.SharedLibrary$Default {

    // ========== МЕТОДЫ ==========

    public LinuxLibrary(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.linux.LinuxLibrary.loadLibrary, org.lwjgl.system.linux.LinuxLibrary.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LinuxLibrary(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.SharedLibrary$Default.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long loadLibrary(java.lang.String arg0) {
        // Байткод инструкций: 87
        // Строковые константы: "Failed to dynamically load lib...", "(error = ", ")"
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackPush, org.lwjgl.system.MemoryStack.ASCII, org.lwjgl.system.linux.DynamicLinkLoader.dlopen, org.lwjgl.system.MemoryStack.close, java.lang.Throwable.addSuppressed и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getFunctionAddress(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.linux.LinuxLibrary.address, org.lwjgl.system.linux.DynamicLinkLoader.dlsym
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void free() {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.linux.LinuxLibrary.address, org.lwjgl.system.linux.DynamicLinkLoader.dlclose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
