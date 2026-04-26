package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/ListFormatter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ListFormatter {

    // ========== ПОЛЯ ==========
    private final java.lang.String two;
    private final java.lang.String start;
    private final java.lang.String middle;
    private final java.lang.String end;
    private final com.ibm.icu.util.ULocale locale;
    static com.ibm.icu.text.ListFormatter$Cache cache;

    // ========== МЕТОДЫ ==========

    public ListFormatter(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.text.ListFormatter.compilePattern, com.ibm.icu.text.ListFormatter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private ListFormatter(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, com.ibm.icu.util.ULocale arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.ListFormatter.two, com.ibm.icu.text.ListFormatter.start, com.ibm.icu.text.ListFormatter.middle, com.ibm.icu.text.ListFormatter.end, com.ibm.icu.text.ListFormatter.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String compilePattern(java.lang.String arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.SimpleFormatterImpl.compileToStringMinMaxArguments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.ListFormatter getInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.ListFormatter.getInstance
        // Доступ к полям: com.ibm.icu.text.ListFormatter$Style.STANDARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.ListFormatter getInstance(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.ListFormatter.getInstance
        // Доступ к полям: com.ibm.icu.text.ListFormatter$Style.STANDARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.ListFormatter getInstance(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.ListFormatter$Style arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.ListFormatter$Style.getName, com.ibm.icu.text.ListFormatter$Cache.get
        // Доступ к полям: com.ibm.icu.text.ListFormatter.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.ListFormatter getInstance() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.ListFormatter.getInstance
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String format(java.lang.Object[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Arrays.asList, com.ibm.icu.text.ListFormatter.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String format(java.util.Collection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.ListFormatter.format, com.ibm.icu.text.ListFormatter$FormattedListBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.text.ListFormatter$FormattedListBuilder format(java.util.Collection arg0, int arg1) {
        // Байткод инструкций: 128
        // Строковые константы: ""
        // Вызовы методов: java.util.Collection.iterator, java.util.Collection.size, com.ibm.icu.text.ListFormatter$FormattedListBuilder.<init>, java.util.Iterator.next, com.ibm.icu.text.ListFormatter$FormattedListBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.text.ListFormatter.two, com.ibm.icu.text.ListFormatter.start, com.ibm.icu.text.ListFormatter.middle, com.ibm.icu.text.ListFormatter.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPatternForNumItems(int arg0) {
        // Байткод инструкций: 37
        // Строковые константы: "count must be > 0", "{%d}"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.ArrayList.<init>, java.lang.Integer.valueOf, java.lang.String.format, java.util.ArrayList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.ULocale getLocale() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.ListFormatter.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$000(java.lang.String arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.ListFormatter.compilePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ListFormatter(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, com.ibm.icu.util.ULocale arg4, com.ibm.icu.text.ListFormatter$1 arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.ListFormatter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
