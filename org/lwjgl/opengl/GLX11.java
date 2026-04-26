package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/GLX11.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class GLX11 extends org.lwjgl.opengl.GLX {

    // ========== ПОЛЯ ==========
    public static final int GLX_VENDOR = 1;
    public static final int GLX_VERSION = 2;
    public static final int GLX_EXTENSIONS = 3;

    // ========== МЕТОДЫ ==========

    protected GLX11() {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GLX.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLXCapabilities arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXQueryExtensionsString, org.lwjgl.opengl.GLXCapabilities.glXGetClientString, org.lwjgl.opengl.GLXCapabilities.glXQueryServerString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long nglXQueryExtensionsString(long arg0, int arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPP
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXQueryExtensionsString, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String glXQueryExtensionsString(long arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GLX11.nglXQueryExtensionsString, org.lwjgl.system.MemoryUtil.memASCIISafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nglXGetClientString(long arg0, int arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPP
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXGetClientString, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String glXGetClientString(long arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GLX11.nglXGetClientString, org.lwjgl.system.MemoryUtil.memASCIISafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nglXQueryServerString(long arg0, int arg1, int arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPP
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXQueryServerString, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String glXQueryServerString(long arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.GLX11.nglXQueryServerString, org.lwjgl.system.MemoryUtil.memASCIISafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
