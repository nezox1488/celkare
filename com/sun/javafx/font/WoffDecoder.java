package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/WoffDecoder.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class WoffDecoder extends com.sun.javafx.font.FontFileWriter {

    // ========== ПОЛЯ ==========
    com.sun.javafx.font.WoffDecoder$WoffHeader woffHeader;
    com.sun.javafx.font.WoffDecoder$WoffDirectoryEntry[] woffTableDirectory;

    // ========== МЕТОДЫ ==========

    public WoffDecoder() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.font.FontFileWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void decode(com.sun.javafx.font.FontFileReader arg0) throws java.lang.Exception {
        // Байткод инструкций: 158
        // Строковые константы: "WoffDecoder: failure reading h...", "WoffDecoder: invalid flavor", "WoffDecoder: failure expanding..."
        // Числовые константы: 65536, 1953658213, 1330926671
        // Вызовы методов: com.sun.javafx.font.FontFileReader.reset, com.sun.javafx.font.WoffDecoder.initWoffTables, java.lang.Exception.<init>, com.sun.javafx.font.WoffDecoder.setLength, com.sun.javafx.font.WoffDecoder.writeHeader и другие...
        // Доступ к полям: com.sun.javafx.font.WoffDecoder.woffHeader, com.sun.javafx.font.WoffDecoder.woffTableDirectory, com.sun.javafx.font.WoffDecoder$WoffHeader.flavor, com.sun.javafx.font.WoffDecoder$WoffHeader.numTables, com.sun.javafx.font.WoffDecoder$WoffHeader.totalSfntSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void initWoffTables(com.sun.javafx.font.FontFileReader arg0) throws java.lang.Exception {
        // Байткод инструкций: 199
        // Строковые константы: "WoffDecoder: invalid filesize", "WoffDecoder: invalid signature", "WoffDecoder: invalid reserved ..." и еще 7
        // Числовые константы: 44, 2001684038
        // Вызовы методов: com.sun.javafx.font.FontFileReader.getLength, java.lang.Exception.<init>, com.sun.javafx.font.FontFileReader.readBlock, com.sun.javafx.font.WoffDecoder$WoffHeader.<init>, com.sun.javafx.font.WoffDecoder$WoffDirectoryEntry.<init> и другие...
        // Доступ к полям: com.sun.javafx.font.WoffDecoder$WoffHeader.numTables, com.sun.javafx.font.WoffDecoder$WoffHeader.signature, com.sun.javafx.font.WoffDecoder$WoffHeader.reserved, com.sun.javafx.font.WoffDecoder$WoffDirectoryEntry.tag, com.sun.javafx.font.WoffDecoder$WoffDirectoryEntry.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int lambda$decode$0(com.sun.javafx.font.WoffDecoder$WoffDirectoryEntry arg0, com.sun.javafx.font.WoffDecoder$WoffDirectoryEntry arg1) {
        // Байткод инструкций: 6
        // Доступ к полям: com.sun.javafx.font.WoffDecoder$WoffDirectoryEntry.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
