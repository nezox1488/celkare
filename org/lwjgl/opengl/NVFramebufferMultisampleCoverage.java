package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/NVFramebufferMultisampleCoverage.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class NVFramebufferMultisampleCoverage {

    // ========== ПОЛЯ ==========
    public static final int GL_RENDERBUFFER_COVERAGE_SAMPLES_NV = 36011;
    public static final int GL_RENDERBUFFER_COLOR_SAMPLES_NV = 36368;
    public static final int GL_MAX_MULTISAMPLE_COVERAGE_MODES_NV = 36369;
    public static final int GL_MULTISAMPLE_COVERAGE_MODES_NV = 36370;

    // ========== МЕТОДЫ ==========

    protected NVFramebufferMultisampleCoverage() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glRenderbufferStorageMultisampleCoverageNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glRenderbufferStorageMultisampleCoverageNV(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5);

}
