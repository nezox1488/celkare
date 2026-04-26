package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/GLX12.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class GLX12 extends org.lwjgl.opengl.GLX11 {

    // ========== МЕТОДЫ ==========

    protected GLX12() {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GLX11.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLXCapabilities arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXGetCurrentDisplay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long glXGetCurrentDisplay() {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callP
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXGetCurrentDisplay, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
