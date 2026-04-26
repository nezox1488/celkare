package org.lwjgl.system.libc;

// Декомпилировано с демаппингом из: org/lwjgl/system/libc/LibCString.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LibCString {

    // ========== МЕТОДЫ ==========

    protected LibCString() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long nmemset(long arg0, int arg1, long arg2);

    public static long memset(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.system.libc.LibCString.nmemset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memset(java.nio.ShortBuffer arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ShortBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memset(java.nio.IntBuffer arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.IntBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memset(java.nio.LongBuffer arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.LongBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memset(java.nio.FloatBuffer arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.FloatBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memset(java.nio.DoubleBuffer arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.DoubleBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nmemcpy(long arg0, long arg1, long arg2);

    public static long memcpy(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.libc.LibCString.nmemcpy
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memcpy(java.nio.ShortBuffer arg0, java.nio.ShortBuffer arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.nio.ShortBuffer.remaining, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemcpy
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memcpy(java.nio.IntBuffer arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemcpy
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memcpy(java.nio.LongBuffer arg0, java.nio.LongBuffer arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemcpy
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memcpy(java.nio.FloatBuffer arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemcpy
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memcpy(java.nio.DoubleBuffer arg0, java.nio.DoubleBuffer arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemcpy
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nmemmove(long arg0, long arg1, long arg2);

    public static long memmove(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.libc.LibCString.nmemmove
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memmove(java.nio.ShortBuffer arg0, java.nio.ShortBuffer arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.nio.ShortBuffer.remaining, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemmove
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memmove(java.nio.IntBuffer arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemmove
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memmove(java.nio.LongBuffer arg0, java.nio.LongBuffer arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemmove
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memmove(java.nio.FloatBuffer arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemmove
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memmove(java.nio.DoubleBuffer arg0, java.nio.DoubleBuffer arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemmove
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nmemset(byte[] arg0, int arg1, long arg2);

    public static long memset(byte[] arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nmemset(short[] arg0, int arg1, long arg2);

    public static long memset(short[] arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nmemset(int[] arg0, int arg1, long arg2);

    public static long memset(int[] arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nmemset(long[] arg0, int arg1, long arg2);

    public static long memset(long[] arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nmemset(float[] arg0, int arg1, long arg2);

    public static long memset(float[] arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nmemset(double[] arg0, int arg1, long arg2);

    public static long memset(double[] arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nmemcpy(byte[] arg0, byte[] arg1, long arg2);

    public static long memcpy(byte[] arg0, byte[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemcpy
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nmemcpy(short[] arg0, short[] arg1, long arg2);

    public static long memcpy(short[] arg0, short[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemcpy
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nmemcpy(int[] arg0, int[] arg1, long arg2);

    public static long memcpy(int[] arg0, int[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemcpy
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nmemcpy(long[] arg0, long[] arg1, long arg2);

    public static long memcpy(long[] arg0, long[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemcpy
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nmemcpy(float[] arg0, float[] arg1, long arg2);

    public static long memcpy(float[] arg0, float[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemcpy
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nmemcpy(double[] arg0, double[] arg1, long arg2);

    public static long memcpy(double[] arg0, double[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemcpy
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nmemmove(byte[] arg0, byte[] arg1, long arg2);

    public static long memmove(byte[] arg0, byte[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemmove
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nmemmove(short[] arg0, short[] arg1, long arg2);

    public static long memmove(short[] arg0, short[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemmove
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nmemmove(int[] arg0, int[] arg1, long arg2);

    public static long memmove(int[] arg0, int[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemmove
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nmemmove(long[] arg0, long[] arg1, long arg2);

    public static long memmove(long[] arg0, long[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemmove
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nmemmove(float[] arg0, float[] arg1, long arg2);

    public static long memmove(float[] arg0, float[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemmove
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nmemmove(double[] arg0, double[] arg1, long arg2);

    public static long memmove(double[] arg0, double[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.libc.LibCString.nmemmove
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memset(org.lwjgl.system.CustomBuffer arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.CustomBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.CustomBuffer.sizeof, org.lwjgl.system.libc.LibCString.nmemset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memcpy(org.lwjgl.system.CustomBuffer arg0, org.lwjgl.system.CustomBuffer arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.system.CustomBuffer.remaining, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.CustomBuffer.sizeof, org.lwjgl.system.libc.LibCString.nmemcpy
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memmove(org.lwjgl.system.CustomBuffer arg0, org.lwjgl.system.CustomBuffer arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.system.CustomBuffer.remaining, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.CustomBuffer.sizeof, org.lwjgl.system.libc.LibCString.nmemmove
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
