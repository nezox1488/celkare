package org.apache.commons.lang3.text;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/text/ExtendedMessageFormat.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ExtendedMessageFormat extends java.text.MessageFormat {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -2362048321261811743;
    private static final int HASH_SEED = 31;
    private static final java.lang.String DUMMY_PATTERN = "";
    private static final char START_FMT = 44;
    private static final char END_FE = 125;
    private static final char START_FE = 123;
    private static final char QUOTE = 39;
    private java.lang.String toPattern;
    private final java.util.Map registry;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public ExtendedMessageFormat(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Locale.getDefault, org.apache.commons.lang3.text.ExtendedMessageFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ExtendedMessageFormat(java.lang.String arg0, java.util.Locale arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.text.ExtendedMessageFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ExtendedMessageFormat(java.lang.String arg0, java.util.Map arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Locale.getDefault, org.apache.commons.lang3.text.ExtendedMessageFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ExtendedMessageFormat(java.lang.String arg0, java.util.Locale arg1, java.util.Map arg2) {
        // Байткод инструкций: 13
        // Строковые константы: ""
        // Вызовы методов: java.text.MessageFormat.<init>, org.apache.commons.lang3.text.ExtendedMessageFormat.setLocale, org.apache.commons.lang3.text.ExtendedMessageFormat.applyPattern
        // Доступ к полям: org.apache.commons.lang3.text.ExtendedMessageFormat.registry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toPattern() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.text.ExtendedMessageFormat.toPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void applyPattern(java.lang.String arg0) {
        // Байткод инструкций: 223
        // Строковые константы: "Unreadable format element at p..."
        // Вызовы методов: java.text.MessageFormat.applyPattern, java.text.MessageFormat.toPattern, java.util.ArrayList.<init>, java.lang.String.length, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: org.apache.commons.lang3.text.ExtendedMessageFormat.registry, org.apache.commons.lang3.text.ExtendedMessageFormat.toPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFormat(int arg0, java.text.Format arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFormatByArgumentIndex(int arg0, java.text.Format arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFormats(java.text.Format[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFormatsByArgumentIndex(java.text.Format[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: java.text.MessageFormat.equals, java.lang.Object.getClass, org.apache.commons.lang3.ObjectUtils.notEqual
        // Доступ к полям: org.apache.commons.lang3.text.ExtendedMessageFormat.toPattern, org.apache.commons.lang3.text.ExtendedMessageFormat.registry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 21
        // Вызовы методов: java.text.MessageFormat.hashCode, org.apache.commons.lang3.ObjectUtils.hashCode
        // Доступ к полям: org.apache.commons.lang3.text.ExtendedMessageFormat.registry, org.apache.commons.lang3.text.ExtendedMessageFormat.toPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private java.text.Format getFormat(java.lang.String arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.substring, java.lang.String.trim, java.util.Map.get, org.apache.commons.lang3.text.ExtendedMessageFormat.getLocale
        // Доступ к полям: org.apache.commons.lang3.text.ExtendedMessageFormat.registry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int readArgumentIndex(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 122
        // Строковые константы: "Invalid format argument index ...", ": ", "Unterminated format element at..."
        // Вызовы методов: java.text.ParsePosition.getIndex, org.apache.commons.lang3.text.ExtendedMessageFormat.seekNonWs, java.lang.StringBuilder.<init>, java.lang.String.length, java.lang.String.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private java.lang.String parseFormatDescription(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 61
        // Строковые константы: "Unterminated format element at..."
        // Вызовы методов: java.text.ParsePosition.getIndex, org.apache.commons.lang3.text.ExtendedMessageFormat.seekNonWs, java.lang.String.length, java.lang.String.charAt, java.lang.String.substring и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String insertFormats(java.lang.String arg0, java.util.ArrayList arg1) {
        // Байткод инструкций: 94
        // Вызовы методов: org.apache.commons.lang3.text.ExtendedMessageFormat.containsElements, java.lang.String.length, java.lang.StringBuilder.<init>, java.text.ParsePosition.<init>, java.text.ParsePosition.getIndex и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void seekNonWs(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.String.toCharArray, org.apache.commons.lang3.text.StrMatcher.splitMatcher, java.text.ParsePosition.getIndex, org.apache.commons.lang3.text.StrMatcher.isMatch, java.text.ParsePosition.setIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.text.ParsePosition next(java.text.ParsePosition arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.text.ParsePosition.getIndex, java.text.ParsePosition.setIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.StringBuilder appendQuotedString(java.lang.String arg0, java.text.ParsePosition arg1, java.lang.StringBuilder arg2) {
        // Байткод инструкций: 87
        // Строковые константы: "Quoted string must start with ...", "Unterminated quoted string at ..."
        // Вызовы методов: java.lang.String.toCharArray, java.text.ParsePosition.getIndex, java.lang.AssertionError.<init>, java.lang.StringBuilder.append, org.apache.commons.lang3.text.ExtendedMessageFormat.next и другие...
        // Доступ к полям: org.apache.commons.lang3.text.ExtendedMessageFormat.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void getQuotedString(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.text.ExtendedMessageFormat.appendQuotedString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean containsElements(java.util.Collection arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.Collection.isEmpty, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
