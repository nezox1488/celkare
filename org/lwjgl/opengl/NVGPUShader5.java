package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/NVGPUShader5.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class NVGPUShader5 {

    // ========== ПОЛЯ ==========
    public static final int GL_INT64_NV = 5134;
    public static final int GL_UNSIGNED_INT64_NV = 5135;
    public static final int GL_INT8_NV = 36832;
    public static final int GL_INT8_VEC2_NV = 36833;
    public static final int GL_INT8_VEC3_NV = 36834;
    public static final int GL_INT8_VEC4_NV = 36835;
    public static final int GL_INT16_NV = 36836;
    public static final int GL_INT16_VEC2_NV = 36837;
    public static final int GL_INT16_VEC3_NV = 36838;
    public static final int GL_INT16_VEC4_NV = 36839;
    public static final int GL_INT64_VEC2_NV = 36841;
    public static final int GL_INT64_VEC3_NV = 36842;
    public static final int GL_INT64_VEC4_NV = 36843;
    public static final int GL_UNSIGNED_INT8_NV = 36844;
    public static final int GL_UNSIGNED_INT8_VEC2_NV = 36845;
    public static final int GL_UNSIGNED_INT8_VEC3_NV = 36846;
    public static final int GL_UNSIGNED_INT8_VEC4_NV = 36847;
    public static final int GL_UNSIGNED_INT16_NV = 36848;
    public static final int GL_UNSIGNED_INT16_VEC2_NV = 36849;
    public static final int GL_UNSIGNED_INT16_VEC3_NV = 36850;
    public static final int GL_UNSIGNED_INT16_VEC4_NV = 36851;
    public static final int GL_UNSIGNED_INT64_VEC2_NV = 36853;
    public static final int GL_UNSIGNED_INT64_VEC3_NV = 36854;
    public static final int GL_UNSIGNED_INT64_VEC4_NV = 36855;
    public static final int GL_FLOAT16_NV = 36856;
    public static final int GL_FLOAT16_VEC2_NV = 36857;
    public static final int GL_FLOAT16_VEC3_NV = 36858;
    public static final int GL_FLOAT16_VEC4_NV = 36859;

    // ========== МЕТОДЫ ==========

    protected NVGPUShader5() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0, java.util.Set arg1) {
        // Байткод инструкций: 302
        // Строковые константы: "GL_EXT_direct_state_access", "GL_EXT_direct_state_access", "GL_EXT_direct_state_access" и еще 13
        // Числовые константы: -1, -1, -1, -1, -1 и еще 11
        // Вызовы методов: java.util.Set.contains, org.lwjgl.system.Checks.checkFunctions и другие...
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glUniform1i64NV, org.lwjgl.opengl.GLCapabilities.glUniform2i64NV, org.lwjgl.opengl.GLCapabilities.glUniform3i64NV, org.lwjgl.opengl.GLCapabilities.glUniform4i64NV, org.lwjgl.opengl.GLCapabilities.glUniform1i64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glUniform1i64NV(int arg0, long arg1);

    public static native void glUniform2i64NV(int arg0, long arg1, long arg2);

    public static native void glUniform3i64NV(int arg0, long arg1, long arg2, long arg3);

    public static native void glUniform4i64NV(int arg0, long arg1, long arg2, long arg3, long arg4);

    public static native void nglUniform1i64vNV(int arg0, int arg1, long arg2);

    public static void glUniform1i64vNV(int arg0, java.nio.LongBuffer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUShader5.nglUniform1i64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglUniform2i64vNV(int arg0, int arg1, long arg2);

    public static void glUniform2i64vNV(int arg0, java.nio.LongBuffer arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUShader5.nglUniform2i64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglUniform3i64vNV(int arg0, int arg1, long arg2);

    public static void glUniform3i64vNV(int arg0, java.nio.LongBuffer arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUShader5.nglUniform3i64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglUniform4i64vNV(int arg0, int arg1, long arg2);

    public static void glUniform4i64vNV(int arg0, java.nio.LongBuffer arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUShader5.nglUniform4i64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glUniform1ui64NV(int arg0, long arg1);

    public static native void glUniform2ui64NV(int arg0, long arg1, long arg2);

    public static native void glUniform3ui64NV(int arg0, long arg1, long arg2, long arg3);

    public static native void glUniform4ui64NV(int arg0, long arg1, long arg2, long arg3, long arg4);

    public static native void nglUniform1ui64vNV(int arg0, int arg1, long arg2);

    public static void glUniform1ui64vNV(int arg0, java.nio.LongBuffer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUShader5.nglUniform1ui64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglUniform2ui64vNV(int arg0, int arg1, long arg2);

    public static void glUniform2ui64vNV(int arg0, java.nio.LongBuffer arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUShader5.nglUniform2ui64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglUniform3ui64vNV(int arg0, int arg1, long arg2);

    public static void glUniform3ui64vNV(int arg0, java.nio.LongBuffer arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUShader5.nglUniform3ui64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglUniform4ui64vNV(int arg0, int arg1, long arg2);

    public static void glUniform4ui64vNV(int arg0, java.nio.LongBuffer arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUShader5.nglUniform4ui64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetUniformi64vNV(int arg0, int arg1, long arg2);

    public static void glGetUniformi64vNV(int arg0, int arg1, java.nio.LongBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUShader5.nglGetUniformi64vNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long glGetUniformi64NV(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUShader5.nglGetUniformi64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void nglGetUniformui64vNV(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.NVShaderBufferLoad.nglGetUniformui64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetUniformui64vNV(int arg0, int arg1, java.nio.LongBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.NVShaderBufferLoad.glGetUniformui64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long glGetUniformui64NV(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.NVShaderBufferLoad.glGetUniformui64NV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native void glProgramUniform1i64NV(int arg0, int arg1, long arg2);

    public static native void glProgramUniform2i64NV(int arg0, int arg1, long arg2, long arg3);

    public static native void glProgramUniform3i64NV(int arg0, int arg1, long arg2, long arg3, long arg4);

    public static native void glProgramUniform4i64NV(int arg0, int arg1, long arg2, long arg3, long arg4, long arg5);

    public static native void nglProgramUniform1i64vNV(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform1i64vNV(int arg0, int arg1, java.nio.LongBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUShader5.nglProgramUniform1i64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform2i64vNV(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform2i64vNV(int arg0, int arg1, java.nio.LongBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUShader5.nglProgramUniform2i64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform3i64vNV(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform3i64vNV(int arg0, int arg1, java.nio.LongBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUShader5.nglProgramUniform3i64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform4i64vNV(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform4i64vNV(int arg0, int arg1, java.nio.LongBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUShader5.nglProgramUniform4i64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glProgramUniform1ui64NV(int arg0, int arg1, long arg2);

    public static native void glProgramUniform2ui64NV(int arg0, int arg1, long arg2, long arg3);

    public static native void glProgramUniform3ui64NV(int arg0, int arg1, long arg2, long arg3, long arg4);

    public static native void glProgramUniform4ui64NV(int arg0, int arg1, long arg2, long arg3, long arg4, long arg5);

    public static native void nglProgramUniform1ui64vNV(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform1ui64vNV(int arg0, int arg1, java.nio.LongBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUShader5.nglProgramUniform1ui64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform2ui64vNV(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform2ui64vNV(int arg0, int arg1, java.nio.LongBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUShader5.nglProgramUniform2ui64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform3ui64vNV(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform3ui64vNV(int arg0, int arg1, java.nio.LongBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUShader5.nglProgramUniform3ui64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform4ui64vNV(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform4ui64vNV(int arg0, int arg1, java.nio.LongBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUShader5.nglProgramUniform4ui64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform1i64vNV(int arg0, long[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glUniform1i64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform2i64vNV(int arg0, long[] arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glUniform2i64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform3i64vNV(int arg0, long[] arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glUniform3i64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform4i64vNV(int arg0, long[] arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glUniform4i64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform1ui64vNV(int arg0, long[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glUniform1ui64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform2ui64vNV(int arg0, long[] arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glUniform2ui64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform3ui64vNV(int arg0, long[] arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glUniform3ui64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform4ui64vNV(int arg0, long[] arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glUniform4ui64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetUniformi64vNV(int arg0, int arg1, long[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetUniformi64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetUniformui64vNV(int arg0, int arg1, long[] arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.NVShaderBufferLoad.glGetUniformui64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform1i64vNV(int arg0, int arg1, long[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform1i64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform2i64vNV(int arg0, int arg1, long[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform2i64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform3i64vNV(int arg0, int arg1, long[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform3i64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform4i64vNV(int arg0, int arg1, long[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform4i64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform1ui64vNV(int arg0, int arg1, long[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform1ui64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform2ui64vNV(int arg0, int arg1, long[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform2ui64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform3ui64vNV(int arg0, int arg1, long[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform3ui64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform4ui64vNV(int arg0, int arg1, long[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform4ui64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
