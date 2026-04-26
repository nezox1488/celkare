package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/CharsetUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class CharsetUtil {

    // ========== ПОЛЯ ==========
    public static final java.nio.charset.Charset UTF_16;
    public static final java.nio.charset.Charset UTF_16BE;
    public static final java.nio.charset.Charset UTF_16LE;
    public static final java.nio.charset.Charset UTF_8;
    public static final java.nio.charset.Charset ISO_8859_1;
    public static final java.nio.charset.Charset US_ASCII;
    private static final java.nio.charset.Charset[] CHARSETS;

    // ========== МЕТОДЫ ==========

    public static java.nio.charset.Charset[] values() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.CharsetUtil.CHARSETS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.charset.CharsetEncoder getEncoder(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.CharsetUtil.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.charset.CharsetEncoder encoder(java.nio.charset.Charset arg0, java.nio.charset.CodingErrorAction arg1, java.nio.charset.CodingErrorAction arg2) {
        // Байткод инструкций: 15
        // Строковые константы: "charset"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.nio.charset.Charset.newEncoder, java.nio.charset.CharsetEncoder.onMalformedInput, java.nio.charset.CharsetEncoder.onUnmappableCharacter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.charset.CharsetEncoder encoder(java.nio.charset.Charset arg0, java.nio.charset.CodingErrorAction arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.CharsetUtil.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.charset.CharsetEncoder encoder(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "charset"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.util.internal.InternalThreadLocalMap.get, io.netty.util.internal.InternalThreadLocalMap.charsetEncoderCache, java.util.Map.get, java.nio.charset.CharsetEncoder.reset
        // Доступ к полям: java.nio.charset.CodingErrorAction.REPLACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.charset.CharsetDecoder getDecoder(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.CharsetUtil.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.charset.CharsetDecoder decoder(java.nio.charset.Charset arg0, java.nio.charset.CodingErrorAction arg1, java.nio.charset.CodingErrorAction arg2) {
        // Байткод инструкций: 15
        // Строковые константы: "charset"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.nio.charset.Charset.newDecoder, java.nio.charset.CharsetDecoder.onMalformedInput, java.nio.charset.CharsetDecoder.onUnmappableCharacter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.charset.CharsetDecoder decoder(java.nio.charset.Charset arg0, java.nio.charset.CodingErrorAction arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.CharsetUtil.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.charset.CharsetDecoder decoder(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "charset"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.util.internal.InternalThreadLocalMap.get, io.netty.util.internal.InternalThreadLocalMap.charsetDecoderCache, java.util.Map.get, java.nio.charset.CharsetDecoder.reset
        // Доступ к полям: java.nio.charset.CodingErrorAction.REPLACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private CharsetUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
