package org.apache.commons.lang3;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/EnumUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class EnumUtils {

    // ========== ПОЛЯ ==========
    private static final java.lang.String NULL_ELEMENTS_NOT_PERMITTED = "null elements not permitted";
    private static final java.lang.String CANNOT_STORE_S_S_VALUES_IN_S_BITS = "Cannot store %s %s values in %s bits";
    private static final java.lang.String S_DOES_NOT_SEEM_TO_BE_AN_ENUM_TYPE = "%s does not seem to be an Enum type";
    private static final java.lang.String ENUM_CLASS_MUST_BE_DEFINED = "EnumClass must be defined.";

    // ========== МЕТОДЫ ==========

    public EnumUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.Map getEnumMap(java.lang.Class arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.LinkedHashMap.<init>, java.lang.Class.getEnumConstants, java.lang.Enum.name, java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List getEnumList(java.lang.Class arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Class.getEnumConstants, java.util.Arrays.asList, java.util.ArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isValidEnum(java.lang.Class arg0, java.lang.String arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.Enum getEnum(java.lang.Class arg0, java.lang.String arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long generateBitVector(java.lang.Class arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 41
        // Строковые константы: "null elements not permitted"
        // Вызовы методов: org.apache.commons.lang3.EnumUtils.checkBitVectorable, org.apache.commons.lang3.Validate.notNull, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long[] generateBitVectors(java.lang.Class arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 81
        // Строковые константы: "null elements not permitted"
        // Вызовы методов: org.apache.commons.lang3.EnumUtils.asEnum, org.apache.commons.lang3.Validate.notNull, java.util.EnumSet.noneOf, java.lang.Iterable.iterator, java.util.Iterator.hasNext и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long generateBitVector(java.lang.Class arg0, java.lang.Enum[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.Validate.noNullElements, java.util.Arrays.asList, org.apache.commons.lang3.EnumUtils.generateBitVector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long[] generateBitVectors(java.lang.Class arg0, java.lang.Enum[] arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: org.apache.commons.lang3.EnumUtils.asEnum, org.apache.commons.lang3.Validate.noNullElements, java.util.EnumSet.noneOf, java.util.Collections.addAll, java.lang.Class.getEnumConstants и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.EnumSet processBitVector(java.lang.Class arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.commons.lang3.EnumUtils.checkBitVectorable, java.lang.Class.getEnumConstants, org.apache.commons.lang3.EnumUtils.processBitVectors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.EnumSet processBitVectors(java.lang.Class arg0, long[] arg1) {
        // Байткод инструкций: 60
        // Вызовы методов: org.apache.commons.lang3.EnumUtils.asEnum, java.util.EnumSet.noneOf, org.apache.commons.lang3.Validate.notNull, org.apache.commons.lang3.ArrayUtils.clone, org.apache.commons.lang3.ArrayUtils.reverse и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Class checkBitVectorable(java.lang.Class arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "Cannot store %s %s values in %..."
        // Вызовы методов: org.apache.commons.lang3.EnumUtils.asEnum, java.lang.Class.getEnumConstants, java.lang.Integer.valueOf, java.lang.Class.getSimpleName, org.apache.commons.lang3.Validate.isTrue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Class asEnum(java.lang.Class arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "EnumClass must be defined.", "%s does not seem to be an Enum..."
        // Вызовы методов: org.apache.commons.lang3.Validate.notNull, java.lang.Class.isEnum, org.apache.commons.lang3.Validate.isTrue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
