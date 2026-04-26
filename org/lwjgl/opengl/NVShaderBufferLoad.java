package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/NVShaderBufferLoad.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class NVShaderBufferLoad {

    // ========== ПОЛЯ ==========
    public static final int GL_BUFFER_GPU_ADDRESS_NV = 36637;
    public static final int GL_GPU_ADDRESS_NV = 36660;
    public static final int GL_MAX_SHADER_BUFFER_ADDRESS_NV = 36661;

    // ========== МЕТОДЫ ==========

    protected NVShaderBufferLoad() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions и другие...
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMakeBufferResidentNV, org.lwjgl.opengl.GLCapabilities.glMakeBufferNonResidentNV, org.lwjgl.opengl.GLCapabilities.glIsBufferResidentNV, org.lwjgl.opengl.GLCapabilities.glMakeNamedBufferResidentNV, org.lwjgl.opengl.GLCapabilities.glMakeNamedBufferNonResidentNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glMakeBufferResidentNV(int arg0, int arg1);

    public static native void glMakeBufferNonResidentNV(int arg0);

    public static native boolean glIsBufferResidentNV(int arg0);

    public static native void glMakeNamedBufferResidentNV(int arg0, int arg1);

    public static native void glMakeNamedBufferNonResidentNV(int arg0);

    public static native boolean glIsNamedBufferResidentNV(int arg0);

    public static native void nglGetBufferParameterui64vNV(int arg0, int arg1, long arg2);

    public static void glGetBufferParameterui64vNV(int arg0, int arg1, java.nio.LongBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVShaderBufferLoad.nglGetBufferParameterui64vNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long glGetBufferParameterui64NV(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVShaderBufferLoad.nglGetBufferParameterui64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native void nglGetNamedBufferParameterui64vNV(int arg0, int arg1, long arg2);

    public static void glGetNamedBufferParameterui64vNV(int arg0, int arg1, java.nio.LongBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVShaderBufferLoad.nglGetNamedBufferParameterui64vNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long glGetNamedBufferParameterui64NV(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVShaderBufferLoad.nglGetNamedBufferParameterui64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native void nglGetIntegerui64vNV(int arg0, long arg1);

    public static void glGetIntegerui64vNV(int arg0, java.nio.LongBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVShaderBufferLoad.nglGetIntegerui64vNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long glGetIntegerui64NV(int arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVShaderBufferLoad.nglGetIntegerui64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native void glUniformui64NV(int arg0, long arg1);

    public static native void nglUniformui64vNV(int arg0, int arg1, long arg2);

    public static void glUniformui64vNV(int arg0, java.nio.LongBuffer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVShaderBufferLoad.nglUniformui64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetUniformui64vNV(int arg0, int arg1, long arg2);

    public static void glGetUniformui64vNV(int arg0, int arg1, java.nio.LongBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVShaderBufferLoad.nglGetUniformui64vNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long glGetUniformui64NV(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVShaderBufferLoad.nglGetUniformui64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native void glProgramUniformui64NV(int arg0, int arg1, long arg2);

    public static native void nglProgramUniformui64vNV(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniformui64vNV(int arg0, int arg1, java.nio.LongBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVShaderBufferLoad.nglProgramUniformui64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetBufferParameterui64vNV(int arg0, int arg1, long[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetBufferParameterui64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedBufferParameterui64vNV(int arg0, int arg1, long[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedBufferParameterui64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetIntegerui64vNV(int arg0, long[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetIntegerui64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniformui64vNV(int arg0, long[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glUniformui64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetUniformui64vNV(int arg0, int arg1, long[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetUniformui64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformui64vNV(int arg0, int arg1, long[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformui64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
