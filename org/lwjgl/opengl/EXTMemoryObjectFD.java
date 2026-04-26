package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/EXTMemoryObjectFD.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EXTMemoryObjectFD {

    // ========== ПОЛЯ ==========
    public static final int GL_HANDLE_TYPE_OPAQUE_FD_EXT = 38278;

    // ========== МЕТОДЫ ==========

    protected EXTMemoryObjectFD() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glImportMemoryFdEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glImportMemoryFdEXT(int arg0, long arg1, int arg2, int arg3);

}
