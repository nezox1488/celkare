package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/ARBInstancedArrays.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ARBInstancedArrays {

    // ========== ПОЛЯ ==========
    public static final int GL_VERTEX_ATTRIB_ARRAY_DIVISOR_ARB = 35070;

    // ========== МЕТОДЫ ==========

    protected ARBInstancedArrays() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0, java.util.Set arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glVertexAttribDivisorARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glVertexAttribDivisorARB(int arg0, int arg1);

    public static native void glVertexArrayVertexAttribDivisorEXT(int arg0, int arg1, int arg2);

}
