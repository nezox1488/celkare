package io.netty.handler.codec.http.cookie;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/cookie/CookieUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class CookieUtil {

    // ========== ПОЛЯ ==========
    private static final java.util.BitSet VALID_COOKIE_NAME_OCTETS;
    private static final java.util.BitSet VALID_COOKIE_VALUE_OCTETS;
    private static final java.util.BitSet VALID_COOKIE_ATTRIBUTE_VALUE_OCTETS;

    // ========== МЕТОДЫ ==========

    private static java.util.BitSet validCookieNameOctets() {
        // Байткод инструкций: 119
        // Вызовы методов: java.util.BitSet.<init>, java.util.BitSet.set и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.BitSet validCookieValueOctets() {
        // Байткод инструкций: 57
        // Вызовы методов: java.util.BitSet.<init>, java.util.BitSet.set и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.BitSet validCookieAttributeValueOctets() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.BitSet.<init>, java.util.BitSet.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.StringBuilder stringBuilder() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.InternalThreadLocalMap.get, io.netty.util.internal.InternalThreadLocalMap.stringBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String stripTrailingSeparatorOrNull(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.StringBuilder.length, io.netty.handler.codec.http.cookie.CookieUtil.stripTrailingSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String stripTrailingSeparator(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.setLength, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void add(java.lang.StringBuilder arg0, java.lang.String arg1, long arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void add(java.lang.StringBuilder arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void add(java.lang.StringBuilder arg0, java.lang.String arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void addQuoted(java.lang.StringBuilder arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 34
        // Строковые константы: ""
        // Вызовы методов: java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int firstInvalidCookieNameOctet(java.lang.CharSequence arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.cookie.CookieUtil.firstInvalidOctet
        // Доступ к полям: io.netty.handler.codec.http.cookie.CookieUtil.VALID_COOKIE_NAME_OCTETS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int firstInvalidCookieValueOctet(java.lang.CharSequence arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.cookie.CookieUtil.firstInvalidOctet
        // Доступ к полям: io.netty.handler.codec.http.cookie.CookieUtil.VALID_COOKIE_VALUE_OCTETS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int firstInvalidOctet(java.lang.CharSequence arg0, java.util.BitSet arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, java.util.BitSet.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.lang.CharSequence unwrapValue(java.lang.CharSequence arg0) {
        // Байткод инструкций: 40
        // Строковые константы: ""
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, java.lang.CharSequence.subSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String validateAttributeValue(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 40
        // Строковые константы: " contains the prohibited chara..."
        // Вызовы методов: java.lang.String.trim, java.lang.String.isEmpty, io.netty.handler.codec.http.cookie.CookieUtil.firstInvalidOctet, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: io.netty.handler.codec.http.cookie.CookieUtil.VALID_COOKIE_ATTRIBUTE_VALUE_OCTETS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private CookieUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
