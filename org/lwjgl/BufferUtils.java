package org.lwjgl;

// Декомпилировано с демаппингом из: org/lwjgl/BufferUtils.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class BufferUtils {

    // ========== МЕТОДЫ ==========

    private BufferUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.nio.ByteBuffer createByteBuffer(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.ByteBuffer.allocateDirect, java.nio.ByteOrder.nativeOrder, java.nio.ByteBuffer.order
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int getAllocationSize(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Числовые константы: 2147483647
        // Вызовы методов: org.lwjgl.system.APIUtil.apiGetBytes, org.lwjgl.system.APIUtil.apiCheckAllocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.nio.ShortBuffer createShortBuffer(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.BufferUtils.getAllocationSize, org.lwjgl.BufferUtils.createByteBuffer, java.nio.ByteBuffer.asShortBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.CharBuffer createCharBuffer(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.BufferUtils.getAllocationSize, org.lwjgl.BufferUtils.createByteBuffer, java.nio.ByteBuffer.asCharBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.IntBuffer createIntBuffer(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.BufferUtils.getAllocationSize, org.lwjgl.BufferUtils.createByteBuffer, java.nio.ByteBuffer.asIntBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.LongBuffer createLongBuffer(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.BufferUtils.getAllocationSize, org.lwjgl.BufferUtils.createByteBuffer, java.nio.ByteBuffer.asLongBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.FloatBuffer createFloatBuffer(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.BufferUtils.getAllocationSize, org.lwjgl.BufferUtils.createByteBuffer, java.nio.ByteBuffer.asFloatBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.DoubleBuffer createDoubleBuffer(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.BufferUtils.getAllocationSize, org.lwjgl.BufferUtils.createByteBuffer, java.nio.ByteBuffer.asDoubleBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.PointerBuffer createPointerBuffer(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.PointerBuffer.allocateDirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void zeroBuffer(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void zeroBuffer(java.nio.ShortBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void zeroBuffer(java.nio.CharBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void zeroBuffer(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void zeroBuffer(java.nio.FloatBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void zeroBuffer(java.nio.LongBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void zeroBuffer(java.nio.DoubleBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void zeroBuffer(org.lwjgl.system.CustomBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
