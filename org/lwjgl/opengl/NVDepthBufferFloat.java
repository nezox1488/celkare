package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/NVDepthBufferFloat.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class NVDepthBufferFloat {

    // ========== ПОЛЯ ==========
    public static final int GL_DEPTH_COMPONENT32F_NV = 36267;
    public static final int GL_DEPTH32F_STENCIL8_NV = 36268;
    public static final int GL_FLOAT_32_UNSIGNED_INT_24_8_REV_NV = 36269;
    public static final int GL_DEPTH_BUFFER_FLOAT_MODE_NV = 36271;

    // ========== МЕТОДЫ ==========

    protected NVDepthBufferFloat() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glDepthRangedNV, org.lwjgl.opengl.GLCapabilities.glClearDepthdNV, org.lwjgl.opengl.GLCapabilities.glDepthBoundsdNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glDepthRangedNV(double arg0, double arg1);

    public static native void glClearDepthdNV(double arg0);

    public static native void glDepthBoundsdNV(double arg0, double arg1);

}
