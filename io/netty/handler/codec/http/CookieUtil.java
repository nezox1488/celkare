package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/CookieUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class CookieUtil {

    // ========== ПОЛЯ ==========
    private static final java.util.BitSet VALID_COOKIE_VALUE_OCTETS;
    private static final java.util.BitSet VALID_COOKIE_NAME_OCTETS;

    // ========== МЕТОДЫ ==========

    private static java.util.BitSet validCookieValueOctets() {
        // Байткод инструкций: 35
        // Вызовы методов: java.util.BitSet.<init>, java.util.BitSet.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.BitSet validCookieNameOctets(java.util.BitSet arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: java.util.BitSet.<init>, java.util.BitSet.or, java.util.BitSet.set и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int firstInvalidCookieNameOctet(java.lang.CharSequence arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.CookieUtil.firstInvalidOctet
        // Доступ к полям: io.netty.handler.codec.http.CookieUtil.VALID_COOKIE_NAME_OCTETS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int firstInvalidCookieValueOctet(java.lang.CharSequence arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.CookieUtil.firstInvalidOctet
        // Доступ к полям: io.netty.handler.codec.http.CookieUtil.VALID_COOKIE_VALUE_OCTETS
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

    private CookieUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
