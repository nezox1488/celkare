package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/UuidUtil.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class UuidUtil {

    // ========== ПОЛЯ ==========
    public static final java.lang.String UUID_SEQUENCE = "org.apache.logging.log4j.uuidSequence";
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static final java.lang.String ASSIGNED_SEQUENCES = "org.apache.logging.log4j.assignedSequences";
    private static final java.util.concurrent.atomic.AtomicInteger COUNT;
    private static final long TYPE1 = 4096;
    private static final byte VARIANT = -128;
    private static final int SEQUENCE_MASK = 16383;
    private static final long NUM_100NS_INTERVALS_SINCE_UUID_EPOCH = 122192928000000000;
    private static final long INITIAL_UUID_SEQNO;
    private static final long LEAST;
    private static final long LOW_MASK = 4294967295;
    private static final long MID_MASK = 281470681743360;
    private static final long HIGH_MASK = 1152640029630136320;
    private static final int NODE_SIZE = 8;
    private static final int SHIFT_2 = 16;
    private static final int SHIFT_4 = 32;
    private static final int SHIFT_6 = 48;
    private static final int HUNDRED_NANOS_PER_MILLI = 10000;

    // ========== МЕТОДЫ ==========

    private UuidUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.UUID getTimeBasedUuid() {
        // Байткод инструкций: 44
        // Числовые константы: 10000, 122192928000000000, 4294967295, 281470681743360, 1152640029630136320 и еще 1
        // Вызовы методов: java.lang.System.currentTimeMillis, java.util.concurrent.atomic.AtomicInteger.incrementAndGet, java.util.UUID.<init>
        // Доступ к полям: org.apache.logging.log4j.core.util.UuidUtil.COUNT, org.apache.logging.log4j.core.util.UuidUtil.LEAST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static byte[] getLocalMacAddress() {
        // Байткод инструкций: 62
        // Вызовы методов: java.net.InetAddress.getLocalHost, java.net.NetworkInterface.getByInetAddress, org.apache.logging.log4j.core.util.UuidUtil.isUpAndNotLoopback, java.net.NetworkInterface.getHardwareAddress, java.net.NetworkInterface.getNetworkInterfaces и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.UuidUtil.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isUpAndNotLoopback(java.net.NetworkInterface arg0) throws java.net.SocketException {
        // Байткод инструкций: 14
        // Вызовы методов: java.net.NetworkInterface.isLoopback, java.net.NetworkInterface.isUp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
