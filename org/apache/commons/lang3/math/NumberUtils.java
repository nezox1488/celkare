package org.apache.commons.lang3.math;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/math/NumberUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class NumberUtils {

    // ========== ПОЛЯ ==========
    public static final java.lang.Long LONG_ZERO;
    public static final java.lang.Long LONG_ONE;
    public static final java.lang.Long LONG_MINUS_ONE;
    public static final java.lang.Integer INTEGER_ZERO;
    public static final java.lang.Integer INTEGER_ONE;
    public static final java.lang.Integer INTEGER_MINUS_ONE;
    public static final java.lang.Short SHORT_ZERO;
    public static final java.lang.Short SHORT_ONE;
    public static final java.lang.Short SHORT_MINUS_ONE;
    public static final java.lang.Byte BYTE_ZERO;
    public static final java.lang.Byte BYTE_ONE;
    public static final java.lang.Byte BYTE_MINUS_ONE;
    public static final java.lang.Double DOUBLE_ZERO;
    public static final java.lang.Double DOUBLE_ONE;
    public static final java.lang.Double DOUBLE_MINUS_ONE;
    public static final java.lang.Float FLOAT_ZERO;
    public static final java.lang.Float FLOAT_ONE;
    public static final java.lang.Float FLOAT_MINUS_ONE;

    // ========== МЕТОДЫ ==========

    public NumberUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int toInt(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.math.NumberUtils.toInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int toInt(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Integer.parseInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long toLong(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.math.NumberUtils.toLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long toLong(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Long.parseLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static float toFloat(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.math.NumberUtils.toFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float toFloat(java.lang.String arg0, float arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Float.parseFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static double toDouble(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.math.NumberUtils.toDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static double toDouble(java.lang.String arg0, double arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Double.parseDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static byte toByte(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.math.NumberUtils.toByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static byte toByte(java.lang.String arg0, byte arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Byte.parseByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static short toShort(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.math.NumberUtils.toShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static short toShort(java.lang.String arg0, short arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Short.parseShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.Number createNumber(java.lang.String arg0) throws java.lang.NumberFormatException {
        // Байткод инструкций: 513
        // Строковые константы: "A blank string is not a valid ...", "0x", "0X" и еще 8
        // Вызовы методов: org.apache.commons.lang3.StringUtils.isBlank, java.lang.NumberFormatException.<init>, java.lang.String.startsWith, java.lang.String.length, java.lang.String.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getMantissa(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.length, org.apache.commons.lang3.math.NumberUtils.getMantissa
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getMantissa(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.String.charAt, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isAllZeros(java.lang.String arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.Float createFloat(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Float.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Double createDouble(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Double.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Integer createInteger(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Integer.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Long createLong(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Long.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.math.BigInteger createBigInteger(java.lang.String arg0) {
        // Байткод инструкций: 78
        // Строковые константы: "-", "0x", "0X" и еще 2
        // Вызовы методов: java.lang.String.startsWith, java.lang.String.length, java.lang.String.substring, java.math.BigInteger.<init>, java.math.BigInteger.negate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.math.BigDecimal createBigDecimal(java.lang.String arg0) {
        // Байткод инструкций: 37
        // Строковые константы: "A blank string is not a valid ...", "--", " is not a valid number."
        // Вызовы методов: org.apache.commons.lang3.StringUtils.isBlank, java.lang.NumberFormatException.<init>, java.lang.String.trim, java.lang.String.startsWith, java.lang.StringBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long min(long[] arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.commons.lang3.math.NumberUtils.validateArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int min(int[] arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.commons.lang3.math.NumberUtils.validateArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static short min(short[] arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.commons.lang3.math.NumberUtils.validateArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static byte min(byte[] arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.commons.lang3.math.NumberUtils.validateArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static double min(double[] arg0) {
        // Байткод инструкций: 37
        // Числовые константы: NaN
        // Вызовы методов: org.apache.commons.lang3.math.NumberUtils.validateArray, java.lang.Double.isNaN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static float min(float[] arg0) {
        // Байткод инструкций: 37
        // Числовые константы: NaN
        // Вызовы методов: org.apache.commons.lang3.math.NumberUtils.validateArray, java.lang.Float.isNaN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static long max(long[] arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.commons.lang3.math.NumberUtils.validateArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int max(int[] arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.commons.lang3.math.NumberUtils.validateArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static short max(short[] arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.commons.lang3.math.NumberUtils.validateArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static byte max(byte[] arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.commons.lang3.math.NumberUtils.validateArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static double max(double[] arg0) {
        // Байткод инструкций: 37
        // Числовые константы: NaN
        // Вызовы методов: org.apache.commons.lang3.math.NumberUtils.validateArray, java.lang.Double.isNaN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static float max(float[] arg0) {
        // Байткод инструкций: 37
        // Числовые константы: NaN
        // Вызовы методов: org.apache.commons.lang3.math.NumberUtils.validateArray, java.lang.Float.isNaN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private static void validateArray(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "The Array must not be null", "Array cannot be empty."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.reflect.Array.getLength, org.apache.commons.lang3.Validate.isTrue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long min(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int min(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static short min(short arg0, short arg1, short arg2) {
        // Байткод инструкций: 14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static byte min(byte arg0, byte arg1, byte arg2) {
        // Байткод инструкций: 14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static double min(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Math.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static float min(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Math.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static long max(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int max(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static short max(short arg0, short arg1, short arg2) {
        // Байткод инструкций: 14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static byte max(byte arg0, byte arg1, byte arg2) {
        // Байткод инструкций: 14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static double max(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Math.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static float max(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Math.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static boolean isDigits(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.StringUtils.isNumeric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isNumber(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.math.NumberUtils.isCreatable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isCreatable(java.lang.String arg0) {
        // Байткод инструкций: 392
        // Вызовы методов: org.apache.commons.lang3.StringUtils.isEmpty, java.lang.String.toCharArray, java.lang.Character.isDigit и другие...
        // Доступ к полям: org.apache.commons.lang3.SystemUtils.IS_JAVA_1_6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isParsable(java.lang.String arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: org.apache.commons.lang3.StringUtils.isEmpty, java.lang.String.length, java.lang.String.charAt, org.apache.commons.lang3.math.NumberUtils.withDecimalsParsing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean withDecimalsParsing(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.lang.Character.isDigit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int compare(int arg0, int arg1) {
        // Байткод инструкций: 15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compare(long arg0, long arg1) {
        // Байткод инструкций: 17
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compare(short arg0, short arg1) {
        // Байткод инструкций: 15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compare(byte arg0, byte arg1) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
