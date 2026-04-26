package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/ARBVertexAttribBinding.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ARBVertexAttribBinding {

    // ========== ПОЛЯ ==========
    public static final int GL_VERTEX_ATTRIB_BINDING = 33492;
    public static final int GL_VERTEX_ATTRIB_RELATIVE_OFFSET = 33493;
    public static final int GL_VERTEX_BINDING_DIVISOR = 33494;
    public static final int GL_VERTEX_BINDING_OFFSET = 33495;
    public static final int GL_VERTEX_BINDING_STRIDE = 33496;
    public static final int GL_VERTEX_BINDING_BUFFER = 36687;
    public static final int GL_MAX_VERTEX_ATTRIB_RELATIVE_OFFSET = 33497;
    public static final int GL_MAX_VERTEX_ATTRIB_BINDINGS = 33498;

    // ========== МЕТОДЫ ==========

    protected ARBVertexAttribBinding() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0, java.util.Set arg1) {
        // Байткод инструкций: 112
        // Строковые константы: "GL_EXT_direct_state_access", "GL_EXT_direct_state_access", "GL_EXT_direct_state_access" и еще 3
        // Числовые константы: -1, -1, -1, -1, -1 и еще 1
        // Вызовы методов: java.util.Set.contains, org.lwjgl.system.Checks.checkFunctions и другие...
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBindVertexBuffer, org.lwjgl.opengl.GLCapabilities.glVertexAttribFormat, org.lwjgl.opengl.GLCapabilities.glVertexAttribIFormat, org.lwjgl.opengl.GLCapabilities.glVertexAttribLFormat, org.lwjgl.opengl.GLCapabilities.glVertexAttribBinding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void glBindVertexBuffer(int arg0, int arg1, long arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL43C.glBindVertexBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribFormat(int arg0, int arg1, int arg2, boolean arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GL43C.glVertexAttribFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribIFormat(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL43C.glVertexAttribIFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribLFormat(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL43C.glVertexAttribLFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribBinding(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL43C.glVertexAttribBinding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexBindingDivisor(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL43C.glVertexBindingDivisor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glVertexArrayBindVertexBufferEXT(int arg0, int arg1, int arg2, long arg3, int arg4);

    public static native void glVertexArrayVertexAttribFormatEXT(int arg0, int arg1, int arg2, int arg3, boolean arg4, int arg5);

    public static native void glVertexArrayVertexAttribIFormatEXT(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void glVertexArrayVertexAttribLFormatEXT(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void glVertexArrayVertexAttribBindingEXT(int arg0, int arg1, int arg2);

    public static native void glVertexArrayVertexBindingDivisorEXT(int arg0, int arg1, int arg2);

}
