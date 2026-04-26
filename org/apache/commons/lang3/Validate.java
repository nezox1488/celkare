package org.apache.commons.lang3;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/Validate.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Validate {

    // ========== ПОЛЯ ==========
    private static final java.lang.String DEFAULT_NOT_NAN_EX_MESSAGE = "The validated value is not a number";
    private static final java.lang.String DEFAULT_FINITE_EX_MESSAGE = "The value is invalid: %f";
    private static final java.lang.String DEFAULT_EXCLUSIVE_BETWEEN_EX_MESSAGE = "The value %s is not in the specified exclusive range of %s to %s";
    private static final java.lang.String DEFAULT_INCLUSIVE_BETWEEN_EX_MESSAGE = "The value %s is not in the specified inclusive range of %s to %s";
    private static final java.lang.String DEFAULT_MATCHES_PATTERN_EX = "The string %s does not match the pattern %s";
    private static final java.lang.String DEFAULT_IS_NULL_EX_MESSAGE = "The validated object is null";
    private static final java.lang.String DEFAULT_IS_TRUE_EX_MESSAGE = "The validated expression is false";
    private static final java.lang.String DEFAULT_NO_NULL_ELEMENTS_ARRAY_EX_MESSAGE = "The validated array contains null element at index: %d";
    private static final java.lang.String DEFAULT_NO_NULL_ELEMENTS_COLLECTION_EX_MESSAGE = "The validated collection contains null element at index: %d";
    private static final java.lang.String DEFAULT_NOT_BLANK_EX_MESSAGE = "The validated character sequence is blank";
    private static final java.lang.String DEFAULT_NOT_EMPTY_ARRAY_EX_MESSAGE = "The validated array is empty";
    private static final java.lang.String DEFAULT_NOT_EMPTY_CHAR_SEQUENCE_EX_MESSAGE = "The validated character sequence is empty";
    private static final java.lang.String DEFAULT_NOT_EMPTY_COLLECTION_EX_MESSAGE = "The validated collection is empty";
    private static final java.lang.String DEFAULT_NOT_EMPTY_MAP_EX_MESSAGE = "The validated map is empty";
    private static final java.lang.String DEFAULT_VALID_INDEX_ARRAY_EX_MESSAGE = "The validated array index is invalid: %d";
    private static final java.lang.String DEFAULT_VALID_INDEX_CHAR_SEQUENCE_EX_MESSAGE = "The validated character sequence index is invalid: %d";
    private static final java.lang.String DEFAULT_VALID_INDEX_COLLECTION_EX_MESSAGE = "The validated collection index is invalid: %d";
    private static final java.lang.String DEFAULT_VALID_STATE_EX_MESSAGE = "The validated state is false";
    private static final java.lang.String DEFAULT_IS_ASSIGNABLE_EX_MESSAGE = "Cannot assign a %s to a %s";
    private static final java.lang.String DEFAULT_IS_INSTANCE_OF_EX_MESSAGE = "Expected type: %s, actual: %s";

    // ========== МЕТОДЫ ==========

    public Validate() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void isTrue(boolean arg0, java.lang.String arg1, long arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Long.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void isTrue(boolean arg0, java.lang.String arg1, double arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Double.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void isTrue(boolean arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void isTrue(boolean arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "The validated expression is fa..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Object notNull(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "The validated object is null"
        // Вызовы методов: org.apache.commons.lang3.Validate.notNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object notNull(java.lang.Object arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.String.format, java.lang.NullPointerException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] notEmpty(java.lang.Object[] arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.String.format, java.lang.NullPointerException.<init>, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] notEmpty(java.lang.Object[] arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "The validated array is empty"
        // Вызовы методов: org.apache.commons.lang3.Validate.notEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Collection notEmpty(java.util.Collection arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.String.format, java.lang.NullPointerException.<init>, java.util.Collection.isEmpty, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Collection notEmpty(java.util.Collection arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "The validated collection is em..."
        // Вызовы методов: org.apache.commons.lang3.Validate.notEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Map notEmpty(java.util.Map arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.String.format, java.lang.NullPointerException.<init>, java.util.Map.isEmpty, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Map notEmpty(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "The validated map is empty"
        // Вызовы методов: org.apache.commons.lang3.Validate.notEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.CharSequence notEmpty(java.lang.CharSequence arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.String.format, java.lang.NullPointerException.<init>, java.lang.CharSequence.length, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.CharSequence notEmpty(java.lang.CharSequence arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "The validated character sequen..."
        // Вызовы методов: org.apache.commons.lang3.Validate.notEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.CharSequence notBlank(java.lang.CharSequence arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.String.format, java.lang.NullPointerException.<init>, org.apache.commons.lang3.StringUtils.isBlank, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.CharSequence notBlank(java.lang.CharSequence arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "The validated character sequen..."
        // Вызовы методов: org.apache.commons.lang3.Validate.notBlank
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] noNullElements(java.lang.Object[] arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 32
        // Вызовы методов: org.apache.commons.lang3.Validate.notNull, java.lang.Integer.valueOf, org.apache.commons.lang3.ArrayUtils.add, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] noNullElements(java.lang.Object[] arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "The validated array contains n..."
        // Вызовы методов: org.apache.commons.lang3.Validate.noNullElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Iterable noNullElements(java.lang.Iterable arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 38
        // Вызовы методов: org.apache.commons.lang3.Validate.notNull, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Integer.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Iterable noNullElements(java.lang.Iterable arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "The validated collection conta..."
        // Вызовы методов: org.apache.commons.lang3.Validate.noNullElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] validIndex(java.lang.Object[] arg0, int arg1, java.lang.String arg2, java.lang.Object[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.commons.lang3.Validate.notNull, java.lang.String.format, java.lang.IndexOutOfBoundsException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] validIndex(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "The validated array index is i..."
        // Вызовы методов: java.lang.Integer.valueOf, org.apache.commons.lang3.Validate.validIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Collection validIndex(java.util.Collection arg0, int arg1, java.lang.String arg2, java.lang.Object[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.commons.lang3.Validate.notNull, java.util.Collection.size, java.lang.String.format, java.lang.IndexOutOfBoundsException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Collection validIndex(java.util.Collection arg0, int arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "The validated collection index..."
        // Вызовы методов: java.lang.Integer.valueOf, org.apache.commons.lang3.Validate.validIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.CharSequence validIndex(java.lang.CharSequence arg0, int arg1, java.lang.String arg2, java.lang.Object[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.commons.lang3.Validate.notNull, java.lang.CharSequence.length, java.lang.String.format, java.lang.IndexOutOfBoundsException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.CharSequence validIndex(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "The validated character sequen..."
        // Вызовы методов: java.lang.Integer.valueOf, org.apache.commons.lang3.Validate.validIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void validState(boolean arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "The validated state is false"
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void validState(boolean arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.String.format, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void matchesPattern(java.lang.CharSequence arg0, java.lang.String arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "The string %s does not match t..."
        // Вызовы методов: java.util.regex.Pattern.matches, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void matchesPattern(java.lang.CharSequence arg0, java.lang.String arg1, java.lang.String arg2, java.lang.Object[] arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.regex.Pattern.matches, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void notNaN(double arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "The validated value is not a n..."
        // Вызовы методов: org.apache.commons.lang3.Validate.notNaN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void notNaN(double arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Double.isNaN, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void finite(double arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "The value is invalid: %f"
        // Вызовы методов: java.lang.Double.valueOf, org.apache.commons.lang3.Validate.finite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void finite(double arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Double.isNaN, java.lang.Double.isInfinite, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void inclusiveBetween(java.lang.Object arg0, java.lang.Object arg1, java.lang.Comparable arg2) {
        // Байткод инструкций: 31
        // Строковые константы: "The value %s is not in the spe..."
        // Вызовы методов: java.lang.Comparable.compareTo, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void inclusiveBetween(java.lang.Object arg0, java.lang.Object arg1, java.lang.Comparable arg2, java.lang.String arg3, java.lang.Object[] arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Comparable.compareTo, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void inclusiveBetween(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "The value %s is not in the spe..."
        // Вызовы методов: java.lang.Long.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void inclusiveBetween(long arg0, long arg1, long arg2, java.lang.String arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void inclusiveBetween(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "The value %s is not in the spe..."
        // Вызовы методов: java.lang.Double.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void inclusiveBetween(double arg0, double arg1, double arg2, java.lang.String arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void exclusiveBetween(java.lang.Object arg0, java.lang.Object arg1, java.lang.Comparable arg2) {
        // Байткод инструкций: 31
        // Строковые константы: "The value %s is not in the spe..."
        // Вызовы методов: java.lang.Comparable.compareTo, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void exclusiveBetween(java.lang.Object arg0, java.lang.Object arg1, java.lang.Comparable arg2, java.lang.String arg3, java.lang.Object[] arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Comparable.compareTo, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void exclusiveBetween(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "The value %s is not in the spe..."
        // Вызовы методов: java.lang.Long.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void exclusiveBetween(long arg0, long arg1, long arg2, java.lang.String arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void exclusiveBetween(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "The value %s is not in the spe..."
        // Вызовы методов: java.lang.Double.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void exclusiveBetween(double arg0, double arg1, double arg2, java.lang.String arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void isInstanceOf(java.lang.Class arg0, java.lang.Object arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "Expected type: %s, actual: %s", "null"
        // Вызовы методов: java.lang.Class.isInstance, java.lang.Class.getName, java.lang.Object.getClass, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void isInstanceOf(java.lang.Class arg0, java.lang.Object arg1, java.lang.String arg2, java.lang.Object[] arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Class.isInstance, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void isAssignableFrom(java.lang.Class arg0, java.lang.Class arg1) {
        // Байткод инструкций: 30
        // Строковые константы: "Cannot assign a %s to a %s", "null"
        // Вызовы методов: java.lang.Class.isAssignableFrom, java.lang.Class.getName, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void isAssignableFrom(java.lang.Class arg0, java.lang.Class arg1, java.lang.String arg2, java.lang.Object[] arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Class.isAssignableFrom, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
