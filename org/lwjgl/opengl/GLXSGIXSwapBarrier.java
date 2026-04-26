package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/GLXSGIXSwapBarrier.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class GLXSGIXSwapBarrier {

    // ========== МЕТОДЫ ==========

    protected GLXSGIXSwapBarrier() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLXCapabilities arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXBindSwapBarrierSGIX, org.lwjgl.opengl.GLXCapabilities.glXQueryMaxSwapBarriersSGIX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void glXBindSwapBarrierSGIX(long arg0, long arg1, int arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXBindSwapBarrierSGIX, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int nglXQueryMaxSwapBarriersSGIX(long arg0, int arg1, long arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXQueryMaxSwapBarriersSGIX, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean glXQueryMaxSwapBarriersSGIX(long arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GLXSGIXSwapBarrier.nglXQueryMaxSwapBarriersSGIX
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean glXQueryMaxSwapBarriersSGIX(long arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 27
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesGLXClient, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.GLXCapabilities.glXQueryMaxSwapBarriersSGIX, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
