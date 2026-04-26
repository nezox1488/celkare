package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/BaseEncoding$SeparatedBaseEncoding.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class BaseEncoding$SeparatedBaseEncoding extends com.google.common.io.BaseEncoding {

    // ========== ПОЛЯ ==========
    private final com.google.common.io.BaseEncoding delegate;
    private final java.lang.String separator;
    private final int afterEveryChars;
    private final com.google.common.base.CharMatcher separatorChars;

    // ========== МЕТОДЫ ==========

    BaseEncoding$SeparatedBaseEncoding(com.google.common.io.BaseEncoding arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 31
        // Строковые константы: "Cannot add a separator after e..."
        // Вызовы методов: com.google.common.io.BaseEncoding.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument, com.google.common.base.CharMatcher.anyOf, com.google.common.base.CharMatcher.precomputed
        // Доступ к полям: com.google.common.io.BaseEncoding$SeparatedBaseEncoding.delegate, com.google.common.io.BaseEncoding$SeparatedBaseEncoding.separator, com.google.common.io.BaseEncoding$SeparatedBaseEncoding.afterEveryChars, com.google.common.io.BaseEncoding$SeparatedBaseEncoding.separatorChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.base.CharMatcher padding() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.io.BaseEncoding.padding
        // Доступ к полям: com.google.common.io.BaseEncoding$SeparatedBaseEncoding.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int maxEncodedSize(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.io.BaseEncoding.maxEncodedSize, java.lang.String.length, java.lang.Math.max, com.google.common.math.IntMath.divide
        // Доступ к полям: com.google.common.io.BaseEncoding$SeparatedBaseEncoding.delegate, com.google.common.io.BaseEncoding$SeparatedBaseEncoding.separator, com.google.common.io.BaseEncoding$SeparatedBaseEncoding.afterEveryChars, java.math.RoundingMode.FLOOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.io.OutputStream encodingStream(java.io.Writer arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.io.BaseEncoding$SeparatedBaseEncoding.separatingWriter, com.google.common.io.BaseEncoding.encodingStream
        // Доступ к полям: com.google.common.io.BaseEncoding$SeparatedBaseEncoding.delegate, com.google.common.io.BaseEncoding$SeparatedBaseEncoding.separator, com.google.common.io.BaseEncoding$SeparatedBaseEncoding.afterEveryChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void encodeTo(java.lang.Appendable arg0, byte[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.io.BaseEncoding$SeparatedBaseEncoding.separatingAppendable, com.google.common.io.BaseEncoding.encodeTo
        // Доступ к полям: com.google.common.io.BaseEncoding$SeparatedBaseEncoding.delegate, com.google.common.io.BaseEncoding$SeparatedBaseEncoding.separator, com.google.common.io.BaseEncoding$SeparatedBaseEncoding.afterEveryChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int maxDecodedSize(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.io.BaseEncoding.maxDecodedSize
        // Доступ к полям: com.google.common.io.BaseEncoding$SeparatedBaseEncoding.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean canDecode(java.lang.CharSequence arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.CharMatcher.removeFrom, com.google.common.io.BaseEncoding.canDecode
        // Доступ к полям: com.google.common.io.BaseEncoding$SeparatedBaseEncoding.delegate, com.google.common.io.BaseEncoding$SeparatedBaseEncoding.separatorChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int decodeTo(byte[] arg0, java.lang.CharSequence arg1) throws com.google.common.io.BaseEncoding$DecodingException {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.CharMatcher.removeFrom, com.google.common.io.BaseEncoding.decodeTo
        // Доступ к полям: com.google.common.io.BaseEncoding$SeparatedBaseEncoding.delegate, com.google.common.io.BaseEncoding$SeparatedBaseEncoding.separatorChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.io.InputStream decodingStream(java.io.Reader arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.io.BaseEncoding$SeparatedBaseEncoding.ignoringReader, com.google.common.io.BaseEncoding.decodingStream
        // Доступ к полям: com.google.common.io.BaseEncoding$SeparatedBaseEncoding.delegate, com.google.common.io.BaseEncoding$SeparatedBaseEncoding.separatorChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.io.BaseEncoding omitPadding() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.io.BaseEncoding.omitPadding, com.google.common.io.BaseEncoding.withSeparator
        // Доступ к полям: com.google.common.io.BaseEncoding$SeparatedBaseEncoding.delegate, com.google.common.io.BaseEncoding$SeparatedBaseEncoding.separator, com.google.common.io.BaseEncoding$SeparatedBaseEncoding.afterEveryChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.io.BaseEncoding withPadChar(char arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.io.BaseEncoding.withPadChar, com.google.common.io.BaseEncoding.withSeparator
        // Доступ к полям: com.google.common.io.BaseEncoding$SeparatedBaseEncoding.delegate, com.google.common.io.BaseEncoding$SeparatedBaseEncoding.separator, com.google.common.io.BaseEncoding$SeparatedBaseEncoding.afterEveryChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.io.BaseEncoding withSeparator(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "Already have a separator"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.io.BaseEncoding upperCase() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.io.BaseEncoding.upperCase, com.google.common.io.BaseEncoding.withSeparator
        // Доступ к полям: com.google.common.io.BaseEncoding$SeparatedBaseEncoding.delegate, com.google.common.io.BaseEncoding$SeparatedBaseEncoding.separator, com.google.common.io.BaseEncoding$SeparatedBaseEncoding.afterEveryChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.io.BaseEncoding lowerCase() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.io.BaseEncoding.lowerCase, com.google.common.io.BaseEncoding.withSeparator
        // Доступ к полям: com.google.common.io.BaseEncoding$SeparatedBaseEncoding.delegate, com.google.common.io.BaseEncoding$SeparatedBaseEncoding.separator, com.google.common.io.BaseEncoding$SeparatedBaseEncoding.afterEveryChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 20
        // Строковые константы: ".withSeparator("", "", ", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.io.BaseEncoding$SeparatedBaseEncoding.delegate, com.google.common.io.BaseEncoding$SeparatedBaseEncoding.separator, com.google.common.io.BaseEncoding$SeparatedBaseEncoding.afterEveryChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
