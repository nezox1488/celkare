package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/ICUBinary$DatPackageReader.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class ICUBinary$DatPackageReader {

    // ========== ПОЛЯ ==========
    private static final int DATA_FORMAT = 1131245124;
    private static final com.ibm.icu.impl.ICUBinary$DatPackageReader$IsAcceptable IS_ACCEPTABLE;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private ICUBinary$DatPackageReader() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean validate(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 57
        // Числовые константы: 1131245124
        // Вызовы методов: com.ibm.icu.impl.ICUBinary.readHeader, java.nio.ByteBuffer.position, java.nio.ByteBuffer.getInt, java.nio.ByteBuffer.capacity, com.ibm.icu.impl.ICUBinary$DatPackageReader.getNameOffset и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUBinary$DatPackageReader.IS_ACCEPTABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean startsWithPackageName(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 53
        // Строковые константы: "icudt66b", "icudt66b"
        // Вызовы методов: java.lang.String.length, java.nio.ByteBuffer.get, java.lang.String.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.nio.ByteBuffer getData(java.nio.ByteBuffer arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.impl.ICUBinary$DatPackageReader.binarySearch, java.nio.ByteBuffer.duplicate, com.ibm.icu.impl.ICUBinary$DatPackageReader.getDataOffset, java.nio.ByteBuffer.position, java.nio.ByteBuffer.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void addBaseNamesInFolder(java.nio.ByteBuffer arg0, java.lang.String arg1, java.lang.String arg2, java.util.Set arg3) {
        // Байткод инструкций: 38
        // Вызовы методов: com.ibm.icu.impl.ICUBinary$DatPackageReader.binarySearch, java.nio.ByteBuffer.position, java.nio.ByteBuffer.getInt, java.lang.StringBuilder.<init>, com.ibm.icu.impl.ICUBinary$DatPackageReader.addBaseName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int binarySearch(java.nio.ByteBuffer arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 60
        // Строковые константы: "icudt66b"
        // Вызовы методов: java.nio.ByteBuffer.position, java.nio.ByteBuffer.getInt, com.ibm.icu.impl.ICUBinary$DatPackageReader.getNameOffset, java.lang.String.length, com.ibm.icu.impl.ICUBinary.compareKeys и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getNameOffset(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: java.nio.ByteBuffer.position, java.nio.ByteBuffer.getInt, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.ICUBinary$DatPackageReader.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getDataOffset(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: java.nio.ByteBuffer.position, java.nio.ByteBuffer.getInt, java.nio.ByteBuffer.capacity, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.ICUBinary$DatPackageReader.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean addBaseName(java.nio.ByteBuffer arg0, int arg1, java.lang.String arg2, java.lang.String arg3, java.lang.StringBuilder arg4, java.util.Set arg5) {
        // Байткод инструкций: 91
        // Строковые константы: "icudt66b"
        // Вызовы методов: com.ibm.icu.impl.ICUBinary$DatPackageReader.getNameOffset, java.lang.String.length, java.nio.ByteBuffer.get, java.lang.String.charAt, java.lang.StringBuilder.setLength и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
