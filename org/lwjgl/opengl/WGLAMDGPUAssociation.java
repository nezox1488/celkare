package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/WGLAMDGPUAssociation.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class WGLAMDGPUAssociation {

    // ========== ПОЛЯ ==========
    public static final int WGL_GPU_VENDOR_AMD = 7936;
    public static final int WGL_GPU_RENDERER_STRING_AMD = 7937;
    public static final int WGL_GPU_OPENGL_VERSION_STRING_AMD = 7938;
    public static final int WGL_GPU_FASTEST_TARGET_GPUS_AMD = 8610;
    public static final int WGL_GPU_RAM_AMD = 8611;
    public static final int WGL_GPU_CLOCK_AMD = 8612;
    public static final int WGL_GPU_NUM_PIPES_AMD = 8613;
    public static final int WGL_GPU_NUM_SIMD_AMD = 8614;
    public static final int WGL_GPU_NUM_RB_AMD = 8615;
    public static final int WGL_GPU_NUM_SPI_AMD = 8616;

    // ========== МЕТОДЫ ==========

    protected WGLAMDGPUAssociation() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.WGLCapabilities arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglGetGPUIDsAMD, org.lwjgl.opengl.WGLCapabilities.wglGetGPUInfoAMD, org.lwjgl.opengl.WGLCapabilities.wglGetContextGPUIDAMD, org.lwjgl.opengl.WGLCapabilities.wglCreateAssociatedContextAMD, org.lwjgl.opengl.WGLCapabilities.wglCreateAssociatedContextAttribsAMD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int nwglGetGPUIDsAMD(int arg0, long arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglGetGPUIDsAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int wglGetGPUIDsAMD(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.Checks.remainingSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.WGLAMDGPUAssociation.nwglGetGPUIDsAMD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int nwglGetGPUInfoAMD(int arg0, int arg1, int arg2, int arg3, long arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglGetGPUInfoAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int wglGetGPUInfoAMD(int arg0, int arg1, int arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.opengl.GLChecks.typeToByteShift, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.WGLAMDGPUAssociation.nwglGetGPUInfoAMD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int wglGetGPUInfoAMD(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.opengl.GLChecks.typeToByteShift, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.WGLAMDGPUAssociation.nwglGetGPUInfoAMD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int wglGetGPUInfoAMD(int arg0, int arg1, int arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.opengl.GLChecks.typeToByteShift, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.WGLAMDGPUAssociation.nwglGetGPUInfoAMD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int wglGetContextGPUIDAMD(long arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglGetContextGPUIDAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long wglCreateAssociatedContextAMD(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callP
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglCreateAssociatedContextAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nwglCreateAssociatedContextAttribsAMD(int arg0, long arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPP
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglCreateAssociatedContextAttribsAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long wglCreateAssociatedContextAttribsAMD(int arg0, long arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.checkNTSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.WGLAMDGPUAssociation.nwglCreateAssociatedContextAttribsAMD
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean wglDeleteAssociatedContextAMD(long arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglDeleteAssociatedContextAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean wglMakeAssociatedContextCurrentAMD(long arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglMakeAssociatedContextCurrentAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long wglGetCurrentAssociatedContextAMD() {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callP
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglGetCurrentAssociatedContextAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void wglBlitContextFramebufferAMD(long arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglBlitContextFramebufferAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int wglGetGPUIDsAMD(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.lengthSafe, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglGetGPUIDsAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int wglGetGPUInfoAMD(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglGetGPUInfoAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int wglGetGPUInfoAMD(int arg0, int arg1, int arg2, float[] arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglGetGPUInfoAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long wglCreateAssociatedContextAttribsAMD(int arg0, long arg1, int[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkNTSafe, org.lwjgl.system.JNI.callPPP
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglCreateAssociatedContextAttribsAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
