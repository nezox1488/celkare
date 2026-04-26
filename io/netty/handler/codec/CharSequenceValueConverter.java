package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/CharSequenceValueConverter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CharSequenceValueConverter implements io.netty.handler.codec.ValueConverter {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.CharSequenceValueConverter INSTANCE;
    private static final io.netty.util.AsciiString TRUE_ASCII;

    // ========== МЕТОДЫ ==========

    public CharSequenceValueConverter() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.CharSequence convertObject(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence convertInt(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence convertLong(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence convertDouble(double arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence convertChar(char arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence convertBoolean(boolean arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence convertFloat(float arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean convertToBoolean(java.lang.CharSequence arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.AsciiString.contentEqualsIgnoreCase
        // Доступ к полям: io.netty.handler.codec.CharSequenceValueConverter.TRUE_ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.CharSequence convertByte(byte arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte convertToByte(java.lang.CharSequence arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.util.AsciiString.byteAt, java.lang.CharSequence.toString, java.lang.Byte.parseByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public char convertToChar(java.lang.CharSequence arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.CharSequence.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public java.lang.CharSequence convertShort(short arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short convertToShort(java.lang.CharSequence arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.AsciiString.parseShort, java.lang.CharSequence.toString, java.lang.Short.parseShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int convertToInt(java.lang.CharSequence arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.AsciiString.parseInt, java.lang.CharSequence.toString, java.lang.Integer.parseInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long convertToLong(java.lang.CharSequence arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.AsciiString.parseLong, java.lang.CharSequence.toString, java.lang.Long.parseLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.CharSequence convertTimeMillis(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Date.<init>, io.netty.handler.codec.DateFormatter.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long convertToTimeMillis(java.lang.CharSequence arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "header can't be parsed into a ..."
        // Вызовы методов: io.netty.handler.codec.DateFormatter.parseHttpDate, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.text.ParseException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public float convertToFloat(java.lang.CharSequence arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.AsciiString.parseFloat, java.lang.CharSequence.toString, java.lang.Float.parseFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public double convertToDouble(java.lang.CharSequence arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.AsciiString.parseDouble, java.lang.CharSequence.toString, java.lang.Double.parseDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double convertToDouble(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.CharSequenceValueConverter.convertToDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.Object convertDouble(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.CharSequenceValueConverter.convertDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float convertToFloat(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.CharSequenceValueConverter.convertToFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.lang.Object convertFloat(float arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.CharSequenceValueConverter.convertFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long convertToTimeMillis(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.CharSequenceValueConverter.convertToTimeMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Object convertTimeMillis(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.CharSequenceValueConverter.convertTimeMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long convertToLong(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.CharSequenceValueConverter.convertToLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Object convertLong(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.CharSequenceValueConverter.convertLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int convertToInt(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.CharSequenceValueConverter.convertToInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object convertInt(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.CharSequenceValueConverter.convertInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short convertToShort(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.CharSequenceValueConverter.convertToShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object convertShort(short arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.CharSequenceValueConverter.convertShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char convertToChar(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.CharSequenceValueConverter.convertToChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public java.lang.Object convertChar(char arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.CharSequenceValueConverter.convertChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte convertToByte(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.CharSequenceValueConverter.convertToByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object convertByte(byte arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.CharSequenceValueConverter.convertByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean convertToBoolean(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.CharSequenceValueConverter.convertToBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object convertBoolean(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.CharSequenceValueConverter.convertBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object convertObject(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.CharSequenceValueConverter.convertObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
