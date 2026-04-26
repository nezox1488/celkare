package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/UPropertyAliases.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class UPropertyAliases {

    // ========== ПОЛЯ ==========
    private static final int IX_VALUE_MAPS_OFFSET = 0;
    private static final int IX_BYTE_TRIES_OFFSET = 1;
    private static final int IX_NAME_GROUPS_OFFSET = 2;
    private static final int IX_RESERVED3_OFFSET = 3;
    private int[] valueMaps;
    private byte[] bytesTries;
    private java.lang.String nameGroups;
    private static final com.ibm.icu.impl.UPropertyAliases$IsAcceptable IS_ACCEPTABLE;
    private static final int DATA_FORMAT = 1886282093;
    public static final com.ibm.icu.impl.UPropertyAliases INSTANCE;

    // ========== МЕТОДЫ ==========

    private void load(java.nio.ByteBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 116
        // Строковые константы: "pnames.icu: not enough indexes"
        // Числовые константы: 1886282093
        // Вызовы методов: com.ibm.icu.impl.ICUBinary.readHeader, java.nio.ByteBuffer.getInt, java.io.IOException.<init>, com.ibm.icu.impl.ICUBinary.getInts, java.nio.ByteBuffer.get и другие...
        // Доступ к полям: com.ibm.icu.impl.UPropertyAliases.IS_ACCEPTABLE, com.ibm.icu.impl.UPropertyAliases.valueMaps, com.ibm.icu.impl.UPropertyAliases.bytesTries, com.ibm.icu.impl.UPropertyAliases.nameGroups
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private UPropertyAliases() throws java.io.IOException {
        // Байткод инструкций: 9
        // Строковые константы: "pnames.icu"
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.ICUBinary.getRequiredData, com.ibm.icu.impl.UPropertyAliases.load
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int findProperty(int arg0) {
        // Байткод инструкций: 53
        // Доступ к полям: com.ibm.icu.impl.UPropertyAliases.valueMaps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int findPropertyValueNameGroup(int arg0, int arg1) {
        // Байткод инструкций: 97
        // Доступ к полям: com.ibm.icu.impl.UPropertyAliases.valueMaps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private java.lang.String getName(int arg0, int arg1) {
        // Байткод инструкций: 57
        // Строковые константы: "Invalid property (value) name ..."
        // Вызовы методов: java.lang.String.charAt, com.ibm.icu.impl.IllegalIcuArgumentException.<init>, java.lang.String.substring и другие...
        // Доступ к полям: com.ibm.icu.impl.UPropertyAliases.nameGroups
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int asciiToLowercase(int arg0) {
        // Байткод инструкций: 14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean containsName(com.ibm.icu.util.BytesTrie arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, com.ibm.icu.util.BytesTrie$Result.hasNext, com.ibm.icu.impl.UPropertyAliases.asciiToLowercase, com.ibm.icu.util.BytesTrie.next
        // Доступ к полям: com.ibm.icu.util.BytesTrie$Result.NO_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getPropertyName(int arg0, int arg1) {
        // Байткод инструкций: 34
        // Строковые константы: "Invalid property enum ", " (0x", ")"
        // Вызовы методов: com.ibm.icu.impl.UPropertyAliases.findProperty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Integer.toHexString, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.UPropertyAliases.valueMaps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPropertyValueName(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 63
        // Строковые константы: "Invalid property enum ", " (0x", ")" и еще 3
        // Вызовы методов: com.ibm.icu.impl.UPropertyAliases.findProperty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Integer.toHexString, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.impl.UPropertyAliases.valueMaps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int getPropertyOrValueEnum(int arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.util.BytesTrie.<init>, com.ibm.icu.impl.UPropertyAliases.containsName, com.ibm.icu.util.BytesTrie.getValue
        // Доступ к полям: com.ibm.icu.impl.UPropertyAliases.bytesTries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPropertyEnum(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.UPropertyAliases.getPropertyOrValueEnum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPropertyValueEnum(int arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Invalid property enum ", " (0x", ")" и еще 3
        // Вызовы методов: com.ibm.icu.impl.UPropertyAliases.findProperty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Integer.toHexString, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.impl.UPropertyAliases.valueMaps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPropertyValueEnumNoThrow(int arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.impl.UPropertyAliases.findProperty, com.ibm.icu.impl.UPropertyAliases.getPropertyOrValueEnum
        // Доступ к полям: com.ibm.icu.impl.UPropertyAliases.valueMaps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compare(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 91
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.impl.UPropertyAliases.asciiToLowercase и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
