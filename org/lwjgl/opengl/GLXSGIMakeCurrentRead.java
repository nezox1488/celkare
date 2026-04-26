package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/GLXSGIMakeCurrentRead.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class GLXSGIMakeCurrentRead {

    // ========== МЕТОДЫ ==========

    protected GLXSGIMakeCurrentRead() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLXCapabilities arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXMakeCurrentReadSGI, org.lwjgl.opengl.GLXCapabilities.glXGetCurrentReadDrawableSGI
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean glXMakeCurrentReadSGI(long arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPPI
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXMakeCurrentReadSGI, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long glXGetCurrentReadDrawableSGI() {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callP
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXGetCurrentReadDrawableSGI, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
