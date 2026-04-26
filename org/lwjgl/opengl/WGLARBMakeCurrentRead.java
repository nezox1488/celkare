package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/WGLARBMakeCurrentRead.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class WGLARBMakeCurrentRead {

    // ========== ПОЛЯ ==========
    public static final int ERROR_INVALID_PIXEL_TYPE_ARB = 8259;
    public static final int ERROR_INCOMPATIBLE_DEVICE_CONTEXTS_ARB = 8276;

    // ========== МЕТОДЫ ==========

    protected WGLARBMakeCurrentRead() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.WGLCapabilities arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglMakeContextCurrentARB, org.lwjgl.opengl.WGLCapabilities.wglGetCurrentReadDCARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean wglMakeContextCurrentARB(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPI
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglMakeContextCurrentARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long wglGetCurrentReadDCARB() {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callP
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglGetCurrentReadDCARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
