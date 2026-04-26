package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/KHRParallelShaderCompile.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class KHRParallelShaderCompile {

    // ========== ПОЛЯ ==========
    public static final int GL_MAX_SHADER_COMPILER_THREADS_KHR = 37296;
    public static final int GL_COMPLETION_STATUS_KHR = 37297;

    // ========== МЕТОДЫ ==========

    protected KHRParallelShaderCompile() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMaxShaderCompilerThreadsKHR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glMaxShaderCompilerThreadsKHR(int arg0);

}
