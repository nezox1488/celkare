package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/ReadOnlyHttp2Headers.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ReadOnlyHttp2Headers implements io.netty.handler.codec.http2.Http2Headers {

    // ========== ПОЛЯ ==========
    private static final byte PSEUDO_HEADER_TOKEN = 58;
    private final io.netty.util.AsciiString[] pseudoHeaders;
    private final io.netty.util.AsciiString[] otherHeaders;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.http2.ReadOnlyHttp2Headers trailers(boolean arg0, io.netty.util.AsciiString[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.<init>
        // Доступ к полям: io.netty.util.internal.EmptyArrays.EMPTY_ASCII_STRINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http2.ReadOnlyHttp2Headers clientHeaders(boolean arg0, io.netty.util.AsciiString arg1, io.netty.util.AsciiString arg2, io.netty.util.AsciiString arg3, io.netty.util.AsciiString arg4, io.netty.util.AsciiString[] arg5) {
        // Байткод инструкций: 44
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.value, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.METHOD, io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.PATH, io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.SCHEME, io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.AUTHORITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http2.ReadOnlyHttp2Headers serverHeaders(boolean arg0, io.netty.util.AsciiString arg1, io.netty.util.AsciiString[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.value, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.STATUS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ReadOnlyHttp2Headers(boolean arg0, io.netty.util.AsciiString[] arg1, io.netty.util.AsciiString[] arg2) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.Object.<init>, java.lang.AssertionError.<init>, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.newInvalidArraySizeException, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.validateHeaders
        // Доступ к полям: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.$assertionsDisabled, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.pseudoHeaders, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.otherHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.IllegalArgumentException newInvalidArraySizeException() {
        // Байткод инструкций: 5
        // Строковые константы: "pseudoHeaders and otherHeaders..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void validateHeaders(io.netty.util.AsciiString[] arg0, io.netty.util.AsciiString[] arg1) {
        // Байткод инструкций: 115
        // Строковые константы: "pseudoHeaders value at index ", " is null", "otherHeaders name at index " и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, io.netty.handler.codec.DefaultHeaders$NameValidator.validateName и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Headers.HTTP2_NAME_VALIDATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.util.AsciiString get0(java.lang.CharSequence arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: io.netty.util.AsciiString.hashCode, io.netty.util.AsciiString.contentEqualsIgnoreCase и другие...
        // Доступ к полям: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.pseudoHeaders, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.otherHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence get(java.lang.CharSequence arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.get0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence get(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence getAndRemove(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence getAndRemove(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getAll(java.lang.CharSequence arg0) {
        // Байткод инструкций: 85
        // Вызовы методов: io.netty.util.AsciiString.hashCode, java.util.ArrayList.<init>, io.netty.util.AsciiString.contentEqualsIgnoreCase, java.util.List.add и другие...
        // Доступ к полям: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.pseudoHeaders, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.otherHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getAllAndRemove(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Boolean getBoolean(java.lang.CharSequence arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.get0, io.netty.handler.codec.CharSequenceValueConverter.convertToBoolean, java.lang.Boolean.valueOf
        // Доступ к полям: io.netty.handler.codec.CharSequenceValueConverter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getBoolean(java.lang.CharSequence arg0, boolean arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getBoolean, java.lang.Boolean.booleanValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Byte getByte(java.lang.CharSequence arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.get0, io.netty.handler.codec.CharSequenceValueConverter.convertToByte, java.lang.Byte.valueOf
        // Доступ к полям: io.netty.handler.codec.CharSequenceValueConverter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte getByte(java.lang.CharSequence arg0, byte arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getByte, java.lang.Byte.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Character getChar(java.lang.CharSequence arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.get0, io.netty.handler.codec.CharSequenceValueConverter.convertToChar, java.lang.Character.valueOf
        // Доступ к полям: io.netty.handler.codec.CharSequenceValueConverter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char getChar(java.lang.CharSequence arg0, char arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getChar, java.lang.Character.charValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public java.lang.Short getShort(java.lang.CharSequence arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.get0, io.netty.handler.codec.CharSequenceValueConverter.convertToShort, java.lang.Short.valueOf
        // Доступ к полям: io.netty.handler.codec.CharSequenceValueConverter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short getShort(java.lang.CharSequence arg0, short arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getShort, java.lang.Short.shortValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Integer getInt(java.lang.CharSequence arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.get0, io.netty.handler.codec.CharSequenceValueConverter.convertToInt, java.lang.Integer.valueOf
        // Доступ к полям: io.netty.handler.codec.CharSequenceValueConverter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getInt(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getInt, java.lang.Integer.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Long getLong(java.lang.CharSequence arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.get0, io.netty.handler.codec.CharSequenceValueConverter.convertToLong, java.lang.Long.valueOf
        // Доступ к полям: io.netty.handler.codec.CharSequenceValueConverter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getLong(java.lang.CharSequence arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getLong, java.lang.Long.longValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Float getFloat(java.lang.CharSequence arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.get0, io.netty.handler.codec.CharSequenceValueConverter.convertToFloat, java.lang.Float.valueOf
        // Доступ к полям: io.netty.handler.codec.CharSequenceValueConverter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getFloat(java.lang.CharSequence arg0, float arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getFloat, java.lang.Float.floatValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.lang.Double getDouble(java.lang.CharSequence arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.get0, io.netty.handler.codec.CharSequenceValueConverter.convertToDouble, java.lang.Double.valueOf
        // Доступ к полям: io.netty.handler.codec.CharSequenceValueConverter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getDouble(java.lang.CharSequence arg0, double arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getDouble, java.lang.Double.doubleValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.Long getTimeMillis(java.lang.CharSequence arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.get0, io.netty.handler.codec.CharSequenceValueConverter.convertToTimeMillis, java.lang.Long.valueOf
        // Доступ к полям: io.netty.handler.codec.CharSequenceValueConverter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getTimeMillis(java.lang.CharSequence arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getTimeMillis, java.lang.Long.longValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Boolean getBooleanAndRemove(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getBooleanAndRemove(java.lang.CharSequence arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Byte getByteAndRemove(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte getByteAndRemove(java.lang.CharSequence arg0, byte arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Character getCharAndRemove(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char getCharAndRemove(java.lang.CharSequence arg0, char arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public java.lang.Short getShortAndRemove(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short getShortAndRemove(java.lang.CharSequence arg0, short arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Integer getIntAndRemove(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getIntAndRemove(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Long getLongAndRemove(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getLongAndRemove(java.lang.CharSequence arg0, long arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Float getFloatAndRemove(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getFloatAndRemove(java.lang.CharSequence arg0, float arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.lang.Double getDoubleAndRemove(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getDoubleAndRemove(java.lang.CharSequence arg0, double arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.Long getTimeMillisAndRemove(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getTimeMillisAndRemove(java.lang.CharSequence arg0, long arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean contains(java.lang.CharSequence arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsObject(java.lang.CharSequence arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.contains, java.lang.Object.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsBoolean(java.lang.CharSequence arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsByte(java.lang.CharSequence arg0, byte arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsChar(java.lang.CharSequence arg0, char arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsShort(java.lang.CharSequence arg0, short arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsInt(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsLong(java.lang.CharSequence arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsFloat(java.lang.CharSequence arg0, float arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsDouble(java.lang.CharSequence arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsTimeMillis(java.lang.CharSequence arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.pseudoHeaders, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.otherHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 14
        // Доступ к полям: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.pseudoHeaders, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.otherHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Set names() {
        // Байткод инструкций: 58
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.isEmpty, java.util.Collections.emptySet, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.size, java.util.LinkedHashSet.<init>, java.util.Set.add и другие...
        // Доступ к полям: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.pseudoHeaders, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.otherHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers add(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers add(java.lang.CharSequence arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers add(java.lang.CharSequence arg0, java.lang.CharSequence[] arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers addObject(java.lang.CharSequence arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers addObject(java.lang.CharSequence arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers addObject(java.lang.CharSequence arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers addBoolean(java.lang.CharSequence arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers addByte(java.lang.CharSequence arg0, byte arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers addChar(java.lang.CharSequence arg0, char arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers addShort(java.lang.CharSequence arg0, short arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers addInt(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers addLong(java.lang.CharSequence arg0, long arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers addFloat(java.lang.CharSequence arg0, float arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers addDouble(java.lang.CharSequence arg0, double arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers addTimeMillis(java.lang.CharSequence arg0, long arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers add(io.netty.handler.codec.Headers arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers set(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers set(java.lang.CharSequence arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers set(java.lang.CharSequence arg0, java.lang.CharSequence[] arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers setObject(java.lang.CharSequence arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers setObject(java.lang.CharSequence arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers setObject(java.lang.CharSequence arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers setBoolean(java.lang.CharSequence arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers setByte(java.lang.CharSequence arg0, byte arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers setChar(java.lang.CharSequence arg0, char arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers setShort(java.lang.CharSequence arg0, short arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers setInt(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers setLong(java.lang.CharSequence arg0, long arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers setFloat(java.lang.CharSequence arg0, float arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers setDouble(java.lang.CharSequence arg0, double arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers setTimeMillis(java.lang.CharSequence arg0, long arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers set(io.netty.handler.codec.Headers arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers setAll(io.netty.handler.codec.Headers arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.http2.Http2Headers clear() {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers$ReadOnlyIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator valueIterator(java.lang.CharSequence arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers$ReadOnlyValueIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers method(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers scheme(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers authority(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers path(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers status(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence method() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.value, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.get
        // Доступ к полям: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.METHOD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence scheme() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.value, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.get
        // Доступ к полям: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.SCHEME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence authority() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.value, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.get
        // Доступ к полям: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.AUTHORITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence path() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.value, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.get
        // Доступ к полям: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.PATH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence status() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.value, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.get
        // Доступ к полям: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.STATUS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(java.lang.CharSequence arg0, java.lang.CharSequence arg1, boolean arg2) {
        // Байткод инструкций: 40
        // Вызовы методов: io.netty.util.AsciiString.hashCode, io.netty.util.HashingStrategy.hashCode, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.contains
        // Доступ к полям: io.netty.util.AsciiString.CASE_INSENSITIVE_HASHER, io.netty.util.AsciiString.CASE_SENSITIVE_HASHER, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.otherHeaders, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.pseudoHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean contains(java.lang.CharSequence arg0, int arg1, java.lang.CharSequence arg2, int arg3, io.netty.util.HashingStrategy arg4, io.netty.util.AsciiString[] arg5) {
        // Байткод инструкций: 46
        // Вызовы методов: io.netty.util.AsciiString.hashCode, io.netty.util.AsciiString.contentEqualsIgnoreCase, io.netty.util.HashingStrategy.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 47
        // Строковые константы: "", ": ", ", "
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers clear() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.Headers setAll(io.netty.handler.codec.Headers arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.setAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers set(io.netty.handler.codec.Headers arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers setTimeMillis(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.setTimeMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers setDouble(java.lang.Object arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.setDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers setFloat(java.lang.Object arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.setFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers setLong(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.setLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers setInt(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.setInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers setShort(java.lang.Object arg0, short arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.setShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers setChar(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.setChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers setByte(java.lang.Object arg0, byte arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.setByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers setBoolean(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.setBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers setObject(java.lang.Object arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.setObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers setObject(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.setObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers setObject(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.setObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers set(java.lang.Object arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers set(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers set(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers add(io.netty.handler.codec.Headers arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers addTimeMillis(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.addTimeMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers addDouble(java.lang.Object arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.addDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers addFloat(java.lang.Object arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.addFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers addLong(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.addLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers addInt(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.addInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers addShort(java.lang.Object arg0, short arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.addShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers addChar(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.addChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers addByte(java.lang.Object arg0, byte arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.addByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers addBoolean(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.addBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers addObject(java.lang.Object arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.addObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers addObject(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.addObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers addObject(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.addObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers add(java.lang.Object arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers add(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers add(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsTimeMillis(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.containsTimeMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsDouble(java.lang.Object arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.containsDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsFloat(java.lang.Object arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.containsFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsLong(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.containsLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsInt(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.containsInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsShort(java.lang.Object arg0, short arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.containsShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsChar(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.containsChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsByte(java.lang.Object arg0, byte arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.containsByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsBoolean(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.containsBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsObject(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.containsObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getTimeMillisAndRemove(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getTimeMillisAndRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Long getTimeMillisAndRemove(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getTimeMillisAndRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getDoubleAndRemove(java.lang.Object arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getDoubleAndRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.Double getDoubleAndRemove(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getDoubleAndRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getFloatAndRemove(java.lang.Object arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getFloatAndRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.lang.Float getFloatAndRemove(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getFloatAndRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getLongAndRemove(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getLongAndRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Long getLongAndRemove(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getLongAndRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getIntAndRemove(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getIntAndRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Integer getIntAndRemove(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getIntAndRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short getShortAndRemove(java.lang.Object arg0, short arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getShortAndRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Short getShortAndRemove(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getShortAndRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char getCharAndRemove(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getCharAndRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public java.lang.Character getCharAndRemove(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getCharAndRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte getByteAndRemove(java.lang.Object arg0, byte arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getByteAndRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Byte getByteAndRemove(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getByteAndRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getBooleanAndRemove(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getBooleanAndRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Boolean getBooleanAndRemove(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getBooleanAndRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getTimeMillis(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getTimeMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Long getTimeMillis(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getTimeMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getDouble(java.lang.Object arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.Double getDouble(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getFloat(java.lang.Object arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.lang.Float getFloat(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getLong(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Long getLong(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getInt(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Integer getInt(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short getShort(java.lang.Object arg0, short arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Short getShort(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char getChar(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public java.lang.Character getChar(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte getByte(java.lang.Object arg0, byte arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Byte getByte(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getBoolean(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Boolean getBoolean(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getAllAndRemove(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getAllAndRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getAll(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getAndRemove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getAndRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getAndRemove(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.getAndRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.AsciiString[] access$100(io.netty.handler.codec.http2.ReadOnlyHttp2Headers arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.pseudoHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.AsciiString[] access$200(io.netty.handler.codec.http2.ReadOnlyHttp2Headers arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.ReadOnlyHttp2Headers.otherHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
