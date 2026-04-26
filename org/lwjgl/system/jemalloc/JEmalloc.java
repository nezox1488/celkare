package org.lwjgl.system.jemalloc;

// Декомпилировано с демаппингом из: org/lwjgl/system/jemalloc/JEmalloc.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class JEmalloc {

    // ========== ПОЛЯ ==========
    public static final int JEMALLOC_VERSION_MAJOR = 5;
    public static final int JEMALLOC_VERSION_MINOR = 2;
    public static final int JEMALLOC_VERSION_BUGFIX = 0;
    public static final int JEMALLOC_VERSION_NREV = 0;
    public static final java.lang.String JEMALLOC_VERSION_GID = "b0b3e49a54ec29e32636f4577d9d5a896d67fd20";
    public static final java.lang.String JEMALLOC_VERSION = "5.2.0-0-gb0b3e49a54ec29e32636f4577d9d5a896d67fd20";
    public static final int MALLOCX_ZERO = 64;
    public static final int MALLOCX_TCACHE_NONE;
    public static final int MALLCTL_ARENAS_ALL = 4096;
    public static final int MALLCTL_ARENAS_DESTROYED = 4097;
    private static final org.lwjgl.system.SharedLibrary JEMALLOC;

    // ========== МЕТОДЫ ==========

    protected JEmalloc() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.lwjgl.system.SharedLibrary getLibrary() {
        // Байткод инструкций: 2
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc.JEMALLOC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.PointerBuffer je_malloc_message() {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memPointerBuffer
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.malloc_message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nje_malloc(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.malloc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.nio.ByteBuffer je_malloc(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.jemalloc.JEmalloc.nje_malloc, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nje_calloc(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.calloc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.nio.ByteBuffer je_calloc(long arg0, long arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.jemalloc.JEmalloc.nje_calloc, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int nje_posix_memalign(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.JNI.invokePPPI
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.posix_memalign
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int je_posix_memalign(org.lwjgl.PointerBuffer arg0, long arg1, long arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jemalloc.JEmalloc.nje_posix_memalign
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long nje_aligned_alloc(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.aligned_alloc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.nio.ByteBuffer je_aligned_alloc(long arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.jemalloc.JEmalloc.nje_aligned_alloc, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nje_realloc(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.realloc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.nio.ByteBuffer je_realloc(java.nio.ByteBuffer arg0, long arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.jemalloc.JEmalloc.nje_realloc, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void nje_free(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void je_free(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.jemalloc.JEmalloc.nje_free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void je_free(java.nio.ShortBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.jemalloc.JEmalloc.nje_free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void je_free(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.jemalloc.JEmalloc.nje_free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void je_free(java.nio.LongBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.jemalloc.JEmalloc.nje_free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void je_free(java.nio.FloatBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.jemalloc.JEmalloc.nje_free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void je_free(java.nio.DoubleBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.jemalloc.JEmalloc.nje_free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void je_free(org.lwjgl.PointerBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.jemalloc.JEmalloc.nje_free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long nje_mallocx(long arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.mallocx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.nio.ByteBuffer je_mallocx(long arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.jemalloc.JEmalloc.nje_mallocx, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nje_rallocx(long arg0, long arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.rallocx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.nio.ByteBuffer je_rallocx(java.nio.ByteBuffer arg0, long arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.jemalloc.JEmalloc.nje_rallocx, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nje_xallocx(long arg0, long arg1, long arg2, int arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.JNI.invokePPPP
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.xallocx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long je_xallocx(java.nio.ByteBuffer arg0, long arg1, long arg2, int arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.jemalloc.JEmalloc.nje_xallocx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nje_sallocx(long arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.sallocx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long je_sallocx(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jemalloc.JEmalloc.nje_sallocx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void nje_dallocx(long arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.dallocx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void je_dallocx(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jemalloc.JEmalloc.nje_dallocx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void je_dallocx(java.nio.ShortBuffer arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jemalloc.JEmalloc.nje_dallocx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void je_dallocx(java.nio.IntBuffer arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jemalloc.JEmalloc.nje_dallocx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void je_dallocx(java.nio.LongBuffer arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jemalloc.JEmalloc.nje_dallocx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void je_dallocx(java.nio.FloatBuffer arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jemalloc.JEmalloc.nje_dallocx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void je_dallocx(java.nio.DoubleBuffer arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jemalloc.JEmalloc.nje_dallocx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void je_dallocx(org.lwjgl.PointerBuffer arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jemalloc.JEmalloc.nje_dallocx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nje_sdallocx(long arg0, long arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.JNI.invokePPV
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.sdallocx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void je_sdallocx(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.system.jemalloc.JEmalloc.nje_sdallocx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void je_sdallocx(java.nio.ShortBuffer arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ShortBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.jemalloc.JEmalloc.nje_sdallocx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void je_sdallocx(java.nio.IntBuffer arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.IntBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.jemalloc.JEmalloc.nje_sdallocx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void je_sdallocx(java.nio.LongBuffer arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.LongBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.jemalloc.JEmalloc.nje_sdallocx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void je_sdallocx(java.nio.FloatBuffer arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.FloatBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.jemalloc.JEmalloc.nje_sdallocx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void je_sdallocx(java.nio.DoubleBuffer arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.DoubleBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.jemalloc.JEmalloc.nje_sdallocx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void je_sdallocx(org.lwjgl.PointerBuffer arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.PointerBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.jemalloc.JEmalloc.nje_sdallocx
        // Доступ к полям: org.lwjgl.system.Pointer.POINTER_SHIFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long nje_nallocx(long arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.nallocx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.nio.ByteBuffer je_nallocx(long arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.jemalloc.JEmalloc.nje_nallocx, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int nje_mallctl(long arg0, long arg1, long arg2, long arg3, long arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.JNI.invokePPPPPI
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.mallctl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int je_mallctl(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1, org.lwjgl.PointerBuffer arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.Checks.remainingSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int je_mallctl(java.lang.CharSequence arg0, java.nio.ByteBuffer arg1, org.lwjgl.PointerBuffer arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 46
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int nje_mallctlnametomib(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.JNI.invokePPPI
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.mallctlnametomib
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int je_mallctlnametomib(java.nio.ByteBuffer arg0, org.lwjgl.PointerBuffer arg1, org.lwjgl.PointerBuffer arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.Checks.check, org.lwjgl.PointerBuffer.position, org.lwjgl.PointerBuffer.get, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int je_mallctlnametomib(java.lang.CharSequence arg0, org.lwjgl.PointerBuffer arg1, org.lwjgl.PointerBuffer arg2) {
        // Байткод инструкций: 47
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.PointerBuffer.position, org.lwjgl.PointerBuffer.get, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int nje_mallctlbymib(long arg0, long arg1, long arg2, long arg3, long arg4, long arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.JNI.invokePPPPPPI
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.mallctlbymib
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int je_mallctlbymib(org.lwjgl.PointerBuffer arg0, java.nio.ByteBuffer arg1, org.lwjgl.PointerBuffer arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.PointerBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.Checks.remainingSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nje_malloc_stats_print(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.JNI.invokePPPV
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.malloc_stats_print
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void je_malloc_stats_print(org.lwjgl.system.jemalloc.MallocMessageCallbackI arg0, long arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1Safe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.jemalloc.JEmalloc.nje_malloc_stats_print
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void je_malloc_stats_print(org.lwjgl.system.jemalloc.MallocMessageCallbackI arg0, long arg1, java.lang.CharSequence arg2) {
        // Байткод инструкций: 40
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCIISafe, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.MemoryUtil.memAddressSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long nje_malloc_usable_size(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc$Functions.malloc_usable_size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long je_malloc_usable_size(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.jemalloc.JEmalloc.nje_malloc_usable_size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int MALLOCX_LG_ALIGN(int arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int MALLOCX_ALIGN(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Integer.numberOfTrailingZeros
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int MALLOCX_TCACHE(int arg0) {
        // Байткод инструкций: 6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int MALLOCX_ARENA(int arg0) {
        // Байткод инструкций: 6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static org.lwjgl.system.SharedLibrary access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: org.lwjgl.system.jemalloc.JEmalloc.JEMALLOC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
