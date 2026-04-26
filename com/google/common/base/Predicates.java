package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/Predicates.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Predicates {

    // ========== ПОЛЯ ==========
    private static final com.google.common.base.Joiner COMMA_JOINER;

    // ========== МЕТОДЫ ==========

    private Predicates() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.base.Predicate alwaysTrue() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.base.Predicates$ObjectPredicate.withNarrowedType
        // Доступ к полям: com.google.common.base.Predicates$ObjectPredicate.ALWAYS_TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Predicate alwaysFalse() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.base.Predicates$ObjectPredicate.withNarrowedType
        // Доступ к полям: com.google.common.base.Predicates$ObjectPredicate.ALWAYS_FALSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Predicate isNull() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.base.Predicates$ObjectPredicate.withNarrowedType
        // Доступ к полям: com.google.common.base.Predicates$ObjectPredicate.IS_NULL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Predicate notNull() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.base.Predicates$ObjectPredicate.withNarrowedType
        // Доступ к полям: com.google.common.base.Predicates$ObjectPredicate.NOT_NULL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Predicate not(com.google.common.base.Predicate arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Predicates$NotPredicate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Predicate and(java.lang.Iterable arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Predicates.defensiveCopy, com.google.common.base.Predicates$AndPredicate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Predicate and(com.google.common.base.Predicate[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Predicates.defensiveCopy, com.google.common.base.Predicates$AndPredicate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Predicate and(com.google.common.base.Predicate arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Predicates.asList, com.google.common.base.Predicates$AndPredicate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Predicate method4(java.lang.Iterable arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Predicates.defensiveCopy, com.google.common.base.Predicates$OrPredicate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Predicate method4(com.google.common.base.Predicate[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Predicates.defensiveCopy, com.google.common.base.Predicates$OrPredicate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Predicate method4(com.google.common.base.Predicate arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Predicates.asList, com.google.common.base.Predicates$OrPredicate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Predicate equalTo(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Predicates.isNull, com.google.common.base.Predicates$IsEqualToPredicate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Predicate instanceOf(java.lang.Class arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Predicates$InstanceOfPredicate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Predicate assignableFrom(java.lang.Class arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.base.Predicates.subtypeOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Predicate subtypeOf(java.lang.Class arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Predicates$SubtypeOfPredicate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Predicate method3(java.util.Collection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Predicates$InPredicate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Predicate compose(com.google.common.base.Predicate arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Predicates$CompositionPredicate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Predicate containsPattern(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Predicates$ContainsPatternFromStringPredicate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Predicate contains(java.util.regex.Pattern arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.JdkPattern.<init>, com.google.common.base.Predicates$ContainsPatternPredicate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.List asList(com.google.common.base.Predicate arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.List defensiveCopy(java.lang.Object[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Arrays.asList, com.google.common.base.Predicates.defensiveCopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.List defensiveCopy(java.lang.Iterable arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.ArrayList.<init>, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.base.Joiner access$800() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.Predicates.COMMA_JOINER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
