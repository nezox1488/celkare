package com.google.common.escape;

// Декомпилировано с демаппингом из: com/google/common/escape/CharEscaperBuilder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class CharEscaperBuilder {

    // ========== ПОЛЯ ==========
    private final java.util.Map map;
    private int max;

    // ========== МЕТОДЫ ==========

    public CharEscaperBuilder() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.google.common.escape.CharEscaperBuilder.max, com.google.common.escape.CharEscaperBuilder.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.escape.CharEscaperBuilder addEscape(char arg0, java.lang.String arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Character.valueOf, com.google.common.base.Preconditions.checkNotNull, java.util.Map.put
        // Доступ к полям: com.google.common.escape.CharEscaperBuilder.map, com.google.common.escape.CharEscaperBuilder.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.escape.CharEscaperBuilder addEscapes(char[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.escape.CharEscaperBuilder.addEscape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char[][] toArray() {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey
        // Доступ к полям: com.google.common.escape.CharEscaperBuilder.max, com.google.common.escape.CharEscaperBuilder.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.escape.Escaper toEscaper() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.escape.CharEscaperBuilder.toArray, com.google.common.escape.CharEscaperBuilder$CharArrayDecorator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
