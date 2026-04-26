package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/EXTExternalBuffer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EXTExternalBuffer {

    // ========== МЕТОДЫ ==========

    protected EXTExternalBuffer() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0, java.util.Set arg1) {
        // Байткод инструкций: 22
        // Числовые константы: -1
        // Вызовы методов: org.lwjgl.opengl.GLCapabilities.hasDSA, org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBufferStorageExternalEXT, org.lwjgl.opengl.GLCapabilities.glNamedBufferStorageExternalEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nglBufferStorageExternalEXT(int arg0, long arg1, long arg2, long arg3, int arg4);

    public static void glBufferStorageExternalEXT(int arg0, long arg1, long arg2, long arg3, int arg4) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.opengl.EXTExternalBuffer.nglBufferStorageExternalEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglNamedBufferStorageExternalEXT(int arg0, long arg1, long arg2, long arg3, int arg4);

    public static void glNamedBufferStorageExternalEXT(int arg0, long arg1, long arg2, long arg3, int arg4) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.opengl.EXTExternalBuffer.nglNamedBufferStorageExternalEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
