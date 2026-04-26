package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/WGLARBBufferRegion.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class WGLARBBufferRegion {

    // ========== ПОЛЯ ==========
    public static final int WGL_FRONT_COLOR_BUFFER_BIT_ARB = 1;
    public static final int WGL_BACK_COLOR_BUFFER_BIT_ARB = 2;
    public static final int WGL_DEPTH_BUFFER_BIT_ARB = 4;
    public static final int WGL_STENCIL_BUFFER_BIT_ARB = 8;

    // ========== МЕТОДЫ ==========

    protected WGLARBBufferRegion() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.WGLCapabilities arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglCreateBufferRegionARB, org.lwjgl.opengl.WGLCapabilities.wglDeleteBufferRegionARB, org.lwjgl.opengl.WGLCapabilities.wglSaveBufferRegionARB, org.lwjgl.opengl.WGLCapabilities.wglRestoreBufferRegionARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long wglCreateBufferRegionARB(long arg0, int arg1, int arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPP
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglCreateBufferRegionARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void wglDeleteBufferRegionARB(long arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglDeleteBufferRegionARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean wglSaveBufferRegionARB(long arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglSaveBufferRegionARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean wglRestoreBufferRegionARB(long arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 28
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglRestoreBufferRegionARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
