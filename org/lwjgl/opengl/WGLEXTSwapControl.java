package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/WGLEXTSwapControl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class WGLEXTSwapControl {

    // ========== МЕТОДЫ ==========

    protected WGLEXTSwapControl() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.WGLCapabilities arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglSwapIntervalEXT, org.lwjgl.opengl.WGLCapabilities.wglGetSwapIntervalEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean wglSwapIntervalEXT(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callI
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglSwapIntervalEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int wglGetSwapIntervalEXT() {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callI
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglGetSwapIntervalEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
