package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/NVXConditionalRender.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class NVXConditionalRender {

    // ========== МЕТОДЫ ==========

    protected NVXConditionalRender() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBeginConditionalRenderNVX, org.lwjgl.opengl.GLCapabilities.glEndConditionalRenderNVX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glBeginConditionalRenderNVX(int arg0);

    public static native void glEndConditionalRenderNVX();

}
