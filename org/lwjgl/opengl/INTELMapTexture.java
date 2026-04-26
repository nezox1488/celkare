package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/INTELMapTexture.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class INTELMapTexture {

    // ========== ПОЛЯ ==========
    public static final int GL_TEXTURE_MEMORY_LAYOUT_INTEL = 33791;
    public static final int GL_LAYOUT_DEFAULT_INTEL = 0;
    public static final int GL_LAYOUT_LINEAR_INTEL = 1;
    public static final int GL_LAYOUT_LINEAR_CPU_CACHED_INTEL = 2;

    // ========== МЕТОДЫ ==========

    protected INTELMapTexture() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glSyncTextureINTEL, org.lwjgl.opengl.GLCapabilities.glUnmapTexture2DINTEL, org.lwjgl.opengl.GLCapabilities.glMapTexture2DINTEL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glSyncTextureINTEL(int arg0);

    public static native void glUnmapTexture2DINTEL(int arg0, int arg1);

    public static native long nglMapTexture2DINTEL(int arg0, int arg1, int arg2, long arg3, long arg4);

    public static java.nio.ByteBuffer glMapTexture2DINTEL(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3, java.nio.IntBuffer arg4) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.INTELMapTexture.nglMapTexture2DINTEL, org.lwjgl.opengl.INTELMapTexture.getStride, org.lwjgl.opengl.GLChecks.getTexLevelParameteri
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer glMapTexture2DINTEL(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3, java.nio.IntBuffer arg4, java.nio.ByteBuffer arg5) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.INTELMapTexture.nglMapTexture2DINTEL, org.lwjgl.opengl.INTELMapTexture.getStride, org.lwjgl.opengl.GLChecks.getTexLevelParameteri
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer glMapTexture2DINTEL(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3, java.nio.IntBuffer arg4, long arg5, java.nio.ByteBuffer arg6) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.INTELMapTexture.nglMapTexture2DINTEL, org.lwjgl.system.APIUtil.apiGetMappedBuffer
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer glMapTexture2DINTEL(int arg0, int arg1, int arg2, int[] arg3, int[] arg4) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPP, org.lwjgl.opengl.INTELMapTexture.getStride, org.lwjgl.opengl.GLChecks.getTexLevelParameteri
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMapTexture2DINTEL, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer glMapTexture2DINTEL(int arg0, int arg1, int arg2, int[] arg3, int[] arg4, java.nio.ByteBuffer arg5) {
        // Байткод инструкций: 37
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPP, org.lwjgl.opengl.INTELMapTexture.getStride, org.lwjgl.opengl.GLChecks.getTexLevelParameteri
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMapTexture2DINTEL, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer glMapTexture2DINTEL(int arg0, int arg1, int arg2, int[] arg3, int[] arg4, long arg5, java.nio.ByteBuffer arg6) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPP, org.lwjgl.system.APIUtil.apiGetMappedBuffer
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMapTexture2DINTEL, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int getStride(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.IntBuffer.position, java.nio.IntBuffer.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getStride(int[] arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
