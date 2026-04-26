package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/NetUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class NetUtil {

    // ========== ПОЛЯ ==========
    public static final java.net.Inet4Address LOCALHOST4;
    public static final java.net.Inet6Address LOCALHOST6;
    public static final java.net.InetAddress LOCALHOST;
    public static final java.net.NetworkInterface LOOPBACK_IF;
    public static final int SOMAXCONN;
    private static final int IPV6_WORD_COUNT = 8;
    private static final int IPV6_MAX_CHAR_COUNT = 39;
    private static final int IPV6_BYTE_COUNT = 16;
    private static final int IPV6_MAX_CHAR_BETWEEN_SEPARATOR = 4;
    private static final int IPV6_MIN_SEPARATORS = 2;
    private static final int IPV6_MAX_SEPARATORS = 8;
    private static final int IPV4_MAX_CHAR_BETWEEN_SEPARATOR = 3;
    private static final int IPV4_SEPARATORS = 3;
    private static final boolean IPV4_PREFERRED;
    private static final boolean IPV6_ADDRESSES_PREFERRED;
    private static final io.netty.util.internal.logging.InternalLogger logger;

    // ========== МЕТОДЫ ==========

    private static java.lang.Integer sysctlGetInt(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 106
        // Строковые константы: "sysctl"
        // Вызовы методов: java.lang.ProcessBuilder.<init>, java.lang.ProcessBuilder.start, java.lang.Process.getInputStream, java.io.InputStreamReader.<init>, java.io.BufferedReader.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isIpV4StackPreferred() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.NetUtil.IPV4_PREFERRED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isIpV6AddressesPreferred() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.NetUtil.IPV6_ADDRESSES_PREFERRED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static byte[] createByteArrayFromIpAddressString(java.lang.String arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: io.netty.util.NetUtil.isValidIpV4Address, io.netty.util.NetUtil.validIpV4ToBytes, io.netty.util.NetUtil.isValidIpV6Address, java.lang.String.charAt, java.lang.String.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int decimalDigit(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static byte ipv4WordToByte(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.util.NetUtil.decimalDigit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static byte[] validIpV4ToBytes(java.lang.String arg0) {
        // Байткод инструкций: 57
        // Вызовы методов: java.lang.String.indexOf, io.netty.util.NetUtil.ipv4WordToByte, java.lang.String.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String intToIpAddress(int arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String bytesToIpAddress(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.NetUtil.bytesToIpAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String bytesToIpAddress(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "length: ", " (expected: 4 or 16)"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.util.NetUtil.toAddressString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isValidIpV6Address(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.NetUtil.isValidIpV6Address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isValidIpV6Address(java.lang.CharSequence arg0) {
        // Байткод инструкций: 259
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, io.netty.util.NetUtil.isValidHexChar, io.netty.util.NetUtil.isValidIPv4MappedChar, io.netty.util.AsciiString.indexOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isValidIpV4Word(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 95
        // Вызовы методов: java.lang.CharSequence.charAt, io.netty.util.NetUtil.isValidNumericChar и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isValidHexChar(char arg0) {
        // Байткод инструкций: 27
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isValidNumericChar(char arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isValidIPv4MappedChar(char arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isValidIPv4MappedSeparators(byte arg0, byte arg1, boolean arg2) {
        // Байткод инструкций: 17
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isValidIPv4Mapped(byte[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 49
        // Вызовы методов: io.netty.util.NetUtil.isValidIPv4MappedSeparators, io.netty.util.internal.PlatformDependent.isZero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isValidIpV4Address(java.lang.CharSequence arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.CharSequence.length, io.netty.util.NetUtil.isValidIpV4Address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isValidIpV4Address(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.length, io.netty.util.NetUtil.isValidIpV4Address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isValidIpV4Address(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.util.NetUtil.isValidIpV4Address, io.netty.util.NetUtil.isValidIpV4Address0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isValidIpV4Address(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 73
        // Вызовы методов: java.lang.String.indexOf, io.netty.util.NetUtil.isValidIpV4Word и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isValidIpV4Address(io.netty.util.AsciiString arg0, int arg1, int arg2) {
        // Байткод инструкций: 73
        // Вызовы методов: io.netty.util.AsciiString.indexOf, io.netty.util.NetUtil.isValidIpV4Word и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isValidIpV4Address0(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 73
        // Вызовы методов: io.netty.util.AsciiString.indexOf, io.netty.util.NetUtil.isValidIpV4Word и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.net.Inet6Address getByName(java.lang.CharSequence arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.NetUtil.getByName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.net.Inet6Address getByName(java.lang.CharSequence arg0, boolean arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.util.NetUtil.getIPv6ByName, java.net.Inet6Address.getByAddress, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static byte[] getIPv6ByName(java.lang.CharSequence arg0, boolean arg1) {
        // Байткод инструкций: 703
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, io.netty.util.NetUtil.isValidIPv4Mapped, io.netty.util.NetUtil.isValidNumericChar, io.netty.util.NetUtil.isValidHexChar и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toSocketAddressString(java.net.InetSocketAddress arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.net.InetSocketAddress.getPort, java.lang.String.valueOf, java.net.InetSocketAddress.isUnresolved, io.netty.util.NetUtil.getHostname, io.netty.util.NetUtil.isValidIpV6Address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toSocketAddressString(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.String.valueOf, io.netty.util.NetUtil.isValidIpV6Address, io.netty.util.NetUtil.newSocketAddressStringBuilder, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.StringBuilder newSocketAddressStringBuilder(java.lang.String arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 56
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toAddressString(java.net.InetAddress arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.NetUtil.toAddressString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toAddressString(java.net.InetAddress arg0, boolean arg1) {
        // Байткод инструкций: 29
        // Строковые константы: "Unhandled type: "
        // Вызовы методов: java.net.InetAddress.getHostAddress, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String toAddressString(byte[] arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 270
        // Строковые константы: "::", "::"
        // Числовые константы: 65535
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Integer.toHexString, java.lang.StringBuilder.append, io.netty.util.NetUtil.inRangeEndExclusive, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getHostname(java.net.InetSocketAddress arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.internal.PlatformDependent.javaVersion, java.net.InetSocketAddress.getHostString, java.net.InetSocketAddress.getHostName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean inRangeEndExclusive(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private NetUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.util.internal.logging.InternalLogger access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.NetUtil.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Integer access$100(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.NetUtil.sysctlGetInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
