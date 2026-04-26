package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/EXTBindableUniform.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EXTBindableUniform {

    // ========== ПОЛЯ ==========
    public static final int GL_MAX_VERTEX_BINDABLE_UNIFORMS_EXT = 36322;
    public static final int GL_MAX_FRAGMENT_BINDABLE_UNIFORMS_EXT = 36323;
    public static final int GL_MAX_GEOMETRY_BINDABLE_UNIFORMS_EXT = 36324;
    public static final int GL_MAX_BINDABLE_UNIFORM_SIZE_EXT = 36333;
    public static final int GL_UNIFORM_BUFFER_BINDING_EXT = 36335;
    public static final int GL_UNIFORM_BUFFER_EXT = 36334;

    // ========== МЕТОДЫ ==========

    protected EXTBindableUniform() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glUniformBufferEXT, org.lwjgl.opengl.GLCapabilities.glGetUniformBufferSizeEXT, org.lwjgl.opengl.GLCapabilities.glGetUniformOffsetEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glUniformBufferEXT(int arg0, int arg1, int arg2);

    public static native int glGetUniformBufferSizeEXT(int arg0, int arg1);

    public static native long glGetUniformOffsetEXT(int arg0, int arg1);

}
