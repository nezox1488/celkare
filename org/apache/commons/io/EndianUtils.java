package org.apache.commons.io;

// Декомпилировано с демаппингом из: org/apache/commons/io/EndianUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class EndianUtils {

    // ========== МЕТОДЫ ==========

    public EndianUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static short swapShort(short arg0) {
        // Байткод инструкций: 17
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int swapInteger(int arg0) {
        // Байткод инструкций: 32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long swapLong(long arg0) {
        // Байткод инструкций: 64
        // Числовые константы: 255, 255, 255, 255, 255 и еще 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static float swapFloat(float arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Float.floatToIntBits, org.apache.commons.io.EndianUtils.swapInteger, java.lang.Float.intBitsToFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static double swapDouble(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Double.doubleToLongBits, org.apache.commons.io.EndianUtils.swapLong, java.lang.Double.longBitsToDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static void writeSwappedShort(byte[] arg0, int arg1, short arg2) {
        // Байткод инструкций: 23
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static short readSwappedShort(byte[] arg0, int arg1) {
        // Байткод инструкций: 21
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int readSwappedUnsignedShort(byte[] arg0, int arg1) {
        // Байткод инструкций: 20
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void writeSwappedInteger(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 45
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int readSwappedInteger(byte[] arg0, int arg1) {
        // Байткод инструкций: 40
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long readSwappedUnsignedInteger(byte[] arg0, int arg1) {
        // Байткод инструкций: 48
        // Числовые константы: 4294967295
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void writeSwappedLong(byte[] arg0, int arg1, long arg2) {
        // Байткод инструкций: 97
        // Числовые константы: 255, 255, 255, 255, 255 и еще 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long readSwappedLong(byte[] arg0, int arg1) {
        // Байткод инструкций: 20
        // Числовые константы: 4294967295
        // Вызовы методов: org.apache.commons.io.EndianUtils.readSwappedInteger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void writeSwappedFloat(byte[] arg0, int arg1, float arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Float.floatToIntBits, org.apache.commons.io.EndianUtils.writeSwappedInteger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float readSwappedFloat(byte[] arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.EndianUtils.readSwappedInteger, java.lang.Float.intBitsToFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static void writeSwappedDouble(byte[] arg0, int arg1, double arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Double.doubleToLongBits, org.apache.commons.io.EndianUtils.writeSwappedLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static double readSwappedDouble(byte[] arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.EndianUtils.readSwappedLong, java.lang.Double.longBitsToDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static void writeSwappedShort(java.io.OutputStream arg0, short arg1) throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: java.io.OutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static short readSwappedShort(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.commons.io.EndianUtils.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int readSwappedUnsignedShort(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.io.EndianUtils.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void writeSwappedInteger(java.io.OutputStream arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 33
        // Вызовы методов: java.io.OutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int readSwappedInteger(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.commons.io.EndianUtils.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long readSwappedUnsignedInteger(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 44
        // Числовые константы: 4294967295
        // Вызовы методов: org.apache.commons.io.EndianUtils.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void writeSwappedLong(java.io.OutputStream arg0, long arg1) throws java.io.IOException {
        // Байткод инструкций: 73
        // Числовые константы: 255, 255, 255, 255, 255 и еще 3
        // Вызовы методов: java.io.OutputStream.write и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long readSwappedLong(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.commons.io.EndianUtils.read, org.apache.commons.io.EndianUtils.readSwappedLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void writeSwappedFloat(java.io.OutputStream arg0, float arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Float.floatToIntBits, org.apache.commons.io.EndianUtils.writeSwappedInteger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float readSwappedFloat(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.EndianUtils.readSwappedInteger, java.lang.Float.intBitsToFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static void writeSwappedDouble(java.io.OutputStream arg0, double arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Double.doubleToLongBits, org.apache.commons.io.EndianUtils.writeSwappedLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static double readSwappedDouble(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.EndianUtils.readSwappedLong, java.lang.Double.longBitsToDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static int read(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Строковые константы: "Unexpected EOF reached"
        // Вызовы методов: java.io.InputStream.read, java.io.EOFException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
