package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/EXTPolygonOffsetClamp.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EXTPolygonOffsetClamp {

    // ========== ПОЛЯ ==========
    public static final int GL_POLYGON_OFFSET_CLAMP_EXT = 36379;

    // ========== МЕТОДЫ ==========

    protected EXTPolygonOffsetClamp() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glPolygonOffsetClampEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glPolygonOffsetClampEXT(float arg0, float arg1, float arg2);

}
