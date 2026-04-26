package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/PlatformDependent0.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class PlatformDependent0 {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final long ADDRESS_FIELD_OFFSET;
    private static final long BYTE_ARRAY_BASE_OFFSET;
    private static final java.lang.reflect.Constructor DIRECT_BUFFER_CONSTRUCTOR;
    private static final java.lang.Throwable EXPLICIT_NO_UNSAFE_CAUSE;
    private static final java.lang.reflect.Method ALLOCATE_ARRAY_METHOD;
    private static final int JAVA_VERSION;
    private static final boolean IS_ANDROID;
    private static final java.lang.Throwable UNSAFE_UNAVAILABILITY_CAUSE;
    private static final java.lang.Object INTERNAL_UNSAFE;
    private static final boolean IS_EXPLICIT_TRY_REFLECTION_SET_ACCESSIBLE;
    static final sun.misc.Unsafe UNSAFE;
    static final int HASH_CODE_ASCII_SEED = -1028477387;
    static final int HASH_CODE_C1 = -862048943;
    static final int HASH_CODE_C2 = 461845907;
    private static final long UNSAFE_COPY_THRESHOLD = 1048576;
    private static final boolean UNALIGNED;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    static boolean isExplicitNoUnsafe() {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.EXPLICIT_NO_UNSAFE_CAUSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.Throwable explicitNoUnsafeCause0() {
        // Байткод инструкций: 56
        // Строковые константы: "io.netty.noUnsafe", "-Dio.netty.noUnsafe: {}", "sun.misc.Unsafe: unavailable (..." и еще 6
        // Вызовы методов: io.netty.util.internal.SystemPropertyUtil.getBoolean, java.lang.Boolean.valueOf, io.netty.util.internal.logging.InternalLogger.debug, java.lang.UnsupportedOperationException.<init>, io.netty.util.internal.SystemPropertyUtil.contains и другие...
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean isUnaligned() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNALIGNED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean hasUnsafe() {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.lang.Throwable getUnsafeUnavailabilityCause() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE_UNAVAILABILITY_CAUSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean unalignedAccess() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNALIGNED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void throwException(java.lang.Throwable arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "cause"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, sun.misc.Unsafe.throwException
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean hasDirectBufferNoCleanerConstructor() {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.DIRECT_BUFFER_CONSTRUCTOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.nio.ByteBuffer reallocateDirectNoCleaner(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.directBufferAddress, sun.misc.Unsafe.reallocateMemory, io.netty.util.internal.PlatformDependent0.newDirectBuffer
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.nio.ByteBuffer allocateDirectNoCleaner(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: sun.misc.Unsafe.allocateMemory, io.netty.util.internal.PlatformDependent0.newDirectBuffer
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean hasAllocateArrayMethod() {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.ALLOCATE_ARRAY_METHOD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static byte[] allocateUninitializedArray(int arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.reflect.Method.invoke, java.lang.Error.<init>
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.ALLOCATE_ARRAY_METHOD, io.netty.util.internal.PlatformDependent0.INTERNAL_UNSAFE, java.lang.Byte.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.nio.ByteBuffer newDirectBuffer(long arg0, int arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "capacity"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkPositiveOrZero, java.lang.Long.valueOf, java.lang.Integer.valueOf, java.lang.reflect.Constructor.newInstance, java.lang.Error.<init>
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.DIRECT_BUFFER_CONSTRUCTOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long directBufferAddress(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.getLong
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.ADDRESS_FIELD_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long byteArrayBaseOffset() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.BYTE_ARRAY_BASE_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static java.lang.Object getObject(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: sun.misc.Unsafe.getObject
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int getInt(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: sun.misc.Unsafe.getInt
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static long getLong(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: sun.misc.Unsafe.getLong
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long objectFieldOffset(java.lang.reflect.Field arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: sun.misc.Unsafe.objectFieldOffset
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static byte getByte(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: sun.misc.Unsafe.getByte
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static short getShort(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: sun.misc.Unsafe.getShort
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int getInt(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: sun.misc.Unsafe.getInt
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static long getLong(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: sun.misc.Unsafe.getLong
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static byte getByte(byte[] arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: sun.misc.Unsafe.getByte
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE, io.netty.util.internal.PlatformDependent0.BYTE_ARRAY_BASE_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static short getShort(byte[] arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: sun.misc.Unsafe.getShort
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE, io.netty.util.internal.PlatformDependent0.BYTE_ARRAY_BASE_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int getInt(byte[] arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: sun.misc.Unsafe.getInt
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE, io.netty.util.internal.PlatformDependent0.BYTE_ARRAY_BASE_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static long getLong(byte[] arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: sun.misc.Unsafe.getLong
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE, io.netty.util.internal.PlatformDependent0.BYTE_ARRAY_BASE_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static void putByte(long arg0, byte arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: sun.misc.Unsafe.putByte
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void putShort(long arg0, short arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: sun.misc.Unsafe.putShort
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void putInt(long arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: sun.misc.Unsafe.putInt
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void putLong(long arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: sun.misc.Unsafe.putLong
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void putByte(byte[] arg0, int arg1, byte arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: sun.misc.Unsafe.putByte
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE, io.netty.util.internal.PlatformDependent0.BYTE_ARRAY_BASE_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void putShort(byte[] arg0, int arg1, short arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: sun.misc.Unsafe.putShort
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE, io.netty.util.internal.PlatformDependent0.BYTE_ARRAY_BASE_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void putInt(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: sun.misc.Unsafe.putInt
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE, io.netty.util.internal.PlatformDependent0.BYTE_ARRAY_BASE_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void putLong(byte[] arg0, int arg1, long arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: sun.misc.Unsafe.putLong
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE, io.netty.util.internal.PlatformDependent0.BYTE_ARRAY_BASE_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void copyMemory(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 29
        // Числовые константы: 1048576
        // Вызовы методов: java.lang.Math.min, sun.misc.Unsafe.copyMemory
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void copyMemory(java.lang.Object arg0, long arg1, java.lang.Object arg2, long arg3, long arg4) {
        // Байткод инструкций: 31
        // Числовые константы: 1048576
        // Вызовы методов: java.lang.Math.min, sun.misc.Unsafe.copyMemory
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setMemory(long arg0, long arg1, byte arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: sun.misc.Unsafe.setMemory
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setMemory(java.lang.Object arg0, long arg1, long arg2, byte arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: sun.misc.Unsafe.setMemory
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean equals(byte[] arg0, int arg1, byte[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 135
        // Числовые константы: 8, 8, 8, 8
        // Вызовы методов: sun.misc.Unsafe.getLong, sun.misc.Unsafe.getInt, sun.misc.Unsafe.getChar и другие...
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.BYTE_ARRAY_BASE_OFFSET, io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int equalsConstantTime(byte[] arg0, int arg1, byte[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 256
        // Числовые константы: 8, 8, 8, 8, 3 и еще 3
        // Вызовы методов: sun.misc.Unsafe.getLong, sun.misc.Unsafe.getInt, sun.misc.Unsafe.getChar, sun.misc.Unsafe.getByte, io.netty.util.internal.ConstantTimeUtils.equalsConstantTime и другие...
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.BYTE_ARRAY_BASE_OFFSET, io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean isZero(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 97
        // Числовые константы: 8, 8
        // Вызовы методов: sun.misc.Unsafe.getLong, sun.misc.Unsafe.getInt, sun.misc.Unsafe.getChar и другие...
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.BYTE_ARRAY_BASE_OFFSET, io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int hashCodeAscii(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 173
        // Числовые константы: -1028477387, 8, 8, -862048943, 461845907 и еще 12
        // Вызовы методов: sun.misc.Unsafe.getLong, io.netty.util.internal.PlatformDependent0.hashCodeAsciiCompute, sun.misc.Unsafe.getByte, io.netty.util.internal.PlatformDependent0.hashCodeAsciiSanitize, sun.misc.Unsafe.getShort и другие...
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.BYTE_ARRAY_BASE_OFFSET, io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int hashCodeAsciiCompute(long arg0, int arg1) {
        // Байткод инструкций: 17
        // Числовые константы: -862048943, 461845907, 2242545357458243584
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.hashCodeAsciiSanitize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int hashCodeAsciiSanitize(int arg0) {
        // Байткод инструкций: 4
        // Числовые константы: 522133279
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int hashCodeAsciiSanitize(short arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int hashCodeAsciiSanitize(byte arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.lang.ClassLoader getClassLoader(java.lang.Class arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.System.getSecurityManager, java.lang.Class.getClassLoader, io.netty.util.internal.PlatformDependent0$8.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.ClassLoader getContextClassLoader() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.System.getSecurityManager, java.lang.Thread.currentThread, java.lang.Thread.getContextClassLoader, io.netty.util.internal.PlatformDependent0$9.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.ClassLoader getSystemClassLoader() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.System.getSecurityManager, java.lang.ClassLoader.getSystemClassLoader, io.netty.util.internal.PlatformDependent0$10.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int addressSize() {
        // Байткод инструкций: 3
        // Вызовы методов: sun.misc.Unsafe.addressSize
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static long allocateMemory(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: sun.misc.Unsafe.allocateMemory
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static void freeMemory(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: sun.misc.Unsafe.freeMemory
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static long reallocateMemory(long arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: sun.misc.Unsafe.reallocateMemory
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static boolean isAndroid() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.IS_ANDROID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isAndroid0() {
        // Байткод инструкций: 15
        // Строковые константы: "java.vm.name", "Dalvik", "Platform: Android"
        // Вызовы методов: io.netty.util.internal.SystemPropertyUtil.get, java.lang.String.equals, io.netty.util.internal.logging.InternalLogger.debug
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean explicitTryReflectionSetAccessible0() {
        // Байткод инструкций: 11
        // Строковые константы: "io.netty.tryReflectionSetAcces..."
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.javaVersion, io.netty.util.internal.SystemPropertyUtil.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isExplicitTryReflectionSetAccessible() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.IS_EXPLICIT_TRY_REFLECTION_SET_ACCESSIBLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int javaVersion() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.JAVA_VERSION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int javaVersion0() {
        // Байткод инструкций: 16
        // Строковые константы: "Java version: {}"
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.isAndroid0, io.netty.util.internal.PlatformDependent0.majorVersionFromJavaSpecificationVersion, java.lang.Integer.valueOf, io.netty.util.internal.logging.InternalLogger.debug
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int majorVersionFromJavaSpecificationVersion() {
        // Байткод инструкций: 5
        // Строковые константы: "java.specification.version", "1.6"
        // Вызовы методов: io.netty.util.internal.SystemPropertyUtil.get, io.netty.util.internal.PlatformDependent0.majorVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int majorVersion(java.lang.String arg0) {
        // Байткод инструкций: 51
        // Строковые константы: "\."
        // Вызовы методов: java.lang.String.split, java.lang.Integer.parseInt, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: io.netty.util.internal.PlatformDependent0.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private PlatformDependent0() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
