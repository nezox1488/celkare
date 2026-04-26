package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/ARBMapBufferRange.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ARBMapBufferRange {

    // ========== ПОЛЯ ==========
    public static final int GL_MAP_READ_BIT = 1;
    public static final int GL_MAP_WRITE_BIT = 2;
    public static final int GL_MAP_INVALIDATE_RANGE_BIT = 4;
    public static final int GL_MAP_INVALIDATE_BUFFER_BIT = 8;
    public static final int GL_MAP_FLUSH_EXPLICIT_BIT = 16;
    public static final int GL_MAP_UNSYNCHRONIZED_BIT = 32;

    // ========== МЕТОДЫ ==========

    protected ARBMapBufferRange() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMapBufferRange, org.lwjgl.opengl.GLCapabilities.glFlushMappedBufferRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long nglMapBufferRange(int arg0, long arg1, long arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL30C.nglMapBufferRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.nio.ByteBuffer glMapBufferRange(int arg0, long arg1, long arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL30C.glMapBufferRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer glMapBufferRange(int arg0, long arg1, long arg2, int arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL30C.glMapBufferRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void glFlushMappedBufferRange(int arg0, long arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL30C.glFlushMappedBufferRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
