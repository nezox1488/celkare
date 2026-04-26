package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/AndroidFontFinder$1.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class AndroidFontFinder$1 extends org.xml.sax.helpers.DefaultHandler {

    // ========== ПОЛЯ ==========
    private static final char DASH = 45;
    private static final java.lang.String FAMILY = "family";
    private static final java.lang.String FILE = "file";
    private static final java.lang.String FILESET = "fileset";
    private static final java.lang.String NAME = "name";
    private static final java.lang.String NAMESET = "nameset";
    private static final char SPACE = 32;
    final java.util.List filesets;
    boolean inFamily;
    boolean inFile;
    boolean inFileset;
    boolean inName;
    boolean inNameset;
    private final java.util.List namesets;
    private final java.lang.String[] styles;
    final java.util.HashMap val$fontToFileMap;
    final java.util.HashMap val$fontToFamilyNameMap;
    final java.util.HashMap val$familyToFontListMap;

    // ========== МЕТОДЫ ==========

    AndroidFontFinder$1(java.util.HashMap arg0, java.util.HashMap arg1, java.util.HashMap arg2) {
        // Байткод инструкций: 57
        // Строковые константы: "regular", "bold", "italic" и еще 1
        // Вызовы методов: org.xml.sax.helpers.DefaultHandler.<init>, java.util.ArrayList.<init> и другие...
        // Доступ к полям: com.sun.javafx.font.AndroidFontFinder$1.val$fontToFileMap, com.sun.javafx.font.AndroidFontFinder$1.val$fontToFamilyNameMap, com.sun.javafx.font.AndroidFontFinder$1.val$familyToFontListMap, com.sun.javafx.font.AndroidFontFinder$1.filesets, com.sun.javafx.font.AndroidFontFinder$1.inFamily
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void characters(char[] arg0, int arg1, int arg2) throws org.xml.sax.SAXException {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.String.<init>, java.lang.String.toLowerCase, java.util.List.add
        // Доступ к полям: com.sun.javafx.font.AndroidFontFinder$1.inName, com.sun.javafx.font.AndroidFontFinder$1.namesets, com.sun.javafx.font.AndroidFontFinder$1.inFile, com.sun.javafx.font.AndroidFontFinder$1.filesets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void endElement(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) throws org.xml.sax.SAXException {
        // Байткод инструкций: 140
        // Строковые константы: "family", "nameset", "fileset" и еще 2
        // Вызовы методов: java.lang.String.equalsIgnoreCase, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.String.replace и другие...
        // Доступ к полям: com.sun.javafx.font.AndroidFontFinder$1.namesets, com.sun.javafx.font.AndroidFontFinder$1.filesets, com.sun.javafx.font.AndroidFontFinder$1.styles, java.io.File.separator, com.sun.javafx.font.AndroidFontFinder$1.val$fontToFileMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void startElement(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, org.xml.sax.Attributes arg3) throws org.xml.sax.SAXException {
        // Байткод инструкций: 51
        // Строковые константы: "family", "nameset", "fileset" и еще 2
        // Вызовы методов: java.lang.String.equalsIgnoreCase, java.util.List.clear и другие...
        // Доступ к полям: com.sun.javafx.font.AndroidFontFinder$1.inFamily, com.sun.javafx.font.AndroidFontFinder$1.namesets, com.sun.javafx.font.AndroidFontFinder$1.filesets, com.sun.javafx.font.AndroidFontFinder$1.inNameset, com.sun.javafx.font.AndroidFontFinder$1.inFileset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
