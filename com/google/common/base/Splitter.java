package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/Splitter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Splitter {

    // ========== ПОЛЯ ==========
    private final com.google.common.base.CharMatcher trimmer;
    private final boolean omitEmptyStrings;
    private final com.google.common.base.Splitter$Strategy strategy;
    private final int limit;

    // ========== МЕТОДЫ ==========

    private Splitter(com.google.common.base.Splitter$Strategy arg0) {
        // Байткод инструкций: 7
        // Числовые константы: 2147483647
        // Вызовы методов: com.google.common.base.CharMatcher.none, com.google.common.base.Splitter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Splitter(com.google.common.base.Splitter$Strategy arg0, boolean arg1, com.google.common.base.CharMatcher arg2, int arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.base.Splitter.strategy, com.google.common.base.Splitter.omitEmptyStrings, com.google.common.base.Splitter.trimmer, com.google.common.base.Splitter.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.base.Splitter method6(char arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.CharMatcher.is, com.google.common.base.Splitter.on
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Splitter method6(com.google.common.base.CharMatcher arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Splitter$1.<init>, com.google.common.base.Splitter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Splitter method6(java.lang.String arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "The separator may not be the e..."
        // Вызовы методов: java.lang.String.length, com.google.common.base.Preconditions.checkArgument, java.lang.String.charAt, com.google.common.base.Splitter.on, com.google.common.base.Splitter$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Splitter method6(java.util.regex.Pattern arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.JdkPattern.<init>, com.google.common.base.Splitter.on
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.base.Splitter method6(com.google.common.base.CommonPattern arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "", "The pattern may not match the ..."
        // Вызовы методов: com.google.common.base.CommonPattern.matcher, com.google.common.base.CommonMatcher.matches, com.google.common.base.Preconditions.checkArgument, com.google.common.base.Splitter$3.<init>, com.google.common.base.Splitter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Splitter onPattern(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Platform.compilePattern, com.google.common.base.Splitter.on
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Splitter fixedLength(int arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "The length may not be less tha..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.base.Splitter$4.<init>, com.google.common.base.Splitter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.Splitter omitEmptyStrings() {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.base.Splitter.<init>
        // Доступ к полям: com.google.common.base.Splitter.strategy, com.google.common.base.Splitter.trimmer, com.google.common.base.Splitter.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.Splitter limit(int arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "must be greater than zero: %s"
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.base.Splitter.<init>
        // Доступ к полям: com.google.common.base.Splitter.strategy, com.google.common.base.Splitter.omitEmptyStrings, com.google.common.base.Splitter.trimmer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.Splitter trimResults() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.CharMatcher.whitespace, com.google.common.base.Splitter.trimResults
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.Splitter trimResults(com.google.common.base.CharMatcher arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Splitter.<init>
        // Доступ к полям: com.google.common.base.Splitter.strategy, com.google.common.base.Splitter.omitEmptyStrings, com.google.common.base.Splitter.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Iterable split(java.lang.CharSequence arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Splitter$5.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Iterator splittingIterator(java.lang.CharSequence arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Splitter$Strategy.iterator
        // Доступ к полям: com.google.common.base.Splitter.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List splitToList(java.lang.CharSequence arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Splitter.splittingIterator, java.util.ArrayList.<init>, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.Splitter$MapSplitter withKeyValueSeparator(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Splitter.on, com.google.common.base.Splitter.withKeyValueSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.Splitter$MapSplitter withKeyValueSeparator(char arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Splitter.on, com.google.common.base.Splitter.withKeyValueSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.Splitter$MapSplitter withKeyValueSeparator(com.google.common.base.Splitter arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Splitter$MapSplitter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Iterator access$000(com.google.common.base.Splitter arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Splitter.splittingIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.base.CharMatcher access$200(com.google.common.base.Splitter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.base.Splitter.trimmer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$300(com.google.common.base.Splitter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.base.Splitter.omitEmptyStrings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int access$400(com.google.common.base.Splitter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.base.Splitter.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
