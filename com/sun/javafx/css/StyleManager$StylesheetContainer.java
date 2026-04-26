package com.sun.javafx.css;

// Декомпилировано с демаппингом из: com/sun/javafx/css/StyleManager$StylesheetContainer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class StyleManager$StylesheetContainer {

    // ========== ПОЛЯ ==========
    final java.lang.String fname;
    final javafx.css.Stylesheet stylesheet;
    final com.sun.javafx.css.SelectorPartitioning selectorPartitioning;
    final com.sun.javafx.css.StyleManager$RefList parentUsers;
    final int hash;
    final byte[] checksum;
    boolean checksumInvalid;

    // ========== МЕТОДЫ ==========

    StyleManager$StylesheetContainer(java.lang.String arg0, javafx.css.Stylesheet arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.css.Stylesheet.getUrl, com.sun.javafx.css.StyleManager.calculateCheckSum, com.sun.javafx.css.StyleManager$StylesheetContainer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    StyleManager$StylesheetContainer(java.lang.String arg0, javafx.css.Stylesheet arg1, byte[] arg2) {
        // Байткод инструкций: 107
        // Вызовы методов: java.lang.Object.<init>, java.lang.String.hashCode, com.sun.javafx.css.SelectorPartitioning.<init>, javafx.css.Stylesheet.getRules, java.util.List.isEmpty и другие...
        // Доступ к полям: com.sun.javafx.css.StyleManager$StylesheetContainer.checksumInvalid, com.sun.javafx.css.StyleManager$StylesheetContainer.fname, com.sun.javafx.css.StyleManager$StylesheetContainer.hash, com.sun.javafx.css.StyleManager$StylesheetContainer.stylesheet, com.sun.javafx.css.StyleManager$StylesheetContainer.selectorPartitioning
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void invalidateChecksum() {
        // Байткод инструкций: 12
        // Доступ к полям: com.sun.javafx.css.StyleManager$StylesheetContainer.checksum, com.sun.javafx.css.StyleManager$StylesheetContainer.checksumInvalid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.css.StyleManager$StylesheetContainer.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Object.getClass, java.lang.String.equals
        // Доступ к полям: com.sun.javafx.css.StyleManager$StylesheetContainer.fname
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.css.StyleManager$StylesheetContainer.fname
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
