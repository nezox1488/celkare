package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/ARBTextureBufferRange.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ARBTextureBufferRange {

    // ========== ПОЛЯ ==========
    public static final int GL_TEXTURE_BUFFER_OFFSET = 37277;
    public static final int GL_TEXTURE_BUFFER_SIZE = 37278;
    public static final int GL_TEXTURE_BUFFER_OFFSET_ALIGNMENT = 37279;

    // ========== МЕТОДЫ ==========

    protected ARBTextureBufferRange() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0, java.util.Set arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "GL_EXT_direct_state_access"
        // Числовые константы: -1
        // Вызовы методов: java.util.Set.contains, org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTexBufferRange, org.lwjgl.opengl.GLCapabilities.glTextureBufferRangeEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void glTexBufferRange(int arg0, int arg1, int arg2, long arg3, long arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GL43C.glTexBufferRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glTextureBufferRangeEXT(int arg0, int arg1, int arg2, int arg3, long arg4, long arg5);

}
