package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/EXTWindowRectangles.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EXTWindowRectangles {

    // ========== ПОЛЯ ==========
    public static final int GL_INCLUSIVE_EXT = 36624;
    public static final int GL_EXCLUSIVE_EXT = 36625;
    public static final int GL_WINDOW_RECTANGLE_EXT = 36626;
    public static final int GL_WINDOW_RECTANGLE_MODE_EXT = 36627;
    public static final int GL_MAX_WINDOW_RECTANGLES_EXT = 36628;
    public static final int GL_NUM_WINDOW_RECTANGLES_EXT = 36629;

    // ========== МЕТОДЫ ==========

    protected EXTWindowRectangles() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glWindowRectanglesEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nglWindowRectanglesEXT(int arg0, int arg1, long arg2);

    public static void glWindowRectanglesEXT(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.remainingSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTWindowRectangles.nglWindowRectanglesEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glWindowRectanglesEXT(int arg0, int[] arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.lengthSafe, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glWindowRectanglesEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
