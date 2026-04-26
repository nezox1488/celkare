package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/AMDDrawBuffersBlend.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class AMDDrawBuffersBlend {

    // ========== МЕТОДЫ ==========

    protected AMDDrawBuffersBlend() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBlendFuncIndexedAMD, org.lwjgl.opengl.GLCapabilities.glBlendFuncSeparateIndexedAMD, org.lwjgl.opengl.GLCapabilities.glBlendEquationIndexedAMD, org.lwjgl.opengl.GLCapabilities.glBlendEquationSeparateIndexedAMD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glBlendFuncIndexedAMD(int arg0, int arg1, int arg2);

    public static native void glBlendFuncSeparateIndexedAMD(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void glBlendEquationIndexedAMD(int arg0, int arg1);

    public static native void glBlendEquationSeparateIndexedAMD(int arg0, int arg1, int arg2);

}
