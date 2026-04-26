package org.lwjgl.system.libc;

// Декомпилировано с демаппингом из: org/lwjgl/system/libc/LibCStdlib.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LibCStdlib {

    // ========== МЕТОДЫ ==========

    protected LibCStdlib() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long nmalloc(long arg0);

    public static java.nio.ByteBuffer malloc(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.libc.LibCStdlib.nmalloc, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long ncalloc(long arg0, long arg1);

    public static java.nio.ByteBuffer calloc(long arg0, long arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.libc.LibCStdlib.ncalloc, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nrealloc(long arg0, long arg1);

    public static java.nio.ByteBuffer realloc(java.nio.ByteBuffer arg0, long arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.libc.LibCStdlib.nrealloc, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void nfree(long arg0);

    public static void free(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.libc.LibCStdlib.nfree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void free(java.nio.ShortBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.libc.LibCStdlib.nfree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void free(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.libc.LibCStdlib.nfree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void free(java.nio.LongBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.libc.LibCStdlib.nfree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void free(java.nio.FloatBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.libc.LibCStdlib.nfree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void free(java.nio.DoubleBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.libc.LibCStdlib.nfree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void free(org.lwjgl.PointerBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.libc.LibCStdlib.nfree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long naligned_alloc(long arg0, long arg1);

    public static java.nio.ByteBuffer aligned_alloc(long arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.libc.LibCStdlib.naligned_alloc, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void naligned_free(long arg0);

    public static void aligned_free(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.libc.LibCStdlib.naligned_free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void aligned_free(java.nio.ShortBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.libc.LibCStdlib.naligned_free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void aligned_free(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.libc.LibCStdlib.naligned_free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void aligned_free(java.nio.LongBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.libc.LibCStdlib.naligned_free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void aligned_free(java.nio.FloatBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.libc.LibCStdlib.naligned_free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void aligned_free(java.nio.DoubleBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.libc.LibCStdlib.naligned_free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void aligned_free(org.lwjgl.PointerBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.libc.LibCStdlib.naligned_free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
