package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/NVPrimitiveRestart.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class NVPrimitiveRestart {

    // ========== ПОЛЯ ==========
    public static final int GL_PRIMITIVE_RESTART_NV = 34136;
    public static final int GL_PRIMITIVE_RESTART_INDEX_NV = 34137;

    // ========== МЕТОДЫ ==========

    protected NVPrimitiveRestart() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glPrimitiveRestartNV, org.lwjgl.opengl.GLCapabilities.glPrimitiveRestartIndexNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glPrimitiveRestartNV();

    public static native void glPrimitiveRestartIndexNV(int arg0);

}
