package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/SpoofChecker$SpoofData.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class SpoofChecker$SpoofData {

    // ========== ПОЛЯ ==========
    int[] fCFUKeys;
    short[] fCFUValues;
    java.lang.String fCFUStrings;
    private static final int DATA_FORMAT = 1130788128;
    private static final com.ibm.icu.text.SpoofChecker$SpoofData$IsAcceptable IS_ACCEPTABLE;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.text.SpoofChecker$SpoofData getDefault() {
        // Байткод инструкций: 20
        // Строковые константы: "Could not load default confusa...", "SpoofChecker", ""
        // Вызовы методов: com.ibm.icu.text.SpoofChecker$SpoofData$DefaultData.access$900, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.io.IOException.getMessage, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private SpoofChecker$SpoofData() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private SpoofChecker$SpoofData(java.nio.ByteBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Числовые константы: 1130788128
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.ICUBinary.readHeader, java.nio.ByteBuffer.mark, com.ibm.icu.text.SpoofChecker$SpoofData.readData
        // Доступ к полям: com.ibm.icu.text.SpoofChecker$SpoofData.IS_ACCEPTABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: java.util.Arrays.equals, com.ibm.icu.impl.Utility.sameObjects, java.lang.String.equals
        // Доступ к полям: com.ibm.icu.text.SpoofChecker$SpoofData.fCFUKeys, com.ibm.icu.text.SpoofChecker$SpoofData.fCFUValues, com.ibm.icu.text.SpoofChecker$SpoofData.fCFUStrings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Arrays.hashCode, java.lang.String.hashCode
        // Доступ к полям: com.ibm.icu.text.SpoofChecker$SpoofData.fCFUKeys, com.ibm.icu.text.SpoofChecker$SpoofData.fCFUValues, com.ibm.icu.text.SpoofChecker$SpoofData.fCFUStrings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void readData(java.nio.ByteBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 73
        // Строковые константы: "Bad Spoof Check Data."
        // Числовые константы: 944111087
        // Вызовы методов: java.nio.ByteBuffer.getInt, java.lang.IllegalArgumentException.<init>, java.nio.ByteBuffer.reset, com.ibm.icu.impl.ICUBinary.skipBytes, com.ibm.icu.impl.ICUBinary.getInts и другие...
        // Доступ к полям: com.ibm.icu.text.SpoofChecker$SpoofData.fCFUKeys, com.ibm.icu.text.SpoofChecker$SpoofData.fCFUValues, com.ibm.icu.text.SpoofChecker$SpoofData.fCFUStrings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void confusableLookup(int arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 56
        // Вызовы методов: com.ibm.icu.text.SpoofChecker$SpoofData.length, com.ibm.icu.text.SpoofChecker$SpoofData.codePointAt, java.lang.StringBuilder.appendCodePoint, com.ibm.icu.text.SpoofChecker$SpoofData.appendValueTo и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int length() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.SpoofChecker$SpoofData.fCFUKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int codePointAt(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.SpoofChecker$ConfusableDataUtils.keyToCodePoint
        // Доступ к полям: com.ibm.icu.text.SpoofChecker$SpoofData.fCFUKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void appendValueTo(int arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.text.SpoofChecker$ConfusableDataUtils.keyToLength, java.lang.StringBuilder.append
        // Доступ к полям: com.ibm.icu.text.SpoofChecker$SpoofData.fCFUKeys, com.ibm.icu.text.SpoofChecker$SpoofData.fCFUValues, com.ibm.icu.text.SpoofChecker$SpoofData.fCFUStrings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    SpoofChecker$SpoofData(com.ibm.icu.text.SpoofChecker$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.SpoofChecker$SpoofData.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    SpoofChecker$SpoofData(java.nio.ByteBuffer arg0, com.ibm.icu.text.SpoofChecker$1 arg1) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.SpoofChecker$SpoofData.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
