package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/ARBES2Compatibility.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ARBES2Compatibility {

    // ========== ПОЛЯ ==========
    public static final int GL_SHADER_COMPILER = 36346;
    public static final int GL_SHADER_BINARY_FORMATS = 36344;
    public static final int GL_NUM_SHADER_BINARY_FORMATS = 36345;
    public static final int GL_MAX_VERTEX_UNIFORM_VECTORS = 36347;
    public static final int GL_MAX_VARYING_VECTORS = 36348;
    public static final int GL_MAX_FRAGMENT_UNIFORM_VECTORS = 36349;
    public static final int GL_IMPLEMENTATION_COLOR_READ_TYPE = 35738;
    public static final int GL_IMPLEMENTATION_COLOR_READ_FORMAT = 35739;
    public static final int GL_FIXED = 5132;
    public static final int GL_LOW_FLOAT = 36336;
    public static final int GL_MEDIUM_FLOAT = 36337;
    public static final int GL_HIGH_FLOAT = 36338;
    public static final int GL_LOW_INT = 36339;
    public static final int GL_MEDIUM_INT = 36340;
    public static final int GL_HIGH_INT = 36341;
    public static final int GL_RGB565 = 36194;

    // ========== МЕТОДЫ ==========

    protected ARBES2Compatibility() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glReleaseShaderCompiler, org.lwjgl.opengl.GLCapabilities.glShaderBinary, org.lwjgl.opengl.GLCapabilities.glGetShaderPrecisionFormat, org.lwjgl.opengl.GLCapabilities.glDepthRangef, org.lwjgl.opengl.GLCapabilities.glClearDepthf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void glReleaseShaderCompiler() {
        // Байткод инструкций: 2
        // Вызовы методов: org.lwjgl.opengl.GL41C.glReleaseShaderCompiler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglShaderBinary(int arg0, long arg1, int arg2, long arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GL41C.nglShaderBinary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glShaderBinary(java.nio.IntBuffer arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL41C.glShaderBinary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglGetShaderPrecisionFormat(int arg0, int arg1, long arg2, long arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL41C.nglGetShaderPrecisionFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetShaderPrecisionFormat(int arg0, int arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL41C.glGetShaderPrecisionFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetShaderPrecisionFormat(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL41C.glGetShaderPrecisionFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void glDepthRangef(float arg0, float arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL41C.glDepthRangef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearDepthf(float arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.opengl.GL41C.glClearDepthf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glShaderBinary(int[] arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL41C.glShaderBinary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetShaderPrecisionFormat(int arg0, int arg1, int[] arg2, int[] arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL41C.glGetShaderPrecisionFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
