package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/GLXSGISwapControl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class GLXSGISwapControl {

    // ========== МЕТОДЫ ==========

    protected GLXSGISwapControl() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLXCapabilities arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXSwapIntervalSGI
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int glXSwapIntervalSGI(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callI
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXSwapIntervalSGI, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
