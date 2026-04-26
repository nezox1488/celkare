package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/NVClipSpaceWScaling.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class NVClipSpaceWScaling {

    // ========== ПОЛЯ ==========
    public static final int GL_VIEWPORT_POSITION_W_SCALE_NV = 37756;
    public static final int GL_VIEWPORT_POSITION_W_SCALE_X_COEFF = 37757;
    public static final int GL_VIEWPORT_POSITION_W_SCALE_Y_COEFF = 37758;

    // ========== МЕТОДЫ ==========

    protected NVClipSpaceWScaling() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glViewportPositionWScaleNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glViewportPositionWScaleNV(int arg0, float arg1, float arg2);

}
