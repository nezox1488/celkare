package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/MessageFormat$AppendableWrapper.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class MessageFormat$AppendableWrapper {

    // ========== ПОЛЯ ==========
    private java.lang.Appendable app;
    private int length;
    private java.util.List attributes;

    // ========== МЕТОДЫ ==========

    public MessageFormat$AppendableWrapper(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.length
        // Доступ к полям: com.ibm.icu.text.MessageFormat$AppendableWrapper.app, com.ibm.icu.text.MessageFormat$AppendableWrapper.length, com.ibm.icu.text.MessageFormat$AppendableWrapper.attributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MessageFormat$AppendableWrapper(java.lang.StringBuffer arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuffer.length
        // Доступ к полям: com.ibm.icu.text.MessageFormat$AppendableWrapper.app, com.ibm.icu.text.MessageFormat$AppendableWrapper.length, com.ibm.icu.text.MessageFormat$AppendableWrapper.attributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void useAttributes() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.ArrayList.<init>
        // Доступ к полям: com.ibm.icu.text.MessageFormat$AppendableWrapper.attributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(java.lang.CharSequence arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Appendable.append, java.lang.CharSequence.length, com.ibm.icu.util.ICUUncheckedIOException.<init>
        // Доступ к полям: com.ibm.icu.text.MessageFormat$AppendableWrapper.app, com.ibm.icu.text.MessageFormat$AppendableWrapper.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Appendable.append, com.ibm.icu.util.ICUUncheckedIOException.<init>
        // Доступ к полям: com.ibm.icu.text.MessageFormat$AppendableWrapper.app, com.ibm.icu.text.MessageFormat$AppendableWrapper.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(java.text.CharacterIterator arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.MessageFormat$AppendableWrapper.append
        // Доступ к полям: com.ibm.icu.text.MessageFormat$AppendableWrapper.length, com.ibm.icu.text.MessageFormat$AppendableWrapper.app
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int append(java.lang.Appendable arg0, java.text.CharacterIterator arg1) {
        // Байткод инструкций: 41
        // Вызовы методов: java.text.CharacterIterator.getBeginIndex, java.text.CharacterIterator.getEndIndex, java.text.CharacterIterator.first, java.lang.Appendable.append, java.text.CharacterIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void formatAndAppend(java.text.Format arg0, java.lang.Object arg1) {
        // Байткод инструкций: 87
        // Вызовы методов: java.text.Format.format, com.ibm.icu.text.MessageFormat$AppendableWrapper.append, java.text.Format.formatToCharacterIterator, java.text.AttributedCharacterIterator.first, java.text.AttributedCharacterIterator.getIndex и другие...
        // Доступ к полям: com.ibm.icu.text.MessageFormat$AppendableWrapper.attributes, com.ibm.icu.text.MessageFormat$AppendableWrapper.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void formatAndAppend(java.text.Format arg0, java.lang.Object arg1, java.lang.String arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.text.MessageFormat$AppendableWrapper.append, com.ibm.icu.text.MessageFormat$AppendableWrapper.formatAndAppend
        // Доступ к полям: com.ibm.icu.text.MessageFormat$AppendableWrapper.attributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.List access$000(com.ibm.icu.text.MessageFormat$AppendableWrapper arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.MessageFormat$AppendableWrapper.attributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$500(com.ibm.icu.text.MessageFormat$AppendableWrapper arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.MessageFormat$AppendableWrapper.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
