package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/UnicodeRegex.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class UnicodeRegex implements java.lang.Cloneable, com.ibm.icu.util.Freezable, com.ibm.icu.text.StringTransform {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.text.SymbolTable symbolTable;
    private static final com.ibm.icu.impl.UnicodeRegex STANDARD;
    private java.lang.String bnfCommentString;
    private java.lang.String bnfVariableInfix;
    private java.lang.String bnfLineSeparator;
    private java.util.Comparator LongestFirst;

    // ========== МЕТОДЫ ==========

    public UnicodeRegex() {
        // Байткод инструкций: 18
        // Строковые константы: "#", "=", "\n"
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.UnicodeRegex$1.<init>
        // Доступ к полям: com.ibm.icu.impl.UnicodeRegex.bnfCommentString, com.ibm.icu.impl.UnicodeRegex.bnfVariableInfix, com.ibm.icu.impl.UnicodeRegex.bnfLineSeparator, com.ibm.icu.impl.UnicodeRegex.LongestFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.SymbolTable getSymbolTable() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.UnicodeRegex.symbolTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.UnicodeRegex setSymbolTable(com.ibm.icu.text.SymbolTable arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.UnicodeRegex.symbolTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String transform(java.lang.String arg0) {
        // Байткод инструкций: 109
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.text.UnicodeSet.<init>, java.text.ParsePosition.<init>, java.lang.String.length, java.lang.String.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String fix(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.UnicodeRegex.transform
        // Доступ к полям: com.ibm.icu.impl.UnicodeRegex.STANDARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.regex.Pattern compile(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.UnicodeRegex.transform, java.util.regex.Pattern.compile
        // Доступ к полям: com.ibm.icu.impl.UnicodeRegex.STANDARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.regex.Pattern compile(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.UnicodeRegex.transform, java.util.regex.Pattern.compile
        // Доступ к полям: com.ibm.icu.impl.UnicodeRegex.STANDARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String compileBnf(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "\r\n?|\n"
        // Вызовы методов: java.lang.String.split, java.util.Arrays.asList, com.ibm.icu.impl.UnicodeRegex.compileBnf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String compileBnf(java.util.List arg0) {
        // Байткод инструкций: 112
        // Строковые константы: "Not a single root: "
        // Вызовы методов: com.ibm.icu.impl.UnicodeRegex.getVariables, java.util.Map.keySet, java.util.LinkedHashSet.<init>, java.util.Map.entrySet, java.util.Set.iterator и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getBnfCommentString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.UnicodeRegex.bnfCommentString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setBnfCommentString(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.UnicodeRegex.bnfCommentString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getBnfVariableInfix() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.UnicodeRegex.bnfVariableInfix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setBnfVariableInfix(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.UnicodeRegex.bnfVariableInfix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getBnfLineSeparator() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.UnicodeRegex.bnfLineSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setBnfLineSeparator(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.UnicodeRegex.bnfLineSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.List appendLines(java.util.List arg0, java.lang.String arg1, java.lang.String arg2) throws java.io.IOException {
        // Байткод инструкций: 23
        // Вызовы методов: java.io.FileInputStream.<init>, com.ibm.icu.impl.UnicodeRegex.appendLines, java.io.InputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List appendLines(java.util.List arg0, java.io.InputStream arg1, java.lang.String arg2) throws java.io.UnsupportedEncodingException, java.io.IOException {
        // Байткод инструкций: 31
        // Строковые константы: "UTF-8"
        // Вызовы методов: java.io.InputStreamReader.<init>, java.io.BufferedReader.<init>, java.io.BufferedReader.readLine, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.UnicodeRegex cloneAsThawed() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.clone, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.UnicodeRegex freeze() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isFrozen() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int processSet(java.lang.String arg0, int arg1, java.lang.StringBuilder arg2, com.ibm.icu.text.UnicodeSet arg3, java.text.ParsePosition arg4) {
        // Байткод инструкций: 48
        // Строковые константы: "Error in "
        // Вызовы методов: java.text.ParsePosition.setIndex, com.ibm.icu.text.UnicodeSet.clear, com.ibm.icu.text.UnicodeSet.applyPattern, com.ibm.icu.text.UnicodeSet.complement, com.ibm.icu.text.UnicodeSet.toPattern
        // Доступ к полям: com.ibm.icu.impl.UnicodeRegex.symbolTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private java.util.Map getVariables(java.util.List arg0) {
        // Байткод инструкций: 200
        // Строковые константы: ";", "Missing ';' before ", ") " и еще 4
        // Числовые константы: 65279
        // Вызовы методов: java.util.TreeMap.<init>, java.lang.StringBuffer.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.ibm.icu.impl.UnicodeRegex.LongestFirst, com.ibm.icu.impl.UnicodeRegex.bnfCommentString, com.ibm.icu.impl.UnicodeRegex.bnfVariableInfix, com.ibm.icu.impl.UnicodeRegex.bnfLineSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object cloneAsThawed() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.UnicodeRegex.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object freeze() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.UnicodeRegex.freeze
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object transform(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.UnicodeRegex.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
