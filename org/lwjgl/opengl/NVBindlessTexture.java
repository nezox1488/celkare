package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/NVBindlessTexture.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class NVBindlessTexture {

    // ========== МЕТОДЫ ==========

    protected NVBindlessTexture() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 69
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions и другие...
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureHandleNV, org.lwjgl.opengl.GLCapabilities.glGetTextureSamplerHandleNV, org.lwjgl.opengl.GLCapabilities.glMakeTextureHandleResidentNV, org.lwjgl.opengl.GLCapabilities.glMakeTextureHandleNonResidentNV, org.lwjgl.opengl.GLCapabilities.glGetImageHandleNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native long glGetTextureHandleNV(int arg0);

    public static native long glGetTextureSamplerHandleNV(int arg0, int arg1);

    public static native void glMakeTextureHandleResidentNV(long arg0);

    public static native void glMakeTextureHandleNonResidentNV(long arg0);

    public static native long glGetImageHandleNV(int arg0, int arg1, boolean arg2, int arg3, int arg4);

    public static native void glMakeImageHandleResidentNV(long arg0, int arg1);

    public static native void glMakeImageHandleNonResidentNV(long arg0);

    public static native void glUniformHandleui64NV(int arg0, long arg1);

    public static native void nglUniformHandleui64vNV(int arg0, int arg1, long arg2);

    public static void glUniformHandleui64vNV(int arg0, java.nio.LongBuffer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVBindlessTexture.nglUniformHandleui64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glProgramUniformHandleui64NV(int arg0, int arg1, long arg2);

    public static native void nglProgramUniformHandleui64vNV(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniformHandleui64vNV(int arg0, int arg1, java.nio.LongBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVBindlessTexture.nglProgramUniformHandleui64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native boolean glIsTextureHandleResidentNV(long arg0);

    public static native boolean glIsImageHandleResidentNV(long arg0);

    public static void glUniformHandleui64vNV(int arg0, long[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glUniformHandleui64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformHandleui64vNV(int arg0, int arg1, long[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformHandleui64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
