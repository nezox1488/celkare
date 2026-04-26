package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/BaseEncoding.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class BaseEncoding {

    // ========== ПОЛЯ ==========
    private static final com.google.common.io.BaseEncoding BASE64;
    private static final com.google.common.io.BaseEncoding BASE64_URL;
    private static final com.google.common.io.BaseEncoding BASE32;
    private static final com.google.common.io.BaseEncoding BASE32_HEX;
    private static final com.google.common.io.BaseEncoding BASE16;

    // ========== МЕТОДЫ ==========

    BaseEncoding() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String encode(byte[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.io.BaseEncoding.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String encode(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.common.base.Preconditions.checkPositionIndexes, com.google.common.io.BaseEncoding.maxEncodedSize, java.lang.StringBuilder.<init>, com.google.common.io.BaseEncoding.encodeTo, java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.io.OutputStream encodingStream(java.io.Writer arg0);

    public final com.google.common.io.ByteSink encodingSink(com.google.common.io.CharSink arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.BaseEncoding$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static byte[] extract(byte[] arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract boolean canDecode(java.lang.CharSequence arg0);

    public final byte[] decode(java.lang.CharSequence arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.io.BaseEncoding.decodeChecked, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final byte[] decodeChecked(java.lang.CharSequence arg0) throws com.google.common.io.BaseEncoding$DecodingException {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.io.BaseEncoding.padding, com.google.common.base.CharMatcher.trimTrailingFrom, java.lang.CharSequence.length, com.google.common.io.BaseEncoding.maxDecodedSize, com.google.common.io.BaseEncoding.decodeTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.io.InputStream decodingStream(java.io.Reader arg0);

    public final com.google.common.io.ByteSource decodingSource(com.google.common.io.CharSource arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.BaseEncoding$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract int maxEncodedSize(int arg0);

    abstract void encodeTo(java.lang.Appendable arg0, byte[] arg1, int arg2, int arg3) throws java.io.IOException;

    abstract int maxDecodedSize(int arg0);

    abstract int decodeTo(byte[] arg0, java.lang.CharSequence arg1) throws com.google.common.io.BaseEncoding$DecodingException;

    abstract com.google.common.base.CharMatcher padding();

    public abstract com.google.common.io.BaseEncoding omitPadding();

    public abstract com.google.common.io.BaseEncoding withPadChar(char arg0);

    public abstract com.google.common.io.BaseEncoding withSeparator(java.lang.String arg0, int arg1);

    public abstract com.google.common.io.BaseEncoding upperCase();

    public abstract com.google.common.io.BaseEncoding lowerCase();

    public static com.google.common.io.BaseEncoding base64() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.io.BaseEncoding.BASE64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.BaseEncoding base64Url() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.io.BaseEncoding.BASE64_URL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.BaseEncoding base32() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.io.BaseEncoding.BASE32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.BaseEncoding base32Hex() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.io.BaseEncoding.BASE32_HEX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.BaseEncoding base16() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.io.BaseEncoding.BASE16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.io.Reader ignoringReader(java.io.Reader arg0, com.google.common.base.CharMatcher arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.BaseEncoding$3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Appendable separatingAppendable(java.lang.Appendable arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument, com.google.common.io.BaseEncoding$4.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.io.Writer separatingWriter(java.io.Writer arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.io.BaseEncoding.separatingAppendable, com.google.common.io.BaseEncoding$5.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
