package com.google.common.net;

// Декомпилировано с демаппингом из: com/google/common/net/InetAddresses.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class InetAddresses {

    // ========== ПОЛЯ ==========
    private static final int IPV4_PART_COUNT = 4;
    private static final int IPV6_PART_COUNT = 8;
    private static final com.google.common.base.Splitter IPV4_SPLITTER;
    private static final java.net.Inet4Address LOOPBACK4;
    private static final java.net.Inet4Address ANY4;

    // ========== МЕТОДЫ ==========

    private InetAddresses() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.net.Inet4Address getInet4Address(byte[] arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "Byte array has invalid length ..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.net.InetAddresses.bytesToInetAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.net.InetAddress forString(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "'%s' is not an IP string liter..."
        // Вызовы методов: com.google.common.net.InetAddresses.ipStringToBytes, com.google.common.net.InetAddresses.formatIllegalArgumentException, com.google.common.net.InetAddresses.bytesToInetAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isInetAddress(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.net.InetAddresses.ipStringToBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static byte[] ipStringToBytes(java.lang.String arg0) {
        // Байткод инструкций: 69
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.lang.Character.digit, com.google.common.net.InetAddresses.convertDottedQuadToHex, com.google.common.net.InetAddresses.textToNumericFormatV6 и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static byte[] textToNumericFormatV4(java.lang.String arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: com.google.common.base.Splitter.split, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.net.InetAddresses.parseOctet
        // Доступ к полям: com.google.common.net.InetAddresses.IPV4_SPLITTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static byte[] textToNumericFormatV6(java.lang.String arg0) {
        // Байткод инструкций: 165
        // Строковые константы: ":"
        // Вызовы методов: java.lang.String.split, java.lang.String.length, java.nio.ByteBuffer.allocate, com.google.common.net.InetAddresses.parseHextet, java.nio.ByteBuffer.putShort и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String convertDottedQuadToHex(java.lang.String arg0) {
        // Байткод инструкций: 68
        // Строковые константы: ":"
        // Вызовы методов: java.lang.String.lastIndexOf, java.lang.String.substring, com.google.common.net.InetAddresses.textToNumericFormatV4, java.lang.Integer.toHexString, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static byte parseOctet(java.lang.String arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "0"
        // Вызовы методов: java.lang.Integer.parseInt, java.lang.String.startsWith, java.lang.String.length, java.lang.NumberFormatException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static short parseHextet(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Числовые константы: 65535
        // Вызовы методов: java.lang.Integer.parseInt, java.lang.NumberFormatException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static java.net.InetAddress bytesToInetAddress(byte[] arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.net.InetAddress.getByAddress, java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toAddrString(java.net.InetAddress arg0) {
        // Байткод инструкций: 52
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.net.InetAddress.getHostAddress, com.google.common.base.Preconditions.checkArgument, java.net.InetAddress.getAddress, com.google.common.primitives.Ints.fromBytes и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void compressLongestRunOfZeroes(int[] arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String hextetsToIPv6String(int[] arg0) {
        // Байткод инструкций: 60
        // Строковые константы: "::"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Integer.toHexString, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toUriString(java.net.InetAddress arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "[", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.common.net.InetAddresses.toAddrString, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.net.InetAddress forUriString(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "Not a valid URI IP literal: '%..."
        // Вызовы методов: com.google.common.net.InetAddresses.forUriStringNoThrow, com.google.common.net.InetAddresses.formatIllegalArgumentException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.net.InetAddress forUriStringNoThrow(java.lang.String arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "[", "]"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.String.startsWith, java.lang.String.endsWith, java.lang.String.length, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isUriInetAddress(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.net.InetAddresses.forUriStringNoThrow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isCompatIPv4Address(java.net.Inet6Address arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.net.Inet6Address.isIPv4CompatibleAddress, java.net.Inet6Address.getAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.net.Inet4Address getCompatIPv4Address(java.net.Inet6Address arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Address '%s' is not IPv4-compa..."
        // Вызовы методов: com.google.common.net.InetAddresses.isCompatIPv4Address, com.google.common.net.InetAddresses.toAddrString, com.google.common.base.Preconditions.checkArgument, java.net.Inet6Address.getAddress, java.util.Arrays.copyOfRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean is6to4Address(java.net.Inet6Address arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.net.Inet6Address.getAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.net.Inet4Address get6to4IPv4Address(java.net.Inet6Address arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Address '%s' is not a 6to4 add..."
        // Вызовы методов: com.google.common.net.InetAddresses.is6to4Address, com.google.common.net.InetAddresses.toAddrString, com.google.common.base.Preconditions.checkArgument, java.net.Inet6Address.getAddress, java.util.Arrays.copyOfRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isTeredoAddress(java.net.Inet6Address arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.net.Inet6Address.getAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.google.common.net.InetAddresses$TeredoInfo getTeredoInfo(java.net.Inet6Address arg0) {
        // Байткод инструкций: 66
        // Строковые константы: "Address '%s' is not a Teredo a..."
        // Числовые константы: 65535, 65535
        // Вызовы методов: com.google.common.net.InetAddresses.isTeredoAddress, com.google.common.net.InetAddresses.toAddrString, com.google.common.base.Preconditions.checkArgument, java.net.Inet6Address.getAddress, java.util.Arrays.copyOfRange и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isIsatapAddress(java.net.Inet6Address arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: com.google.common.net.InetAddresses.isTeredoAddress, java.net.Inet6Address.getAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.net.Inet4Address getIsatapIPv4Address(java.net.Inet6Address arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Address '%s' is not an ISATAP ..."
        // Вызовы методов: com.google.common.net.InetAddresses.isIsatapAddress, com.google.common.net.InetAddresses.toAddrString, com.google.common.base.Preconditions.checkArgument, java.net.Inet6Address.getAddress, java.util.Arrays.copyOfRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean hasEmbeddedIPv4ClientAddress(java.net.Inet6Address arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.net.InetAddresses.isCompatIPv4Address, com.google.common.net.InetAddresses.is6to4Address, com.google.common.net.InetAddresses.isTeredoAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.net.Inet4Address getEmbeddedIPv4ClientAddress(java.net.Inet6Address arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "'%s' has no embedded IPv4 addr..."
        // Вызовы методов: com.google.common.net.InetAddresses.isCompatIPv4Address, com.google.common.net.InetAddresses.getCompatIPv4Address, com.google.common.net.InetAddresses.is6to4Address, com.google.common.net.InetAddresses.get6to4IPv4Address, com.google.common.net.InetAddresses.isTeredoAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isMappedIPv4Address(java.lang.String arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: com.google.common.net.InetAddresses.ipStringToBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.net.Inet4Address getCoercedIPv4Address(java.net.InetAddress arg0) {
        // Байткод инструкций: 90
        // Числовые константы: -536870912
        // Вызовы методов: java.net.InetAddress.getAddress, com.google.common.net.InetAddresses.hasEmbeddedIPv4ClientAddress, com.google.common.net.InetAddresses.getEmbeddedIPv4ClientAddress, java.net.Inet4Address.hashCode, java.net.Inet6Address.getAddress и другие...
        // Доступ к полям: com.google.common.net.InetAddresses.LOOPBACK4, com.google.common.net.InetAddresses.ANY4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int coerceToInteger(java.net.InetAddress arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.net.InetAddresses.getCoercedIPv4Address, java.net.Inet4Address.getAddress, com.google.common.io.ByteStreams.newDataInput, com.google.common.io.ByteArrayDataInput.readInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.net.Inet4Address fromInteger(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.primitives.Ints.toByteArray, com.google.common.net.InetAddresses.getInet4Address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.net.InetAddress fromLittleEndianByteArray(byte[] arg0) throws java.net.UnknownHostException {
        // Байткод инструкций: 28
        // Вызовы методов: java.net.InetAddress.getByAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.net.InetAddress decrement(java.net.InetAddress arg0) {
        // Байткод инструкций: 43
        // Строковые константы: "Decrementing %s would wrap."
        // Вызовы методов: java.net.InetAddress.getAddress, com.google.common.base.Preconditions.checkArgument, com.google.common.net.InetAddresses.bytesToInetAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.net.InetAddress increment(java.net.InetAddress arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "Incrementing %s would wrap."
        // Вызовы методов: java.net.InetAddress.getAddress, com.google.common.base.Preconditions.checkArgument, com.google.common.net.InetAddresses.bytesToInetAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isMaximum(java.net.InetAddress arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.net.InetAddress.getAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.IllegalArgumentException formatIllegalArgumentException(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.net.Inet4Address access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.net.InetAddresses.ANY4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
