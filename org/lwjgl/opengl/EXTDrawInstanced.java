package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/EXTDrawInstanced.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EXTDrawInstanced {

    // ========== МЕТОДЫ ==========

    protected EXTDrawInstanced() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glDrawArraysInstancedEXT, org.lwjgl.opengl.GLCapabilities.glDrawElementsInstancedEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glDrawArraysInstancedEXT(int arg0, int arg1, int arg2, int arg3);

    public static native void nglDrawElementsInstancedEXT(int arg0, int arg1, int arg2, long arg3, int arg4);

    public static void glDrawElementsInstancedEXT(int arg0, int arg1, int arg2, long arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.EXTDrawInstanced.nglDrawElementsInstancedEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDrawElementsInstancedEXT(int arg0, int arg1, java.nio.ByteBuffer arg2, int arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.opengl.GLChecks.typeToByteShift, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDrawInstanced.nglDrawElementsInstancedEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDrawElementsInstancedEXT(int arg0, java.nio.ByteBuffer arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDrawInstanced.nglDrawElementsInstancedEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDrawElementsInstancedEXT(int arg0, java.nio.ShortBuffer arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ShortBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDrawInstanced.nglDrawElementsInstancedEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDrawElementsInstancedEXT(int arg0, java.nio.IntBuffer arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDrawInstanced.nglDrawElementsInstancedEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
