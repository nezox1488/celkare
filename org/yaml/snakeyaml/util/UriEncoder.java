package org.yaml.snakeyaml.util;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/util/UriEncoder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class UriEncoder {

    // ========== ПОЛЯ ==========
    private static final java.nio.charset.CharsetDecoder UTF8Decoder;
    private static final java.lang.String SAFE_CHARS = "-_.!~*'()@:$&,;=[]/";
    private static final org.yaml.snakeyaml.external.com.google.gdata.util.common.base.Escaper escaper;

    // ========== МЕТОДЫ ==========

    public UriEncoder() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String encode(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.external.com.google.gdata.util.common.base.Escaper.escape
        // Доступ к полям: org.yaml.snakeyaml.util.UriEncoder.escaper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String decode(java.nio.ByteBuffer arg0) throws java.nio.charset.CharacterCodingException {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.charset.CharsetDecoder.decode, java.nio.CharBuffer.toString
        // Доступ к полям: org.yaml.snakeyaml.util.UriEncoder.UTF8Decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String decode(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "UTF-8"
        // Вызовы методов: java.net.URLDecoder.decode, org.yaml.snakeyaml.error.YAMLException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
