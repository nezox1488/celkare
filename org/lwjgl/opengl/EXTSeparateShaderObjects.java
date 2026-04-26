package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/EXTSeparateShaderObjects.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EXTSeparateShaderObjects {

    // ========== ПОЛЯ ==========
    public static final int GL_ACTIVE_PROGRAM_EXT = 35725;

    // ========== МЕТОДЫ ==========

    protected EXTSeparateShaderObjects() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glUseShaderProgramEXT, org.lwjgl.opengl.GLCapabilities.glActiveProgramEXT, org.lwjgl.opengl.GLCapabilities.glCreateShaderProgramEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glUseShaderProgramEXT(int arg0, int arg1);

    public static native void glActiveProgramEXT(int arg0);

    public static native int nglCreateShaderProgramEXT(int arg0, long arg1);

    public static int glCreateShaderProgramEXT(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTSeparateShaderObjects.nglCreateShaderProgramEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int glCreateShaderProgramEXT(int arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.opengl.EXTSeparateShaderObjects.nglCreateShaderProgramEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
