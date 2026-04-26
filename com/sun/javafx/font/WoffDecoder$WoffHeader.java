package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/WoffDecoder$WoffHeader.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class WoffDecoder$WoffHeader {

    // ========== ПОЛЯ ==========
    int signature;
    int flavor;
    int length;
    short numTables;
    short reserved;
    int totalSfntSize;
    short majorVersion;
    short minorVersion;
    int metaOffset;
    int metaLength;
    int metaOrigLength;
    int privateOffset;
    int privateLength;

    // ========== МЕТОДЫ ==========

    WoffDecoder$WoffHeader(com.sun.javafx.font.FontFileReader$Buffer arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.font.FontFileReader$Buffer.getInt, com.sun.javafx.font.FontFileReader$Buffer.getShort и другие...
        // Доступ к полям: com.sun.javafx.font.WoffDecoder$WoffHeader.signature, com.sun.javafx.font.WoffDecoder$WoffHeader.flavor, com.sun.javafx.font.WoffDecoder$WoffHeader.length, com.sun.javafx.font.WoffDecoder$WoffHeader.numTables, com.sun.javafx.font.WoffDecoder$WoffHeader.reserved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
