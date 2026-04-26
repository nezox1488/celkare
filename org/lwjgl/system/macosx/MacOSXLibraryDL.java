package org.lwjgl.system.macosx;

// Декомпилировано с демаппингом из: org/lwjgl/system/macosx/MacOSXLibraryDL.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class MacOSXLibraryDL extends org.lwjgl.system.macosx.MacOSXLibrary {

    // ========== МЕТОДЫ ==========

    public MacOSXLibraryDL(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.macosx.MacOSXLibraryDL.loadLibrary, org.lwjgl.system.macosx.MacOSXLibraryDL.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MacOSXLibraryDL(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.macosx.MacOSXLibrary.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long loadLibrary(java.lang.String arg0) {
        // Байткод инструкций: 87
        // Строковые константы: "Failed to dynamically load lib...", "(error = ", ")"
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackPush, org.lwjgl.system.MemoryStack.ASCII, org.lwjgl.system.macosx.DynamicLinkLoader.dlopen, org.lwjgl.system.MemoryStack.close, java.lang.Throwable.addSuppressed и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getFunctionAddress(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.macosx.MacOSXLibraryDL.address, org.lwjgl.system.macosx.DynamicLinkLoader.dlsym
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void free() {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.macosx.MacOSXLibraryDL.address, org.lwjgl.system.macosx.DynamicLinkLoader.dlclose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
