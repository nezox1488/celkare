package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/GL41C.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class GL41C extends org.lwjgl.opengl.GL40C {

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
    public static final int GL_PROGRAM_BINARY_RETRIEVABLE_HINT = 33367;
    public static final int GL_PROGRAM_BINARY_LENGTH = 34625;
    public static final int GL_NUM_PROGRAM_BINARY_FORMATS = 34814;
    public static final int GL_PROGRAM_BINARY_FORMATS = 34815;
    public static final int GL_VERTEX_SHADER_BIT = 1;
    public static final int GL_FRAGMENT_SHADER_BIT = 2;
    public static final int GL_GEOMETRY_SHADER_BIT = 4;
    public static final int GL_TESS_CONTROL_SHADER_BIT = 8;
    public static final int GL_TESS_EVALUATION_SHADER_BIT = 16;
    public static final int GL_ALL_SHADER_BITS = -1;
    public static final int GL_PROGRAM_SEPARABLE = 33368;
    public static final int GL_ACTIVE_PROGRAM = 33369;
    public static final int GL_PROGRAM_PIPELINE_BINDING = 33370;
    public static final int GL_MAX_VIEWPORTS = 33371;
    public static final int GL_VIEWPORT_SUBPIXEL_BITS = 33372;
    public static final int GL_VIEWPORT_BOUNDS_RANGE = 33373;
    public static final int GL_LAYER_PROVOKING_VERTEX = 33374;
    public static final int GL_VIEWPORT_INDEX_PROVOKING_VERTEX = 33375;
    public static final int GL_UNDEFINED_VERTEX = 33376;

    // ========== МЕТОДЫ ==========

    protected GL41C() {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL40C.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glReleaseShaderCompiler();

    public static native void nglShaderBinary(int arg0, long arg1, int arg2, long arg3, int arg4);

    public static void glShaderBinary(java.nio.IntBuffer arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.opengl.GL41C.nglShaderBinary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetShaderPrecisionFormat(int arg0, int arg1, long arg2, long arg3);

    public static void glGetShaderPrecisionFormat(int arg0, int arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglGetShaderPrecisionFormat
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetShaderPrecisionFormat(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 41
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void glDepthRangef(float arg0, float arg1);

    public static native void glClearDepthf(float arg0);

    public static native void nglGetProgramBinary(int arg0, int arg1, long arg2, long arg3, long arg4);

    public static void glGetProgramBinary(int arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.Checks.check, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramBinary(int arg0, int arg1, long arg2, int arg3);

    public static void glProgramBinary(int arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.opengl.GL41C.nglProgramBinary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glProgramParameteri(int arg0, int arg1, int arg2);

    public static native void glUseProgramStages(int arg0, int arg1, int arg2);

    public static native void glActiveShaderProgram(int arg0, int arg1);

    public static native int nglCreateShaderProgramv(int arg0, int arg1, long arg2);

    public static int glCreateShaderProgramv(int arg0, org.lwjgl.PointerBuffer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.PointerBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglCreateShaderProgramv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int glCreateShaderProgramv(int arg0, java.lang.CharSequence[] arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.APIUtil.apiArray, org.lwjgl.opengl.GL41C.nglCreateShaderProgramv, org.lwjgl.system.APIUtil.apiArrayFree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int glCreateShaderProgramv(int arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.APIUtil.apiArray, org.lwjgl.opengl.GL41C.nglCreateShaderProgramv, org.lwjgl.system.APIUtil.apiArrayFree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void glBindProgramPipeline(int arg0);

    public static native void nglDeleteProgramPipelines(int arg0, long arg1);

    public static void glDeleteProgramPipelines(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglDeleteProgramPipelines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDeleteProgramPipelines(int arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglDeleteProgramPipelines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGenProgramPipelines(int arg0, long arg1);

    public static void glGenProgramPipelines(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglGenProgramPipelines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGenProgramPipelines() {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglGenProgramPipelines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native boolean glIsProgramPipeline(int arg0);

    public static native void nglGetProgramPipelineiv(int arg0, int arg1, long arg2);

    public static void glGetProgramPipelineiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglGetProgramPipelineiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetProgramPipelinei(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglGetProgramPipelineiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void glProgramUniform1i(int arg0, int arg1, int arg2);

    public static native void glProgramUniform2i(int arg0, int arg1, int arg2, int arg3);

    public static native void glProgramUniform3i(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void glProgramUniform4i(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5);

    public static native void glProgramUniform1ui(int arg0, int arg1, int arg2);

    public static native void glProgramUniform2ui(int arg0, int arg1, int arg2, int arg3);

    public static native void glProgramUniform3ui(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void glProgramUniform4ui(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5);

    public static native void glProgramUniform1f(int arg0, int arg1, float arg2);

    public static native void glProgramUniform2f(int arg0, int arg1, float arg2, float arg3);

    public static native void glProgramUniform3f(int arg0, int arg1, float arg2, float arg3, float arg4);

    public static native void glProgramUniform4f(int arg0, int arg1, float arg2, float arg3, float arg4, float arg5);

    public static native void glProgramUniform1d(int arg0, int arg1, double arg2);

    public static native void glProgramUniform2d(int arg0, int arg1, double arg2, double arg3);

    public static native void glProgramUniform3d(int arg0, int arg1, double arg2, double arg3, double arg4);

    public static native void glProgramUniform4d(int arg0, int arg1, double arg2, double arg3, double arg4, double arg5);

    public static native void nglProgramUniform1iv(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform1iv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniform1iv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform2iv(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform2iv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniform2iv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform3iv(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform3iv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniform3iv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform4iv(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform4iv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniform4iv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform1uiv(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform1uiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniform1uiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform2uiv(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform2uiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniform2uiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform3uiv(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform3uiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniform3uiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform4uiv(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform4uiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniform4uiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform1fv(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform1fv(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniform1fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform2fv(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform2fv(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniform2fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform3fv(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform3fv(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniform3fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform4fv(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform4fv(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniform4fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform1dv(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform1dv(int arg0, int arg1, java.nio.DoubleBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniform1dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform2dv(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform2dv(int arg0, int arg1, java.nio.DoubleBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniform2dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform3dv(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform3dv(int arg0, int arg1, java.nio.DoubleBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniform3dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform4dv(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform4dv(int arg0, int arg1, java.nio.DoubleBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniform4dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix2fv(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix2fv(int arg0, int arg1, boolean arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniformMatrix2fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix3fv(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix3fv(int arg0, int arg1, boolean arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniformMatrix3fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix4fv(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix4fv(int arg0, int arg1, boolean arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniformMatrix4fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix2dv(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix2dv(int arg0, int arg1, boolean arg2, java.nio.DoubleBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniformMatrix2dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix3dv(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix3dv(int arg0, int arg1, boolean arg2, java.nio.DoubleBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniformMatrix3dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix4dv(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix4dv(int arg0, int arg1, boolean arg2, java.nio.DoubleBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniformMatrix4dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix2x3fv(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix2x3fv(int arg0, int arg1, boolean arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniformMatrix2x3fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix3x2fv(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix3x2fv(int arg0, int arg1, boolean arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniformMatrix3x2fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix2x4fv(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix2x4fv(int arg0, int arg1, boolean arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniformMatrix2x4fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix4x2fv(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix4x2fv(int arg0, int arg1, boolean arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniformMatrix4x2fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix3x4fv(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix3x4fv(int arg0, int arg1, boolean arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniformMatrix3x4fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix4x3fv(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix4x3fv(int arg0, int arg1, boolean arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniformMatrix4x3fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix2x3dv(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix2x3dv(int arg0, int arg1, boolean arg2, java.nio.DoubleBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniformMatrix2x3dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix3x2dv(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix3x2dv(int arg0, int arg1, boolean arg2, java.nio.DoubleBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniformMatrix3x2dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix2x4dv(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix2x4dv(int arg0, int arg1, boolean arg2, java.nio.DoubleBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniformMatrix2x4dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix4x2dv(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix4x2dv(int arg0, int arg1, boolean arg2, java.nio.DoubleBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniformMatrix4x2dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix3x4dv(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix3x4dv(int arg0, int arg1, boolean arg2, java.nio.DoubleBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniformMatrix3x4dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix4x3dv(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix4x3dv(int arg0, int arg1, boolean arg2, java.nio.DoubleBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglProgramUniformMatrix4x3dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glValidateProgramPipeline(int arg0);

    public static native void nglGetProgramPipelineInfoLog(int arg0, int arg1, long arg2, long arg3);

    public static void glGetProgramPipelineInfoLog(int arg0, java.nio.IntBuffer arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglGetProgramPipelineInfoLog
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String glGetProgramPipelineInfoLog(int arg0, int arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryUtil.memAlloc, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryUtil.memAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String glGetProgramPipelineInfoLog(int arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 35716
        // Вызовы методов: org.lwjgl.opengl.GL41C.glGetProgramPipelinei, org.lwjgl.opengl.GL41C.glGetProgramPipelineInfoLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void glVertexAttribL1d(int arg0, double arg1);

    public static native void glVertexAttribL2d(int arg0, double arg1, double arg2);

    public static native void glVertexAttribL3d(int arg0, double arg1, double arg2, double arg3);

    public static native void glVertexAttribL4d(int arg0, double arg1, double arg2, double arg3, double arg4);

    public static native void nglVertexAttribL1dv(int arg0, long arg1);

    public static void glVertexAttribL1dv(int arg0, java.nio.DoubleBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglVertexAttribL1dv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglVertexAttribL2dv(int arg0, long arg1);

    public static void glVertexAttribL2dv(int arg0, java.nio.DoubleBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglVertexAttribL2dv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglVertexAttribL3dv(int arg0, long arg1);

    public static void glVertexAttribL3dv(int arg0, java.nio.DoubleBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglVertexAttribL3dv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglVertexAttribL4dv(int arg0, long arg1);

    public static void glVertexAttribL4dv(int arg0, java.nio.DoubleBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglVertexAttribL4dv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglVertexAttribLPointer(int arg0, int arg1, int arg2, int arg3, long arg4);

    public static void glVertexAttribLPointer(int arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglVertexAttribLPointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribLPointer(int arg0, int arg1, int arg2, int arg3, long arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GL41C.nglVertexAttribLPointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribLPointer(int arg0, int arg1, int arg2, java.nio.DoubleBuffer arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglVertexAttribLPointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetVertexAttribLdv(int arg0, int arg1, long arg2);

    public static void glGetVertexAttribLdv(int arg0, int arg1, java.nio.DoubleBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglGetVertexAttribLdv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglViewportArrayv(int arg0, int arg1, long arg2);

    public static void glViewportArrayv(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglViewportArrayv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glViewportIndexedf(int arg0, float arg1, float arg2, float arg3, float arg4);

    public static native void nglViewportIndexedfv(int arg0, long arg1);

    public static void glViewportIndexedfv(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglViewportIndexedfv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglScissorArrayv(int arg0, int arg1, long arg2);

    public static void glScissorArrayv(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglScissorArrayv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glScissorIndexed(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void nglScissorIndexedv(int arg0, long arg1);

    public static void glScissorIndexedv(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglScissorIndexedv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglDepthRangeArrayv(int arg0, int arg1, long arg2);

    public static void glDepthRangeArrayv(int arg0, java.nio.DoubleBuffer arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglDepthRangeArrayv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glDepthRangeIndexed(int arg0, double arg1, double arg2);

    public static native void nglGetFloati_v(int arg0, int arg1, long arg2);

    public static void glGetFloati_v(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglGetFloati_v
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float glGetFloati(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglGetFloati_v
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static native void nglGetDoublei_v(int arg0, int arg1, long arg2);

    public static void glGetDoublei_v(int arg0, int arg1, java.nio.DoubleBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglGetDoublei_v
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static double glGetDoublei(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocDouble, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL41C.nglGetDoublei_v
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static void glShaderBinary(int[] arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glShaderBinary, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetShaderPrecisionFormat(int arg0, int arg1, int[] arg2, int[] arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetShaderPrecisionFormat, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetProgramBinary(int arg0, int[] arg1, int[] arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkSafe, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetProgramBinary, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDeleteProgramPipelines(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glDeleteProgramPipelines, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGenProgramPipelines(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGenProgramPipelines, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetProgramPipelineiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetProgramPipelineiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform1iv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform1iv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform2iv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform2iv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform3iv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform3iv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform4iv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform4iv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform1uiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform1uiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform2uiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform2uiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform3uiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform3uiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform4uiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform4uiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform1fv(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform1fv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform2fv(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform2fv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform3fv(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform3fv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform4fv(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform4fv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform1dv(int arg0, int arg1, double[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform1dv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform2dv(int arg0, int arg1, double[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform2dv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform3dv(int arg0, int arg1, double[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform3dv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform4dv(int arg0, int arg1, double[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform4dv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix2fv(int arg0, int arg1, boolean arg2, float[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix2fv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix3fv(int arg0, int arg1, boolean arg2, float[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix3fv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix4fv(int arg0, int arg1, boolean arg2, float[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix4fv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix2dv(int arg0, int arg1, boolean arg2, double[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix2dv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix3dv(int arg0, int arg1, boolean arg2, double[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix3dv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix4dv(int arg0, int arg1, boolean arg2, double[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix4dv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix2x3fv(int arg0, int arg1, boolean arg2, float[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix2x3fv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix3x2fv(int arg0, int arg1, boolean arg2, float[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix3x2fv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix2x4fv(int arg0, int arg1, boolean arg2, float[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix2x4fv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix4x2fv(int arg0, int arg1, boolean arg2, float[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix4x2fv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix3x4fv(int arg0, int arg1, boolean arg2, float[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix3x4fv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix4x3fv(int arg0, int arg1, boolean arg2, float[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix4x3fv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix2x3dv(int arg0, int arg1, boolean arg2, double[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix2x3dv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix3x2dv(int arg0, int arg1, boolean arg2, double[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix3x2dv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix2x4dv(int arg0, int arg1, boolean arg2, double[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix2x4dv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix4x2dv(int arg0, int arg1, boolean arg2, double[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix4x2dv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix3x4dv(int arg0, int arg1, boolean arg2, double[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix3x4dv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix4x3dv(int arg0, int arg1, boolean arg2, double[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix4x3dv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetProgramPipelineInfoLog(int arg0, int[] arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkSafe, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetProgramPipelineInfoLog, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribL1dv(int arg0, double[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glVertexAttribL1dv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribL2dv(int arg0, double[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glVertexAttribL2dv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribL3dv(int arg0, double[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glVertexAttribL3dv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribL4dv(int arg0, double[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glVertexAttribL4dv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetVertexAttribLdv(int arg0, int arg1, double[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetVertexAttribLdv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glViewportArrayv(int arg0, float[] arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glViewportArrayv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glViewportIndexedfv(int arg0, float[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glViewportIndexedfv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glScissorArrayv(int arg0, int[] arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glScissorArrayv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glScissorIndexedv(int arg0, int[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glScissorIndexedv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDepthRangeArrayv(int arg0, double[] arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glDepthRangeArrayv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetFloati_v(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetFloati_v, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetDoublei_v(int arg0, int arg1, double[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetDoublei_v, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
