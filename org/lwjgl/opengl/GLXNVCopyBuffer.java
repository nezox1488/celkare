package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/GLXNVCopyBuffer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class GLXNVCopyBuffer {

    // ========== МЕТОДЫ ==========

    protected GLXNVCopyBuffer() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLXCapabilities arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXCopyBufferSubDataNV, org.lwjgl.opengl.GLXCapabilities.glXNamedCopyBufferSubDataNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void glXCopyBufferSubDataNV(long arg0, long arg1, long arg2, int arg3, int arg4, long arg5, long arg6, long arg7) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPPPPV
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXCopyBufferSubDataNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glXNamedCopyBufferSubDataNV(long arg0, long arg1, long arg2, int arg3, int arg4, long arg5, long arg6, long arg7) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPPPPV
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXNamedCopyBufferSubDataNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
