package org.lwjgl.system;

// Декомпилировано с демаппингом из: org/lwjgl/system/MemoryUtil.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class MemoryUtil {

    // ========== ПОЛЯ ==========
    public static final long NULL = 0;
    public static final int PAGE_SIZE;
    public static final int CACHE_LINE_SIZE;
    static final int ARRAY_TLC_SIZE;
    static final java.lang.ThreadLocal ARRAY_TLC_BYTE;
    static final java.lang.ThreadLocal ARRAY_TLC_CHAR;
    static final sun.misc.Unsafe UNSAFE;
    static final java.nio.ByteOrder NATIVE_ORDER;
    private static final java.nio.charset.Charset UTF16;
    static final java.lang.Class BUFFER_BYTE;
    static final java.lang.Class BUFFER_SHORT;
    static final java.lang.Class BUFFER_CHAR;
    static final java.lang.Class BUFFER_INT;
    static final java.lang.Class BUFFER_LONG;
    static final java.lang.Class BUFFER_FLOAT;
    static final java.lang.Class BUFFER_DOUBLE;
    private static final long MARK;
    private static final long POSITION;
    private static final long LIMIT;
    private static final long CAPACITY;
    private static final long ADDRESS;
    private static final long PARENT_BYTE;
    private static final long PARENT_SHORT;
    private static final long PARENT_CHAR;
    private static final long PARENT_INT;
    private static final long PARENT_LONG;
    private static final long PARENT_FLOAT;
    private static final long PARENT_DOUBLE;
    private static final org.lwjgl.system.MemoryUtil$NativeShift SHIFT;
    private static final long FILL_PATTERN;
    private static final int MAGIC_CAPACITY = 219540062;
    private static final int MAGIC_POSITION = 16435934;

    // ========== МЕТОДЫ ==========

    private MemoryUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.lwjgl.system.MemoryUtil$MemoryAllocator getAllocator() {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.system.MemoryUtil.getAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.MemoryUtil$MemoryAllocator getAllocator(boolean arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: org.lwjgl.system.MemoryUtil$LazyInit.ALLOCATOR, org.lwjgl.system.MemoryUtil$LazyInit.ALLOCATOR_IMPL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nmemAlloc(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil$MemoryAllocator.malloc
        // Доступ к полям: org.lwjgl.system.MemoryUtil$LazyInit.ALLOCATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nmemAllocChecked(long arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.system.MemoryUtil.nmemAlloc, java.lang.OutOfMemoryError.<init>
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long getAllocationSize(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Числовые константы: 9223372036854775807, 4294967295
        // Вызовы методов: java.lang.Integer.toUnsignedLong, org.lwjgl.system.APIUtil.apiCheckAllocation
        // Доступ к полям: org.lwjgl.system.Pointer.BITS64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.nio.ByteBuffer memAlloc(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.nmemAllocChecked, org.lwjgl.system.MemoryUtil.wrap, java.nio.ByteBuffer.order
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_BYTE, org.lwjgl.system.MemoryUtil.NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ShortBuffer memAllocShort(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.getAllocationSize, org.lwjgl.system.MemoryUtil.nmemAllocChecked, org.lwjgl.system.MemoryUtil.wrap
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_SHORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.IntBuffer memAllocInt(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.getAllocationSize, org.lwjgl.system.MemoryUtil.nmemAllocChecked, org.lwjgl.system.MemoryUtil.wrap
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.FloatBuffer memAllocFloat(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.getAllocationSize, org.lwjgl.system.MemoryUtil.nmemAllocChecked, org.lwjgl.system.MemoryUtil.wrap
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_FLOAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.LongBuffer memAllocLong(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.getAllocationSize, org.lwjgl.system.MemoryUtil.nmemAllocChecked, org.lwjgl.system.MemoryUtil.wrap
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_LONG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.DoubleBuffer memAllocDouble(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.getAllocationSize, org.lwjgl.system.MemoryUtil.nmemAllocChecked, org.lwjgl.system.MemoryUtil.wrap
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_DOUBLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.PointerBuffer memAllocPointer(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.getAllocationSize, org.lwjgl.system.MemoryUtil.nmemAllocChecked, org.lwjgl.system.Pointer$Default.wrap
        // Доступ к полям: org.lwjgl.system.Pointer.POINTER_SHIFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void nmemFree(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil$MemoryAllocator.free
        // Доступ к полям: org.lwjgl.system.MemoryUtil$LazyInit.ALLOCATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memFree(java.nio.Buffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: sun.misc.Unsafe.getLong, org.lwjgl.system.MemoryUtil.nmemFree
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE, org.lwjgl.system.MemoryUtil.ADDRESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memFree(org.lwjgl.PointerBuffer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.MemoryUtil.nmemFree
        // Доступ к полям: org.lwjgl.PointerBuffer.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long nmemCalloc(long arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.MemoryUtil$MemoryAllocator.calloc
        // Доступ к полям: org.lwjgl.system.MemoryUtil$LazyInit.ALLOCATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nmemCallocChecked(long arg0, long arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: org.lwjgl.system.MemoryUtil.nmemCalloc, java.lang.OutOfMemoryError.<init>
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.nio.ByteBuffer memCalloc(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.nmemCallocChecked, org.lwjgl.system.MemoryUtil.wrap, java.nio.ByteBuffer.order
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_BYTE, org.lwjgl.system.MemoryUtil.NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer memCalloc(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.MemoryUtil.nmemCallocChecked, org.lwjgl.system.MemoryUtil.wrap, java.nio.ByteBuffer.order
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_BYTE, org.lwjgl.system.MemoryUtil.NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ShortBuffer memCallocShort(int arg0) {
        // Байткод инструкций: 9
        // Числовые константы: 2
        // Вызовы методов: org.lwjgl.system.MemoryUtil.nmemCallocChecked, org.lwjgl.system.MemoryUtil.wrap
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_SHORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.IntBuffer memCallocInt(int arg0) {
        // Байткод инструкций: 9
        // Числовые константы: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.nmemCallocChecked, org.lwjgl.system.MemoryUtil.wrap
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.FloatBuffer memCallocFloat(int arg0) {
        // Байткод инструкций: 9
        // Числовые константы: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.nmemCallocChecked, org.lwjgl.system.MemoryUtil.wrap
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_FLOAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.LongBuffer memCallocLong(int arg0) {
        // Байткод инструкций: 9
        // Числовые константы: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.nmemCallocChecked, org.lwjgl.system.MemoryUtil.wrap
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_LONG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.DoubleBuffer memCallocDouble(int arg0) {
        // Байткод инструкций: 9
        // Числовые константы: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.nmemCallocChecked, org.lwjgl.system.MemoryUtil.wrap
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_DOUBLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.PointerBuffer memCallocPointer(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.nmemCallocChecked, org.lwjgl.system.Pointer$Default.wrap
        // Доступ к полям: org.lwjgl.system.Pointer.POINTER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nmemRealloc(long arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.MemoryUtil$MemoryAllocator.realloc
        // Доступ к полям: org.lwjgl.system.MemoryUtil$LazyInit.ALLOCATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nmemReallocChecked(long arg0, long arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: org.lwjgl.system.MemoryUtil.nmemRealloc, java.lang.OutOfMemoryError.<init>
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static java.nio.Buffer realloc(java.nio.Buffer arg0, java.nio.Buffer arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.Buffer.position, java.lang.Math.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer memRealloc(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: sun.misc.Unsafe.getLong, org.lwjgl.system.MemoryUtil.nmemReallocChecked, org.lwjgl.system.MemoryUtil.memByteBuffer, org.lwjgl.system.MemoryUtil.realloc
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE, org.lwjgl.system.MemoryUtil.ADDRESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ShortBuffer memRealloc(java.nio.ShortBuffer arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: sun.misc.Unsafe.getLong, org.lwjgl.system.MemoryUtil.getAllocationSize, org.lwjgl.system.MemoryUtil.nmemReallocChecked, org.lwjgl.system.MemoryUtil.memShortBuffer, org.lwjgl.system.MemoryUtil.realloc
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE, org.lwjgl.system.MemoryUtil.ADDRESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.IntBuffer memRealloc(java.nio.IntBuffer arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: sun.misc.Unsafe.getLong, org.lwjgl.system.MemoryUtil.getAllocationSize, org.lwjgl.system.MemoryUtil.nmemReallocChecked, org.lwjgl.system.MemoryUtil.memIntBuffer, org.lwjgl.system.MemoryUtil.realloc
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE, org.lwjgl.system.MemoryUtil.ADDRESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.LongBuffer memRealloc(java.nio.LongBuffer arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: sun.misc.Unsafe.getLong, org.lwjgl.system.MemoryUtil.getAllocationSize, org.lwjgl.system.MemoryUtil.nmemReallocChecked, org.lwjgl.system.MemoryUtil.memLongBuffer, org.lwjgl.system.MemoryUtil.realloc
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE, org.lwjgl.system.MemoryUtil.ADDRESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.FloatBuffer memRealloc(java.nio.FloatBuffer arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: sun.misc.Unsafe.getLong, org.lwjgl.system.MemoryUtil.getAllocationSize, org.lwjgl.system.MemoryUtil.nmemReallocChecked, org.lwjgl.system.MemoryUtil.memFloatBuffer, org.lwjgl.system.MemoryUtil.realloc
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE, org.lwjgl.system.MemoryUtil.ADDRESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.DoubleBuffer memRealloc(java.nio.DoubleBuffer arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: sun.misc.Unsafe.getLong, org.lwjgl.system.MemoryUtil.getAllocationSize, org.lwjgl.system.MemoryUtil.nmemReallocChecked, org.lwjgl.system.MemoryUtil.memDoubleBuffer, org.lwjgl.system.MemoryUtil.realloc
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE, org.lwjgl.system.MemoryUtil.ADDRESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.PointerBuffer memRealloc(org.lwjgl.PointerBuffer arg0, int arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: org.lwjgl.system.MemoryUtil.getAllocationSize, org.lwjgl.system.MemoryUtil.nmemReallocChecked, org.lwjgl.system.MemoryUtil.memPointerBuffer, org.lwjgl.PointerBuffer.position, java.lang.Math.min
        // Доступ к полям: org.lwjgl.PointerBuffer.address, org.lwjgl.system.Pointer.POINTER_SHIFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nmemAlignedAlloc(long arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.MemoryUtil$MemoryAllocator.aligned_alloc
        // Доступ к полям: org.lwjgl.system.MemoryUtil$LazyInit.ALLOCATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nmemAlignedAllocChecked(long arg0, long arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: org.lwjgl.system.MemoryUtil.nmemAlignedAlloc, java.lang.OutOfMemoryError.<init>
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.nio.ByteBuffer memAlignedAlloc(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.nmemAlignedAllocChecked, org.lwjgl.system.MemoryUtil.wrap, java.nio.ByteBuffer.order
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_BYTE, org.lwjgl.system.MemoryUtil.NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void nmemAlignedFree(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil$MemoryAllocator.aligned_free
        // Доступ к полям: org.lwjgl.system.MemoryUtil$LazyInit.ALLOCATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memAlignedFree(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: sun.misc.Unsafe.getLong, org.lwjgl.system.MemoryUtil.nmemAlignedFree
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE, org.lwjgl.system.MemoryUtil.ADDRESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memReport(org.lwjgl.system.MemoryUtil$MemoryAllocationReport arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.system.MemoryManage$DebugAllocator.report
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memReport(org.lwjgl.system.MemoryUtil$MemoryAllocationReport arg0, org.lwjgl.system.MemoryUtil$MemoryAllocationReport$Aggregate arg1, boolean arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.MemoryManage$DebugAllocator.report
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long memAddress0(java.nio.Buffer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: sun.misc.Unsafe.getLong
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE, org.lwjgl.system.MemoryUtil.ADDRESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddress(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.ByteBuffer.position, org.lwjgl.system.MemoryUtil.memAddress0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddress(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Objects.requireNonNull, org.lwjgl.system.MemoryUtil.memAddress0, java.lang.Integer.toUnsignedLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long address(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 9
        // Числовые константы: 4294967295
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddress(java.nio.ShortBuffer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.ShortBuffer.position, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddress(java.nio.ShortBuffer arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Objects.requireNonNull, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddress(java.nio.CharBuffer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.CharBuffer.position, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddress(java.nio.CharBuffer arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Objects.requireNonNull, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddress(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.IntBuffer.position, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddress(java.nio.IntBuffer arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Objects.requireNonNull, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddress(java.nio.FloatBuffer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.FloatBuffer.position, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddress(java.nio.FloatBuffer arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Objects.requireNonNull, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddress(java.nio.LongBuffer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.LongBuffer.position, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddress(java.nio.LongBuffer arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Objects.requireNonNull, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddress(java.nio.DoubleBuffer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.DoubleBuffer.position, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddress(java.nio.DoubleBuffer arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Objects.requireNonNull, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddress(java.nio.Buffer arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: java.nio.Buffer.position, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddress(org.lwjgl.system.CustomBuffer arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.system.CustomBuffer.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddress(org.lwjgl.system.CustomBuffer arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.CustomBuffer.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddressSafe(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress0, java.nio.ByteBuffer.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddressSafe(java.nio.ShortBuffer arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.nio.ShortBuffer.position, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddressSafe(java.nio.CharBuffer arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.nio.CharBuffer.position, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddressSafe(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.nio.IntBuffer.position, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddressSafe(java.nio.FloatBuffer arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.nio.FloatBuffer.position, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddressSafe(java.nio.LongBuffer arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.nio.LongBuffer.position, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddressSafe(java.nio.DoubleBuffer arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.nio.DoubleBuffer.position, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memAddressSafe(org.lwjgl.system.Pointer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Pointer.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.nio.ByteBuffer memByteBuffer(long arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.wrap, java.nio.ByteBuffer.order
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.MemoryUtil.BUFFER_BYTE, org.lwjgl.system.MemoryUtil.NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer memByteBufferSafe(long arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.MemoryUtil.wrap, java.nio.ByteBuffer.order
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_BYTE, org.lwjgl.system.MemoryUtil.NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ShortBuffer memShortBuffer(long arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.wrap
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.MemoryUtil.BUFFER_SHORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ShortBuffer memShortBufferSafe(long arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.wrap
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_SHORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.CharBuffer memCharBuffer(long arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.wrap
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.MemoryUtil.BUFFER_CHAR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.CharBuffer memCharBufferSafe(long arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.wrap
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_CHAR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.IntBuffer memIntBuffer(long arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.wrap
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.MemoryUtil.BUFFER_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.IntBuffer memIntBufferSafe(long arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.wrap
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.LongBuffer memLongBuffer(long arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.wrap
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.MemoryUtil.BUFFER_LONG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.LongBuffer memLongBufferSafe(long arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.wrap
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_LONG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.FloatBuffer memFloatBuffer(long arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.wrap
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.MemoryUtil.BUFFER_FLOAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.FloatBuffer memFloatBufferSafe(long arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.wrap
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_FLOAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.DoubleBuffer memDoubleBuffer(long arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.wrap
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.MemoryUtil.BUFFER_DOUBLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.DoubleBuffer memDoubleBufferSafe(long arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.wrap
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_DOUBLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.PointerBuffer memPointerBuffer(long arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.Pointer$Default.wrap
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.PointerBuffer memPointerBufferSafe(long arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Pointer$Default.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer memDuplicate(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.duplicate, java.nio.ByteBuffer.order
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_BYTE, org.lwjgl.system.MemoryUtil.PARENT_BYTE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ShortBuffer memDuplicate(java.nio.ShortBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.duplicate
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_SHORT, org.lwjgl.system.MemoryUtil.PARENT_SHORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.CharBuffer memDuplicate(java.nio.CharBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.duplicate
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_CHAR, org.lwjgl.system.MemoryUtil.PARENT_CHAR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.IntBuffer memDuplicate(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.duplicate
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_INT, org.lwjgl.system.MemoryUtil.PARENT_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.LongBuffer memDuplicate(java.nio.LongBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.duplicate
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_LONG, org.lwjgl.system.MemoryUtil.PARENT_LONG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.FloatBuffer memDuplicate(java.nio.FloatBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.duplicate
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_FLOAT, org.lwjgl.system.MemoryUtil.PARENT_FLOAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.DoubleBuffer memDuplicate(java.nio.DoubleBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.duplicate
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_DOUBLE, org.lwjgl.system.MemoryUtil.PARENT_DOUBLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer memSlice(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress0, java.nio.ByteBuffer.position, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.slice, java.nio.ByteBuffer.order
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_BYTE, org.lwjgl.system.MemoryUtil.PARENT_BYTE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ShortBuffer memSlice(java.nio.ShortBuffer arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.nio.ShortBuffer.position, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address, java.nio.ShortBuffer.remaining, org.lwjgl.system.MemoryUtil.slice
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_SHORT, org.lwjgl.system.MemoryUtil.PARENT_SHORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.CharBuffer memSlice(java.nio.CharBuffer arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.nio.CharBuffer.position, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address, java.nio.CharBuffer.remaining, org.lwjgl.system.MemoryUtil.slice
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_CHAR, org.lwjgl.system.MemoryUtil.PARENT_CHAR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.IntBuffer memSlice(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.nio.IntBuffer.position, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address, java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.slice
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_INT, org.lwjgl.system.MemoryUtil.PARENT_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.LongBuffer memSlice(java.nio.LongBuffer arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.nio.LongBuffer.position, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address, java.nio.LongBuffer.remaining, org.lwjgl.system.MemoryUtil.slice
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_LONG, org.lwjgl.system.MemoryUtil.PARENT_LONG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.FloatBuffer memSlice(java.nio.FloatBuffer arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.nio.FloatBuffer.position, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address, java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.slice
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_FLOAT, org.lwjgl.system.MemoryUtil.PARENT_FLOAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.DoubleBuffer memSlice(java.nio.DoubleBuffer arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.nio.DoubleBuffer.position, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.address, java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.slice
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_DOUBLE, org.lwjgl.system.MemoryUtil.PARENT_DOUBLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer memSlice(java.nio.ByteBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 46
        // Вызовы методов: java.nio.ByteBuffer.position, java.nio.ByteBuffer.limit, java.lang.IllegalArgumentException.<init>, java.nio.ByteBuffer.capacity, org.lwjgl.system.MemoryUtil.memAddress0
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_BYTE, org.lwjgl.system.MemoryUtil.PARENT_BYTE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ShortBuffer memSlice(java.nio.ShortBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 43
        // Вызовы методов: java.nio.ShortBuffer.position, java.nio.ShortBuffer.limit, java.lang.IllegalArgumentException.<init>, java.nio.ShortBuffer.capacity, org.lwjgl.system.MemoryUtil.memAddress0
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_SHORT, org.lwjgl.system.MemoryUtil.PARENT_SHORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.CharBuffer memSlice(java.nio.CharBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 43
        // Вызовы методов: java.nio.CharBuffer.position, java.nio.CharBuffer.limit, java.lang.IllegalArgumentException.<init>, java.nio.CharBuffer.capacity, org.lwjgl.system.MemoryUtil.memAddress0
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_CHAR, org.lwjgl.system.MemoryUtil.PARENT_CHAR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.IntBuffer memSlice(java.nio.IntBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 43
        // Вызовы методов: java.nio.IntBuffer.position, java.nio.IntBuffer.limit, java.lang.IllegalArgumentException.<init>, java.nio.IntBuffer.capacity, org.lwjgl.system.MemoryUtil.memAddress0
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_INT, org.lwjgl.system.MemoryUtil.PARENT_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.LongBuffer memSlice(java.nio.LongBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 43
        // Вызовы методов: java.nio.LongBuffer.position, java.nio.LongBuffer.limit, java.lang.IllegalArgumentException.<init>, java.nio.LongBuffer.capacity, org.lwjgl.system.MemoryUtil.memAddress0
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_LONG, org.lwjgl.system.MemoryUtil.PARENT_LONG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.FloatBuffer memSlice(java.nio.FloatBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 43
        // Вызовы методов: java.nio.FloatBuffer.position, java.nio.FloatBuffer.limit, java.lang.IllegalArgumentException.<init>, java.nio.FloatBuffer.capacity, org.lwjgl.system.MemoryUtil.memAddress0
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_FLOAT, org.lwjgl.system.MemoryUtil.PARENT_FLOAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.DoubleBuffer memSlice(java.nio.DoubleBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 43
        // Вызовы методов: java.nio.DoubleBuffer.position, java.nio.DoubleBuffer.limit, java.lang.IllegalArgumentException.<init>, java.nio.DoubleBuffer.capacity, org.lwjgl.system.MemoryUtil.memAddress0
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_DOUBLE, org.lwjgl.system.MemoryUtil.PARENT_DOUBLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.CustomBuffer memSlice(org.lwjgl.system.CustomBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.CustomBuffer.slice
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void memSet(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memSet(java.nio.ShortBuffer arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ShortBuffer.remaining, org.lwjgl.system.APIUtil.apiGetBytes, org.lwjgl.system.MemoryUtil.memSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memSet(java.nio.CharBuffer arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.CharBuffer.remaining, org.lwjgl.system.APIUtil.apiGetBytes, org.lwjgl.system.MemoryUtil.memSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memSet(java.nio.IntBuffer arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.IntBuffer.remaining, org.lwjgl.system.APIUtil.apiGetBytes, org.lwjgl.system.MemoryUtil.memSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memSet(java.nio.LongBuffer arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.LongBuffer.remaining, org.lwjgl.system.APIUtil.apiGetBytes, org.lwjgl.system.MemoryUtil.memSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memSet(java.nio.FloatBuffer arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.FloatBuffer.remaining, org.lwjgl.system.APIUtil.apiGetBytes, org.lwjgl.system.MemoryUtil.memSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memSet(java.nio.DoubleBuffer arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.DoubleBuffer.remaining, org.lwjgl.system.APIUtil.apiGetBytes, org.lwjgl.system.MemoryUtil.memSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memSet(org.lwjgl.system.CustomBuffer arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.CustomBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.CustomBuffer.sizeof, org.lwjgl.system.MemoryUtil.memSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memSet(org.lwjgl.system.Struct arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.Struct.sizeof, org.lwjgl.system.MemoryUtil.memSet
        // Доступ к полям: org.lwjgl.system.Struct.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memCopy(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.MultiReleaseMemCopy.copy
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memCopy(java.nio.ShortBuffer arg0, java.nio.ShortBuffer arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.nio.ShortBuffer.remaining, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.APIUtil.apiGetBytes, org.lwjgl.system.MultiReleaseMemCopy.copy
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memCopy(java.nio.CharBuffer arg0, java.nio.CharBuffer arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.nio.CharBuffer.remaining, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.APIUtil.apiGetBytes, org.lwjgl.system.MultiReleaseMemCopy.copy
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memCopy(java.nio.IntBuffer arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.APIUtil.apiGetBytes, org.lwjgl.system.MultiReleaseMemCopy.copy
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memCopy(java.nio.LongBuffer arg0, java.nio.LongBuffer arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.nio.LongBuffer.remaining, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.APIUtil.apiGetBytes, org.lwjgl.system.MultiReleaseMemCopy.copy
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memCopy(java.nio.FloatBuffer arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.APIUtil.apiGetBytes, org.lwjgl.system.MultiReleaseMemCopy.copy
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memCopy(java.nio.DoubleBuffer arg0, java.nio.DoubleBuffer arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.APIUtil.apiGetBytes, org.lwjgl.system.MultiReleaseMemCopy.copy
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memCopy(org.lwjgl.system.CustomBuffer arg0, org.lwjgl.system.CustomBuffer arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.system.CustomBuffer.remaining, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.lang.Integer.toUnsignedLong, org.lwjgl.system.CustomBuffer.sizeof
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memCopy(org.lwjgl.system.Struct arg0, org.lwjgl.system.Struct arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Struct.sizeof, org.lwjgl.system.MultiReleaseMemCopy.copy
        // Доступ к полям: org.lwjgl.system.Struct.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memSet(long arg0, int arg1, long arg2) {
        // Байткод инструкций: 128
        // Числовые константы: 256, -1, -1
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.lwjgl.system.libc.LibCString.nmemset, sun.misc.Unsafe.getLong, java.lang.Math.max, org.lwjgl.system.MemoryUtil$NativeShift.left и другие...
        // Доступ к полям: org.lwjgl.system.Checks.DEBUG, org.lwjgl.system.MemoryUtil.FILL_PATTERN, org.lwjgl.system.MemoryUtil.UNSAFE, org.lwjgl.system.MemoryUtil.SHIFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static long merge(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void memCopy(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.lwjgl.system.MultiReleaseMemCopy.copy
        // Доступ к полям: org.lwjgl.system.Checks.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void memCopyAligned(long arg0, long arg1, int arg2) {
        // Байткод инструкций: 58
        // Числовые константы: -1
        // Вызовы методов: sun.misc.Unsafe.getLong, sun.misc.Unsafe.putLong, org.lwjgl.system.MemoryUtil$NativeShift.right, org.lwjgl.system.MemoryUtil.merge и другие...
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE, org.lwjgl.system.MemoryUtil.SHIFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean memGetBoolean(long arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: sun.misc.Unsafe.getByte
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static byte memGetByte(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: sun.misc.Unsafe.getByte
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static short memGetShort(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: sun.misc.Unsafe.getShort
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int memGetInt(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: sun.misc.Unsafe.getInt
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long memGetLong(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: sun.misc.Unsafe.getLong
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static float memGetFloat(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: sun.misc.Unsafe.getFloat
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static double memGetDouble(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: sun.misc.Unsafe.getDouble
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static long memGetCLong(long arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: sun.misc.Unsafe.getLong, sun.misc.Unsafe.getInt
        // Доступ к полям: org.lwjgl.system.Pointer.CLONG_SIZE, org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long memGetAddress(long arg0) {
        // Байткод инструкций: 17
        // Числовые константы: 4294967295
        // Вызовы методов: sun.misc.Unsafe.getLong, sun.misc.Unsafe.getInt
        // Доступ к полям: org.lwjgl.system.Pointer.BITS64, org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void memPutByte(long arg0, byte arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: sun.misc.Unsafe.putByte
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memPutShort(long arg0, short arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: sun.misc.Unsafe.putShort
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memPutInt(long arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: sun.misc.Unsafe.putInt
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memPutLong(long arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: sun.misc.Unsafe.putLong
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memPutFloat(long arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: sun.misc.Unsafe.putFloat
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memPutDouble(long arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: sun.misc.Unsafe.putDouble
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memPutCLong(long arg0, long arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: sun.misc.Unsafe.putLong, sun.misc.Unsafe.putInt
        // Доступ к полям: org.lwjgl.system.Pointer.CLONG_SIZE, org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void memPutAddress(long arg0, long arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: sun.misc.Unsafe.putLong, sun.misc.Unsafe.putInt
        // Доступ к полям: org.lwjgl.system.Pointer.BITS64, org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native java.lang.Object memGlobalRefToObject(long arg0);

    public static long memNewGlobalRef(java.lang.Object arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.system.jni.JNINativeInterface.NewGlobalRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void memDeleteGlobalRef(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.system.jni.JNINativeInterface.DeleteGlobalRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long memNewWeakGlobalRef(java.lang.Object arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.system.jni.JNINativeInterface.NewWeakGlobalRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void memDeleteWeakGlobalRef(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.system.jni.JNINativeInterface.DeleteWeakGlobalRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.nio.ByteBuffer memASCII(java.lang.CharSequence arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer memASCIISafe(java.lang.CharSequence arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer memASCII(java.lang.CharSequence arg0, boolean arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memLengthASCII, org.lwjgl.system.MemoryUtil.nmemAlloc, org.lwjgl.system.MemoryUtil.encodeASCII, org.lwjgl.system.MemoryUtil.wrap, java.nio.ByteBuffer.order
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_BYTE, org.lwjgl.system.MemoryUtil.NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer memASCIISafe(java.lang.CharSequence arg0, boolean arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int memASCII(java.lang.CharSequence arg0, boolean arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.MemoryUtil.encodeASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int memASCII(java.lang.CharSequence arg0, boolean arg1, java.nio.ByteBuffer arg2, int arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.MemoryUtil.encodeASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int encodeASCII(java.lang.CharSequence arg0, boolean arg1, long arg2) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, sun.misc.Unsafe.putByte
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int memLengthASCII(java.lang.CharSequence arg0, boolean arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.CharSequence.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.nio.ByteBuffer memUTF8(java.lang.CharSequence arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memUTF8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer memUTF8Safe(java.lang.CharSequence arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memUTF8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer memUTF8(java.lang.CharSequence arg0, boolean arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memLengthUTF8, org.lwjgl.system.MemoryUtil.nmemAlloc, org.lwjgl.system.MemoryUtil.encodeUTF8, org.lwjgl.system.MemoryUtil.wrap, java.nio.ByteBuffer.order
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_BYTE, org.lwjgl.system.MemoryUtil.NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer memUTF8Safe(java.lang.CharSequence arg0, boolean arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memUTF8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int memUTF8(java.lang.CharSequence arg0, boolean arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.MemoryUtil.encodeUTF8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int memUTF8(java.lang.CharSequence arg0, boolean arg1, java.nio.ByteBuffer arg2, int arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.MemoryUtil.encodeUTF8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int encodeUTF8(java.lang.CharSequence arg0, boolean arg1, long arg2) {
        // Байткод инструкций: 170
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, sun.misc.Unsafe.putByte, java.lang.Character.isHighSurrogate, java.lang.Character.toCodePoint и другие...
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int memLengthUTF8(java.lang.CharSequence arg0, boolean arg1) {
        // Байткод инструкций: 61
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, org.lwjgl.system.MemoryUtil.encodeUTF8LengthSlow и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int encodeUTF8LengthSlow(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 43
        // Числовые константы: 55296, 57343
        // Вызовы методов: java.lang.CharSequence.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.nio.ByteBuffer memUTF16(java.lang.CharSequence arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memUTF16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer memUTF16Safe(java.lang.CharSequence arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memUTF16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer memUTF16(java.lang.CharSequence arg0, boolean arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memLengthUTF16, org.lwjgl.system.MemoryUtil.nmemAlloc, org.lwjgl.system.MemoryUtil.encodeUTF16, org.lwjgl.system.MemoryUtil.wrap, java.nio.ByteBuffer.order
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_BYTE, org.lwjgl.system.MemoryUtil.NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer memUTF16Safe(java.lang.CharSequence arg0, boolean arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memUTF16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int memUTF16(java.lang.CharSequence arg0, boolean arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.MemoryUtil.encodeUTF16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int memUTF16(java.lang.CharSequence arg0, boolean arg1, java.nio.ByteBuffer arg2, int arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.MemoryUtil.encodeUTF16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int encodeUTF16(java.lang.CharSequence arg0, boolean arg1, long arg2) {
        // Байткод инструкций: 41
        // Числовые константы: 2, 2
        // Вызовы методов: java.lang.CharSequence.length, java.lang.Integer.toUnsignedLong, java.lang.CharSequence.charAt, sun.misc.Unsafe.putShort
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int memLengthUTF16(java.lang.CharSequence arg0, boolean arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.CharSequence.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int memLengthNT1(long arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.strlen64NT1, org.lwjgl.system.MemoryUtil.strlen32NT1
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.Pointer.BITS64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int strlen64NT1(long arg0, int arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: sun.misc.Unsafe.getByte, sun.misc.Unsafe.getLong, org.lwjgl.system.MathUtil.mathHasZeroByte и другие...
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int strlen32NT1(long arg0, int arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: sun.misc.Unsafe.getByte, sun.misc.Unsafe.getInt, org.lwjgl.system.MathUtil.mathHasZeroByte и другие...
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int memLengthNT1(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memLengthNT1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int memLengthNT2(long arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.strlen64NT2, org.lwjgl.system.MemoryUtil.strlen32NT2
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.Pointer.BITS64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int strlen64NT2(long arg0, int arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: sun.misc.Unsafe.getShort, sun.misc.Unsafe.getLong, org.lwjgl.system.MathUtil.mathHasZeroShort и другие...
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int strlen32NT2(long arg0, int arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: sun.misc.Unsafe.getShort, sun.misc.Unsafe.getInt, org.lwjgl.system.MathUtil.mathHasZeroShort и другие...
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int memLengthNT2(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memLengthNT2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.nio.ByteBuffer memByteBufferNT1(long arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 2147483647
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memLengthNT1, org.lwjgl.system.MemoryUtil.memByteBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer memByteBufferNT1(long arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memLengthNT1, org.lwjgl.system.MemoryUtil.memByteBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer memByteBufferNT1Safe(long arg0) {
        // Байткод инструкций: 14
        // Числовые константы: 2147483647
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memLengthNT1, org.lwjgl.system.MemoryUtil.memByteBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer memByteBufferNT1Safe(long arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memLengthNT1, org.lwjgl.system.MemoryUtil.memByteBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer memByteBufferNT2(long arg0) {
        // Байткод инструкций: 4
        // Числовые константы: 2147483646
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memByteBufferNT2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer memByteBufferNT2(long arg0, int arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "The maximum length must be an ..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.lwjgl.system.MemoryUtil.memLengthNT2, org.lwjgl.system.MemoryUtil.memByteBuffer
        // Доступ к полям: org.lwjgl.system.Checks.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer memByteBufferNT2Safe(long arg0) {
        // Байткод инструкций: 12
        // Числовые константы: 2147483646
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memByteBufferNT2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer memByteBufferNT2Safe(long arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memByteBufferNT2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String memASCII(long arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 2147483647
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memLengthNT1, org.lwjgl.system.MemoryUtil.memASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String memASCII(long arg0, int arg1) {
        // Байткод инструкций: 33
        // Строковые константы: ""
        // Вызовы методов: java.lang.ThreadLocal.get, org.lwjgl.system.MemoryUtil.memByteBuffer, java.nio.ByteBuffer.get, java.lang.String.<init>
        // Доступ к полям: org.lwjgl.system.MemoryUtil.ARRAY_TLC_SIZE, org.lwjgl.system.MemoryUtil.ARRAY_TLC_BYTE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String memASCII(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String memASCIISafe(long arg0) {
        // Байткод инструкций: 14
        // Числовые константы: 2147483647
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memLengthNT1, org.lwjgl.system.MemoryUtil.memASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String memASCIISafe(long arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String memASCIISafe(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String memASCII(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.MemoryUtil.memASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String memASCII(java.nio.ByteBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.MemoryUtil.memASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String memUTF8(long arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 2147483647
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memLengthNT1, org.lwjgl.system.MultiReleaseTextDecoding.decodeUTF8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String memUTF8(long arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MultiReleaseTextDecoding.decodeUTF8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String memUTF8(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.system.MultiReleaseTextDecoding.decodeUTF8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String memUTF8Safe(long arg0) {
        // Байткод инструкций: 14
        // Числовые константы: 2147483647
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memLengthNT1, org.lwjgl.system.MultiReleaseTextDecoding.decodeUTF8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String memUTF8Safe(long arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MultiReleaseTextDecoding.decodeUTF8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String memUTF8Safe(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.system.MultiReleaseTextDecoding.decodeUTF8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String memUTF8(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.MultiReleaseTextDecoding.decodeUTF8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String memUTF8(java.nio.ByteBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.MultiReleaseTextDecoding.decodeUTF8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String memUTF16(long arg0) {
        // Байткод инструкций: 8
        // Числовые константы: 2147483646
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memLengthNT2, org.lwjgl.system.MemoryUtil.memUTF16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String memUTF16(long arg0, int arg1) {
        // Байткод инструкций: 67
        // Строковые константы: ""
        // Вызовы методов: java.lang.ThreadLocal.get, org.lwjgl.system.MemoryUtil.memByteBuffer, java.nio.ByteBuffer.get, java.lang.String.<init>, org.lwjgl.system.MemoryUtil.memCharBuffer и другие...
        // Доступ к полям: org.lwjgl.system.Checks.DEBUG, org.lwjgl.system.MemoryUtil.ARRAY_TLC_SIZE, org.lwjgl.system.MemoryUtil.ARRAY_TLC_BYTE, org.lwjgl.system.MemoryUtil.UTF16, org.lwjgl.system.MemoryUtil.ARRAY_TLC_CHAR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String memUTF16(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memUTF16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String memUTF16Safe(long arg0) {
        // Байткод инструкций: 16
        // Числовые константы: 2147483646
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memLengthNT2, org.lwjgl.system.MemoryUtil.memUTF16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String memUTF16Safe(long arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memUTF16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String memUTF16Safe(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memUTF16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String memUTF16(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.MemoryUtil.memUTF16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String memUTF16(java.nio.ByteBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.MemoryUtil.memUTF16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static sun.misc.Unsafe getUnsafeInstance() {
        // Байткод инструкций: 57
        // Строковые константы: "LWJGL requires sun.misc.Unsafe..."
        // Вызовы методов: java.lang.Class.getDeclaredFields, java.lang.reflect.Field.getType, java.lang.Object.equals, java.lang.reflect.Field.getModifiers, java.lang.reflect.Modifier.isStatic и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static long getAddressOffset() {
        // Байткод инструкций: 33
        // Числовые константы: -2401053090268712947, 4294967295, 8, 8
        // Вызовы методов: org.lwjgl.system.jni.JNINativeInterface.NewDirectByteBuffer, java.util.Objects.requireNonNull, sun.misc.Unsafe.getLong
        // Доступ к полям: org.lwjgl.system.Pointer.BITS32, org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long getIntFieldOffset(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 17
        // Числовые константы: 4, 4
        // Вызовы методов: sun.misc.Unsafe.getInt
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long getMarkOffset() {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.jni.JNINativeInterface.NewDirectByteBuffer, java.util.Objects.requireNonNull, org.lwjgl.system.MemoryUtil.getIntFieldOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long getPositionOffset() {
        // Байткод инструкций: 14
        // Числовые константы: -1, 219540062, 16435934, 16435934
        // Вызовы методов: org.lwjgl.system.jni.JNINativeInterface.NewDirectByteBuffer, java.util.Objects.requireNonNull, java.nio.ByteBuffer.position, org.lwjgl.system.MemoryUtil.getIntFieldOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long getLimitOffset() {
        // Байткод инструкций: 14
        // Числовые константы: -1, 219540062, 16435934, 16435934
        // Вызовы методов: org.lwjgl.system.jni.JNINativeInterface.NewDirectByteBuffer, java.util.Objects.requireNonNull, java.nio.ByteBuffer.limit, org.lwjgl.system.MemoryUtil.getIntFieldOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long getCapacityOffset() {
        // Байткод инструкций: 14
        // Числовые константы: -1, 219540062, 219540062
        // Вызовы методов: org.lwjgl.system.jni.JNINativeInterface.NewDirectByteBuffer, java.util.Objects.requireNonNull, java.nio.ByteBuffer.limit, org.lwjgl.system.MemoryUtil.getIntFieldOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long getParentOffset(int arg0, java.nio.Buffer arg1, java.util.function.Function arg2) {
        // Байткод инструкций: 54
        // Вызовы методов: java.util.function.Function.apply, sun.misc.Unsafe.getInt, sun.misc.Unsafe.getLong, java.lang.IllegalStateException.<init> и другие...
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static java.nio.Buffer wrap(java.lang.Class arg0, long arg1, int arg2) {
        // Байткод инструкций: 38
        // Вызовы методов: sun.misc.Unsafe.allocateInstance, java.lang.UnsupportedOperationException.<init>, sun.misc.Unsafe.putLong, sun.misc.Unsafe.putInt
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE, org.lwjgl.system.MemoryUtil.ADDRESS, org.lwjgl.system.MemoryUtil.MARK, org.lwjgl.system.MemoryUtil.LIMIT, org.lwjgl.system.MemoryUtil.CAPACITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.nio.Buffer slice(java.lang.Class arg0, java.nio.Buffer arg1, long arg2, int arg3, long arg4) {
        // Байткод инструкций: 46
        // Вызовы методов: sun.misc.Unsafe.allocateInstance, java.lang.UnsupportedOperationException.<init>, sun.misc.Unsafe.putLong, sun.misc.Unsafe.putInt, sun.misc.Unsafe.getObject
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE, org.lwjgl.system.MemoryUtil.ADDRESS, org.lwjgl.system.MemoryUtil.MARK, org.lwjgl.system.MemoryUtil.LIMIT, org.lwjgl.system.MemoryUtil.CAPACITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.nio.Buffer duplicate(java.lang.Class arg0, java.nio.Buffer arg1, long arg2) {
        // Байткод инструкций: 66
        // Вызовы методов: sun.misc.Unsafe.allocateInstance, java.lang.UnsupportedOperationException.<init>, sun.misc.Unsafe.getLong, sun.misc.Unsafe.putLong, sun.misc.Unsafe.getInt и другие...
        // Доступ к полям: org.lwjgl.system.MemoryUtil.UNSAFE, org.lwjgl.system.MemoryUtil.ADDRESS, org.lwjgl.system.MemoryUtil.MARK, org.lwjgl.system.MemoryUtil.POSITION, org.lwjgl.system.MemoryUtil.LIMIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.nio.ByteBuffer lambda$static$2(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.ByteBuffer.duplicate, java.nio.ByteBuffer.order
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static char[] lambda$static$1() {
        // Байткод инструкций: 3
        // Доступ к полям: org.lwjgl.system.MemoryUtil.ARRAY_TLC_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static byte[] lambda$static$0() {
        // Байткод инструкций: 3
        // Доступ к полям: org.lwjgl.system.MemoryUtil.ARRAY_TLC_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
