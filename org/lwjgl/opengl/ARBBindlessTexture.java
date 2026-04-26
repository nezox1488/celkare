package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/ARBBindlessTexture.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ARBBindlessTexture {

    // ========== ПОЛЯ ==========
    public static final int GL_UNSIGNED_INT64_ARB = 5135;

    // ========== МЕТОДЫ ==========

    protected ARBBindlessTexture() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 84
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions и другие...
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureHandleARB, org.lwjgl.opengl.GLCapabilities.glGetTextureSamplerHandleARB, org.lwjgl.opengl.GLCapabilities.glMakeTextureHandleResidentARB, org.lwjgl.opengl.GLCapabilities.glMakeTextureHandleNonResidentARB, org.lwjgl.opengl.GLCapabilities.glGetImageHandleARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native long glGetTextureHandleARB(int arg0);

    public static native long glGetTextureSamplerHandleARB(int arg0, int arg1);

    public static native void glMakeTextureHandleResidentARB(long arg0);

    public static native void glMakeTextureHandleNonResidentARB(long arg0);

    public static native long glGetImageHandleARB(int arg0, int arg1, boolean arg2, int arg3, int arg4);

    public static native void glMakeImageHandleResidentARB(long arg0, int arg1);

    public static native void glMakeImageHandleNonResidentARB(long arg0);

    public static native void glUniformHandleui64ARB(int arg0, long arg1);

    public static native void nglUniformHandleui64vARB(int arg0, int arg1, long arg2);

    public static void glUniformHandleui64vARB(int arg0, java.nio.LongBuffer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBBindlessTexture.nglUniformHandleui64vARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glProgramUniformHandleui64ARB(int arg0, int arg1, long arg2);

    public static native void nglProgramUniformHandleui64vARB(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniformHandleui64vARB(int arg0, int arg1, java.nio.LongBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBBindlessTexture.nglProgramUniformHandleui64vARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native boolean glIsTextureHandleResidentARB(long arg0);

    public static native boolean glIsImageHandleResidentARB(long arg0);

    public static native void glVertexAttribL1ui64ARB(int arg0, long arg1);

    public static native void nglVertexAttribL1ui64vARB(int arg0, long arg1);

    public static void glVertexAttribL1ui64vARB(int arg0, java.nio.LongBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBBindlessTexture.nglVertexAttribL1ui64vARB
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetVertexAttribLui64vARB(int arg0, int arg1, long arg2);

    public static void glGetVertexAttribLui64vARB(int arg0, int arg1, java.nio.LongBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBBindlessTexture.nglGetVertexAttribLui64vARB
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long glGetVertexAttribLui64ARB(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBBindlessTexture.nglGetVertexAttribLui64vARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void glUniformHandleui64vARB(int arg0, long[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glUniformHandleui64vARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformHandleui64vARB(int arg0, int arg1, long[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformHandleui64vARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribL1ui64vARB(int arg0, long[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glVertexAttribL1ui64vARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetVertexAttribLui64vARB(int arg0, int arg1, long[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetVertexAttribLui64vARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
