package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/MacAddressUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class MacAddressUtil {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final int EUI64_MAC_ADDRESS_LENGTH = 8;
    private static final int EUI48_MAC_ADDRESS_LENGTH = 6;

    // ========== МЕТОДЫ ==========

    public static byte[] bestAvailableMac() {
        // Байткод инструкций: 176
        // Строковые константы: "Failed to retrieve the list of...", "Failed to get the hardware add..."
        // Вызовы методов: java.util.LinkedHashMap.<init>, java.net.NetworkInterface.getNetworkInterfaces, java.util.Enumeration.hasMoreElements, java.util.Enumeration.nextElement, io.netty.util.internal.SocketUtils.addressesFromNetworkInterface и другие...
        // Доступ к полям: io.netty.util.internal.EmptyArrays.EMPTY_BYTES, io.netty.util.NetUtil.LOCALHOST4, io.netty.util.internal.MacAddressUtil.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] defaultMachineId() {
        // Байткод инструкций: 18
        // Строковые константы: "Failed to find a usable hardwa..."
        // Вызовы методов: io.netty.util.internal.MacAddressUtil.bestAvailableMac, io.netty.util.internal.PlatformDependent.threadLocalRandom, java.util.Random.nextBytes, io.netty.util.internal.MacAddressUtil.formatAddress, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.util.internal.MacAddressUtil.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] parseMAC(java.lang.String arg0) {
        // Байткод инструкций: 95
        // Строковые константы: "value is not supported [MAC-48...", "expected separator '", " but got '" и еще 1
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, io.netty.util.internal.MacAddressUtil.validateMacSeparator, java.lang.IllegalArgumentException.<init>, io.netty.util.internal.StringUtil.decodeHexByte и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void validateMacSeparator(char arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "unsupported separator: ", " (expected: [:-])"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String formatAddress(byte[] arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "%02x:"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Integer.valueOf, java.lang.String.format, java.lang.StringBuilder.append, java.lang.StringBuilder.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int compareAddresses(byte[] arg0, byte[] arg1) {
        // Байткод инструкций: 88
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int compareAddresses(java.net.InetAddress arg0, java.net.InetAddress arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.internal.MacAddressUtil.scoreAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int scoreAddress(java.net.InetAddress arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.net.InetAddress.isAnyLocalAddress, java.net.InetAddress.isLoopbackAddress, java.net.InetAddress.isMulticastAddress, java.net.InetAddress.isLinkLocalAddress, java.net.InetAddress.isSiteLocalAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private MacAddressUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
