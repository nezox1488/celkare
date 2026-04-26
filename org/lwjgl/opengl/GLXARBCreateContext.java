package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/GLXARBCreateContext.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class GLXARBCreateContext {

    // ========== ПОЛЯ ==========
    public static final int GLX_CONTEXT_MAJOR_VERSION_ARB = 8337;
    public static final int GLX_CONTEXT_MINOR_VERSION_ARB = 8338;
    public static final int GLX_CONTEXT_FLAGS_ARB = 8340;
    public static final int GLX_CONTEXT_DEBUG_BIT_ARB = 1;
    public static final int GLX_CONTEXT_FORWARD_COMPATIBLE_BIT_ARB = 2;

    // ========== МЕТОДЫ ==========

    protected GLXARBCreateContext() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLXCapabilities arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXCreateContextAttribsARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long nglXCreateContextAttribsARB(long arg0, long arg1, long arg2, int arg3, long arg4) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPPP
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXCreateContextAttribsARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long glXCreateContextAttribsARB(long arg0, long arg1, long arg2, boolean arg3, java.nio.IntBuffer arg4) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.system.Checks.checkNTSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GLXARBCreateContext.nglXCreateContextAttribsARB
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long glXCreateContextAttribsARB(long arg0, long arg1, long arg2, boolean arg3, int[] arg4) {
        // Байткод инструкций: 31
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkNTSafe, org.lwjgl.system.JNI.callPPPPP
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXCreateContextAttribsARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
