package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/PlatformDependent.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class PlatformDependent {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final java.util.regex.Pattern MAX_DIRECT_MEMORY_SIZE_ARG_PATTERN;
    private static final boolean IS_WINDOWS;
    private static final boolean IS_OSX;
    private static final boolean MAYBE_SUPER_USER;
    private static final boolean CAN_ENABLE_TCP_NODELAY_BY_DEFAULT;
    private static final java.lang.Throwable UNSAFE_UNAVAILABILITY_CAUSE;
    private static final boolean DIRECT_BUFFER_PREFERRED;
    private static final long MAX_DIRECT_MEMORY;
    private static final int MPSC_CHUNK_SIZE = 1024;
    private static final int MIN_MAX_MPSC_CAPACITY = 2048;
    private static final int MAX_ALLOWED_MPSC_CAPACITY = 1073741824;
    private static final long BYTE_ARRAY_BASE_OFFSET;
    private static final java.io.File TMPDIR;
    private static final int BIT_MODE;
    private static final java.lang.String NORMALIZED_ARCH;
    private static final java.lang.String NORMALIZED_OS;
    private static final int ADDRESS_SIZE;
    private static final boolean USE_DIRECT_BUFFER_NO_CLEANER;
    private static final java.util.concurrent.atomic.AtomicLong DIRECT_MEMORY_COUNTER;
    private static final long DIRECT_MEMORY_LIMIT;
    private static final io.netty.util.internal.PlatformDependent$ThreadLocalRandomProvider RANDOM_PROVIDER;
    private static final io.netty.util.internal.Cleaner CLEANER;
    private static final int UNINITIALIZED_ARRAY_ALLOCATION_THRESHOLD;
    public static final boolean BIG_ENDIAN_NATIVE_ORDER;
    private static final io.netty.util.internal.Cleaner NOOP;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public static boolean hasDirectBufferNoCleanerConstructor() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.hasDirectBufferNoCleanerConstructor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static byte[] allocateUninitializedArray(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.allocateUninitializedArray
        // Доступ к полям: io.netty.util.internal.PlatformDependent.UNINITIALIZED_ARRAY_ALLOCATION_THRESHOLD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isAndroid() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.isAndroid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isWindows() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.PlatformDependent.IS_WINDOWS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isOsx() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.PlatformDependent.IS_OSX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean maybeSuperUser() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.PlatformDependent.MAYBE_SUPER_USER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int javaVersion() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.javaVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean canEnableTcpNoDelayByDefault() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.PlatformDependent.CAN_ENABLE_TCP_NODELAY_BY_DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean hasUnsafe() {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.util.internal.PlatformDependent.UNSAFE_UNAVAILABILITY_CAUSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.Throwable getUnsafeUnavailabilityCause() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.PlatformDependent.UNSAFE_UNAVAILABILITY_CAUSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isUnaligned() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.isUnaligned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean directBufferPreferred() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.PlatformDependent.DIRECT_BUFFER_PREFERRED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long maxDirectMemory() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.PlatformDependent.MAX_DIRECT_MEMORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.io.File tmpdir() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.PlatformDependent.TMPDIR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int bitMode() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.PlatformDependent.BIT_MODE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int addressSize() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.PlatformDependent.ADDRESS_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long allocateMemory(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.allocateMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void freeMemory(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.freeMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long reallocateMemory(long arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.reallocateMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void throwException(java.lang.Throwable arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.internal.PlatformDependent.hasUnsafe, io.netty.util.internal.PlatformDependent0.throwException, io.netty.util.internal.PlatformDependent.throwException0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void throwException0(java.lang.Throwable arg0) throws java.lang.Throwable {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.concurrent.ConcurrentMap newConcurrentHashMap() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.util.internal.LongCounter newLongCounter() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.util.internal.PlatformDependent.javaVersion, io.netty.util.internal.LongAdderCounter.<init>, io.netty.util.internal.PlatformDependent$AtomicLongCounter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.concurrent.ConcurrentMap newConcurrentHashMap(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.concurrent.ConcurrentMap newConcurrentHashMap(int arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.concurrent.ConcurrentMap newConcurrentHashMap(int arg0, float arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.concurrent.ConcurrentMap newConcurrentHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void freeDirectBuffer(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.Cleaner.freeDirectBuffer
        // Доступ к полям: io.netty.util.internal.PlatformDependent.CLEANER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long directBufferAddress(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.directBufferAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.nio.ByteBuffer directBuffer(long arg0, int arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "sun.misc.Unsafe or java.nio.Di..."
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.hasDirectBufferNoCleanerConstructor, io.netty.util.internal.PlatformDependent0.newDirectBuffer, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getInt(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static byte getByte(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static short getShort(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getInt(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long getLong(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.getLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static byte getByte(byte[] arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static short getShort(byte[] arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getInt(byte[] arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long getLong(byte[] arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.getLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long getLongSafe(byte[] arg0, int arg1) {
        // Байткод инструкций: 167
        // Числовые константы: 255, 255, 255, 255, 255 и еще 9
        // Доступ к полям: io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static int getIntSafe(byte[] arg0, int arg1) {
        // Байткод инструкций: 71
        // Доступ к полям: io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static short getShortSafe(byte[] arg0, int arg1) {
        // Байткод инструкций: 33
        // Доступ к полям: io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int hashCodeAsciiCompute(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 35
        // Числовые константы: -862048943, 461845907, -862048943, 461845907
        // Вызовы методов: io.netty.util.internal.PlatformDependent.hashCodeAsciiSanitizeInt
        // Доступ к полям: io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int hashCodeAsciiSanitizeInt(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.CharSequence.charAt и другие...
        // Доступ к полям: io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int hashCodeAsciiSanitizeShort(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.CharSequence.charAt
        // Доступ к полям: io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int hashCodeAsciiSanitizeByte(char arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void putByte(long arg0, byte arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.putByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void putShort(long arg0, short arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.putShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void putInt(long arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.putInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void putLong(long arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.putLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void putByte(byte[] arg0, int arg1, byte arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.putByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void putShort(byte[] arg0, int arg1, short arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.putShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void putInt(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.putInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void putLong(byte[] arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.putLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyMemory(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.copyMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyMemory(byte[] arg0, int arg1, long arg2, long arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.copyMemory
        // Доступ к полям: io.netty.util.internal.PlatformDependent.BYTE_ARRAY_BASE_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyMemory(long arg0, byte[] arg1, int arg2, long arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.copyMemory
        // Доступ к полям: io.netty.util.internal.PlatformDependent.BYTE_ARRAY_BASE_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setMemory(byte[] arg0, int arg1, long arg2, byte arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.setMemory
        // Доступ к полям: io.netty.util.internal.PlatformDependent.BYTE_ARRAY_BASE_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setMemory(long arg0, long arg1, byte arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.setMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.nio.ByteBuffer allocateDirectNoCleaner(int arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.util.internal.PlatformDependent.incrementMemoryCounter, io.netty.util.internal.PlatformDependent0.allocateDirectNoCleaner, io.netty.util.internal.PlatformDependent.decrementMemoryCounter, io.netty.util.internal.PlatformDependent.throwException
        // Доступ к полям: io.netty.util.internal.PlatformDependent.$assertionsDisabled, io.netty.util.internal.PlatformDependent.USE_DIRECT_BUFFER_NO_CLEANER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer reallocateDirectNoCleaner(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.AssertionError.<init>, java.nio.ByteBuffer.capacity, io.netty.util.internal.PlatformDependent.incrementMemoryCounter, io.netty.util.internal.PlatformDependent0.reallocateDirectNoCleaner, io.netty.util.internal.PlatformDependent.decrementMemoryCounter
        // Доступ к полям: io.netty.util.internal.PlatformDependent.$assertionsDisabled, io.netty.util.internal.PlatformDependent.USE_DIRECT_BUFFER_NO_CLEANER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void freeDirectNoCleaner(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.AssertionError.<init>, java.nio.ByteBuffer.capacity, io.netty.util.internal.PlatformDependent0.directBufferAddress, io.netty.util.internal.PlatformDependent0.freeMemory, io.netty.util.internal.PlatformDependent.decrementMemoryCounter
        // Доступ к полям: io.netty.util.internal.PlatformDependent.$assertionsDisabled, io.netty.util.internal.PlatformDependent.USE_DIRECT_BUFFER_NO_CLEANER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void incrementMemoryCounter(int arg0) {
        // Байткод инструкций: 48
        // Строковые константы: "failed to allocate ", " byte(s) of direct memory (use...", ", max: "
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.util.internal.OutOfDirectMemoryError.<init>
        // Доступ к полям: io.netty.util.internal.PlatformDependent.DIRECT_MEMORY_COUNTER, io.netty.util.internal.PlatformDependent.DIRECT_MEMORY_LIMIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void decrementMemoryCounter(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.addAndGet, java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.util.internal.PlatformDependent.DIRECT_MEMORY_COUNTER, io.netty.util.internal.PlatformDependent.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean useDirectBufferNoCleaner() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.PlatformDependent.USE_DIRECT_BUFFER_NO_CLEANER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean equals(byte[] arg0, int arg1, byte[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.util.internal.PlatformDependent.hasUnsafe, io.netty.util.internal.PlatformDependent0.unalignedAccess, io.netty.util.internal.PlatformDependent.equalsSafe, io.netty.util.internal.PlatformDependent0.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isZero(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.util.internal.PlatformDependent.hasUnsafe, io.netty.util.internal.PlatformDependent0.unalignedAccess, io.netty.util.internal.PlatformDependent.isZeroSafe, io.netty.util.internal.PlatformDependent0.isZero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int equalsConstantTime(byte[] arg0, int arg1, byte[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.util.internal.PlatformDependent.hasUnsafe, io.netty.util.internal.PlatformDependent0.unalignedAccess, io.netty.util.internal.ConstantTimeUtils.equalsConstantTime, io.netty.util.internal.PlatformDependent0.equalsConstantTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int hashCodeAscii(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.util.internal.PlatformDependent.hasUnsafe, io.netty.util.internal.PlatformDependent0.unalignedAccess, io.netty.util.internal.PlatformDependent.hashCodeAsciiSafe, io.netty.util.internal.PlatformDependent0.hashCodeAscii
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int hashCodeAscii(java.lang.CharSequence arg0) {
        // Байткод инструкций: 180
        // Числовые константы: -1028477387, -862048943, 461845907, -862048943, -862048943 и еще 8
        // Вызовы методов: java.lang.CharSequence.length, io.netty.util.internal.PlatformDependent.hashCodeAsciiCompute, java.lang.CharSequence.charAt, io.netty.util.internal.PlatformDependent.hashCodeAsciiSanitizeByte, io.netty.util.internal.PlatformDependent.hashCodeAsciiSanitizeShort и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.util.Queue newMpscQueue() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.util.internal.PlatformDependent$Mpsc.newMpscQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Queue newMpscQueue(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.PlatformDependent$Mpsc.newMpscQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Queue newSpscQueue() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.internal.PlatformDependent.hasUnsafe, io.netty.util.internal.shaded.org.jctools.queues.SpscLinkedQueue.<init>, io.netty.util.internal.shaded.org.jctools.queues.atomic.SpscLinkedAtomicQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Queue newFixedMpscQueue(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.util.internal.PlatformDependent.hasUnsafe, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.<init>, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.ClassLoader getClassLoader(java.lang.Class arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.getClassLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.ClassLoader getContextClassLoader() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.getContextClassLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.ClassLoader getSystemClassLoader() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.util.internal.PlatformDependent0.getSystemClassLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Deque newConcurrentDeque() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.internal.PlatformDependent.javaVersion, java.util.concurrent.LinkedBlockingDeque.<init>, java.util.concurrent.ConcurrentLinkedDeque.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Random threadLocalRandom() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.PlatformDependent$ThreadLocalRandomProvider.current
        // Доступ к полям: io.netty.util.internal.PlatformDependent.RANDOM_PROVIDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isWindows0() {
        // Байткод инструкций: 16
        // Строковые константы: "os.name", "", "win" и еще 1
        // Вызовы методов: io.netty.util.internal.SystemPropertyUtil.get, java.lang.String.toLowerCase, java.lang.String.contains, io.netty.util.internal.logging.InternalLogger.debug
        // Доступ к полям: java.util.Locale.US, io.netty.util.internal.PlatformDependent.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isOsx0() {
        // Байткод инструкций: 32
        // Строковые константы: "os.name", "", "[^a-z0-9]+" и еще 4
        // Вызовы методов: io.netty.util.internal.SystemPropertyUtil.get, java.lang.String.toLowerCase, java.lang.String.replaceAll, java.lang.String.startsWith, io.netty.util.internal.logging.InternalLogger.debug
        // Доступ к полям: java.util.Locale.US, io.netty.util.internal.PlatformDependent.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean maybeSuperUser0() {
        // Байткод инструкций: 25
        // Строковые константы: "user.name", "Administrator", "root" и еще 1
        // Вызовы методов: io.netty.util.internal.SystemPropertyUtil.get, io.netty.util.internal.PlatformDependent.isWindows, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.Throwable unsafeUnavailabilityCause0() {
        // Байткод инструкций: 50
        // Строковые константы: "sun.misc.Unsafe: unavailable (...", "sun.misc.Unsafe: unavailable (...", "sun.misc.Unsafe: {}" и еще 4
        // Вызовы методов: io.netty.util.internal.PlatformDependent.isAndroid, io.netty.util.internal.logging.InternalLogger.debug, java.lang.UnsupportedOperationException.<init>, io.netty.util.internal.PlatformDependent0.getUnsafeUnavailabilityCause, io.netty.util.internal.PlatformDependent0.hasUnsafe
        // Доступ к полям: io.netty.util.internal.PlatformDependent.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static long maxDirectMemory0() {
        // Байткод инструкций: 156
        // Строковые константы: "os.name", "", "z/os" и еще 8
        // Числовые константы: 1024, 1048576, 1073741824
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getSystemClassLoader, io.netty.util.internal.SystemPropertyUtil.get, java.lang.String.toLowerCase, java.lang.String.contains, java.lang.Class.forName и другие...
        // Доступ к полям: io.netty.util.internal.PlatformDependent.MAX_DIRECT_MEMORY_SIZE_ARG_PATTERN, io.netty.util.internal.PlatformDependent.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static java.io.File tmpdir0() {
        // Байткод инструкций: 131
        // Строковые константы: "io.netty.tmpdir", "-Dio.netty.tmpdir: {}", "java.io.tmpdir" и еще 13
        // Вызовы методов: io.netty.util.internal.SystemPropertyUtil.get, io.netty.util.internal.PlatformDependent.toDirectory, io.netty.util.internal.logging.InternalLogger.debug, io.netty.util.internal.PlatformDependent.isWindows, java.lang.System.getenv и другие...
        // Доступ к полям: io.netty.util.internal.PlatformDependent.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.io.File toDirectory(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.io.File.<init>, java.io.File.mkdirs, java.io.File.isDirectory, java.io.File.getAbsoluteFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int bitMode0() {
        // Байткод инструкций: 115
        // Строковые константы: "io.netty.bitMode", "-Dio.netty.bitMode: {}", "sun.arch.data.model" и еще 15
        // Вызовы методов: io.netty.util.internal.SystemPropertyUtil.getInt, java.lang.Integer.valueOf, io.netty.util.internal.logging.InternalLogger.debug, io.netty.util.internal.SystemPropertyUtil.get, java.lang.String.toLowerCase и другие...
        // Доступ к полям: io.netty.util.internal.PlatformDependent.logger, java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int addressSize0() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.internal.PlatformDependent.hasUnsafe, io.netty.util.internal.PlatformDependent0.addressSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static long byteArrayBaseOffset0() {
        // Байткод инструкций: 7
        // Числовые константы: -1
        // Вызовы методов: io.netty.util.internal.PlatformDependent.hasUnsafe, io.netty.util.internal.PlatformDependent0.byteArrayBaseOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static boolean equalsSafe(byte[] arg0, int arg1, byte[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 24
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isZeroSafe(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 20
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int hashCodeAsciiSafe(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 149
        // Числовые константы: -1028477387, -862048943, 461845907, -862048943, -862048943 и еще 8
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getLongSafe, io.netty.util.internal.PlatformDependent0.hashCodeAsciiCompute, io.netty.util.internal.PlatformDependent0.hashCodeAsciiSanitize, io.netty.util.internal.PlatformDependent.getShortSafe, io.netty.util.internal.PlatformDependent.getIntSafe и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String normalizedArch() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.PlatformDependent.NORMALIZED_ARCH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String normalizedOs() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.PlatformDependent.NORMALIZED_OS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String normalize(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "[^a-z0-9]+", ""
        // Вызовы методов: java.lang.String.toLowerCase, java.lang.String.replaceAll
        // Доступ к полям: java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String normalizeArch(java.lang.String arg0) {
        // Байткод инструкций: 89
        // Строковые константы: "^(x8664|amd64|ia32e|em64t|x64)...", "x86_64", "^(x8632|x86|i[3-6]86|ia32|x32)..." и еще 22
        // Вызовы методов: io.netty.util.internal.PlatformDependent.normalize, java.lang.String.matches, java.lang.String.equals и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String normalizeOs(java.lang.String arg0) {
        // Байткод инструкций: 95
        // Строковые константы: "aix", "aix", "hpux" и еще 20
        // Вызовы методов: io.netty.util.internal.PlatformDependent.normalize, java.lang.String.startsWith, java.lang.String.length, java.lang.String.charAt, java.lang.Character.isDigit и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private PlatformDependent() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.util.internal.logging.InternalLogger access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.PlatformDependent.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
