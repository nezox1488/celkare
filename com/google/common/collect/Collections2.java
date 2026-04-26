package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Collections2.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Collections2 {

    // ========== ПОЛЯ ==========
    static final com.google.common.base.Joiner STANDARD_JOINER;

    // ========== МЕТОДЫ ==========

    private Collections2() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.Collection filter(java.util.Collection arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.collect.Collections2$FilteredCollection.createCombined, com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Collections2$FilteredCollection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean safeContains(java.util.Collection arg0, java.lang.Object arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Collection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean safeRemove(java.util.Collection arg0, java.lang.Object arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Collection.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.util.Collection transform(java.util.Collection arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Collections2$TransformedCollection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean containsAllImpl(java.util.Collection arg0, java.util.Collection arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Predicates.in, com.google.common.collect.Iterables.all
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.lang.String toStringImpl(java.util.Collection arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Collection.size, com.google.common.collect.Collections2.newStringBuilderForCollection, java.lang.StringBuilder.append, com.google.common.collect.Collections2$1.<init>, com.google.common.collect.Iterables.transform
        // Доступ к полям: com.google.common.collect.Collections2.STANDARD_JOINER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.StringBuilder newStringBuilderForCollection(int arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "size"
        // Числовые константы: 8, 1073741824
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkNonnegative, java.lang.Math.min, java.lang.StringBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Collection cast(java.lang.Iterable arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Collection orderedPermutations(java.lang.Iterable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.Collections2.orderedPermutations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Collection orderedPermutations(java.lang.Iterable arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Collections2$OrderedPermutationCollection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Collection permutations(java.util.Collection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableList.copyOf, com.google.common.collect.Collections2$PermutationCollection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isPermutation(java.util.List arg0, java.util.List arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.List.size, com.google.common.collect.HashMultiset.create, com.google.common.collect.Multiset.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isPositiveInt(long arg0) {
        // Байткод инструкций: 14
        // Числовые константы: 2147483647
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$000(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Collections2.isPositiveInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$100(java.util.List arg0, java.util.List arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Collections2.isPermutation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
