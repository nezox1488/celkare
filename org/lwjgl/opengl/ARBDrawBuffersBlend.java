package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/ARBDrawBuffersBlend.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ARBDrawBuffersBlend {

    // ========== МЕТОДЫ ==========

    protected ARBDrawBuffersBlend() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBlendEquationiARB, org.lwjgl.opengl.GLCapabilities.glBlendEquationSeparateiARB, org.lwjgl.opengl.GLCapabilities.glBlendFunciARB, org.lwjgl.opengl.GLCapabilities.glBlendFuncSeparateiARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glBlendEquationiARB(int arg0, int arg1);

    public static native void glBlendEquationSeparateiARB(int arg0, int arg1, int arg2);

    public static native void glBlendFunciARB(int arg0, int arg1, int arg2);

    public static native void glBlendFuncSeparateiARB(int arg0, int arg1, int arg2, int arg3, int arg4);

}
