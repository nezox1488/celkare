package org.apache.http.conn.util;

// Декомпилировано с демаппингом из: org/apache/http/conn/util/InetAddressUtils.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class InetAddressUtils {

    // ========== ПОЛЯ ==========
    private static final java.lang.String IPV4_BASIC_PATTERN_STRING = "(([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])\.){3}([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])";
    private static final java.util.regex.Pattern IPV4_PATTERN;
    private static final java.util.regex.Pattern IPV4_MAPPED_IPV6_PATTERN;
    private static final java.util.regex.Pattern IPV6_STD_PATTERN;
    private static final java.util.regex.Pattern IPV6_HEX_COMPRESSED_PATTERN;
    private static final char COLON_CHAR = 58;
    private static final int MAX_COLON_COUNT = 7;

    // ========== МЕТОДЫ ==========

    private InetAddressUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isIPv4Address(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.regex.Pattern.matcher, java.util.regex.Matcher.matches
        // Доступ к полям: org.apache.http.conn.util.InetAddressUtils.IPV4_PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isIPv4MappedIPv64Address(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.regex.Pattern.matcher, java.util.regex.Matcher.matches
        // Доступ к полям: org.apache.http.conn.util.InetAddressUtils.IPV4_MAPPED_IPV6_PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isIPv6StdAddress(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.regex.Pattern.matcher, java.util.regex.Matcher.matches
        // Доступ к полям: org.apache.http.conn.util.InetAddressUtils.IPV6_STD_PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isIPv6HexCompressedAddress(java.lang.String arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.util.regex.Pattern.matcher, java.util.regex.Matcher.matches
        // Доступ к полям: org.apache.http.conn.util.InetAddressUtils.IPV6_HEX_COMPRESSED_PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isIPv6Address(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.conn.util.InetAddressUtils.isIPv6StdAddress, org.apache.http.conn.util.InetAddressUtils.isIPv6HexCompressedAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
