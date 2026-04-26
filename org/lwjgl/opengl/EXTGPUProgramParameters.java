package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/EXTGPUProgramParameters.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EXTGPUProgramParameters {

    // ========== МЕТОДЫ ==========

    protected EXTGPUProgramParameters() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramEnvParameters4fvEXT, org.lwjgl.opengl.GLCapabilities.glProgramLocalParameters4fvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nglProgramEnvParameters4fvEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramEnvParameters4fvEXT(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTGPUProgramParameters.nglProgramEnvParameters4fvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramLocalParameters4fvEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramLocalParameters4fvEXT(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTGPUProgramParameters.nglProgramLocalParameters4fvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramEnvParameters4fvEXT(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramEnvParameters4fvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramLocalParameters4fvEXT(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramLocalParameters4fvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
