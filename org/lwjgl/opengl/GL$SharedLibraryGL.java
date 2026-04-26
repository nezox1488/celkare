package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/GL$SharedLibraryGL.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class GL$SharedLibraryGL extends org.lwjgl.system.SharedLibrary$Delegate {

    // ========== МЕТОДЫ ==========

    GL$SharedLibraryGL(org.lwjgl.system.SharedLibrary arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.SharedLibrary$Delegate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract long getExtensionAddress(long arg0);

    public long getFunctionAddress(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 33
        // Строковые константы: "Failed to locate address for G..."
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL$SharedLibraryGL.getExtensionAddress, org.lwjgl.system.SharedLibrary.getFunctionAddress, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: org.lwjgl.opengl.GL$SharedLibraryGL.library, org.lwjgl.system.Checks.DEBUG_FUNCTIONS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
