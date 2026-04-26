package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ImmutableSet extends com.google.common.collect.ImmutableCollection implements java.util.Set {

    // ========== ПОЛЯ ==========
    static final int SPLITERATOR_CHARACTERISTICS = 1297;
    static final int MAX_TABLE_SIZE = 1073741824;
    private static final double DESIRED_LOAD_FACTOR = 0.7;
    private static final int CUTOFF = 751619276;
    private transient com.google.common.collect.ImmutableList asList;

    // ========== МЕТОДЫ ==========

    public static java.util.stream.Collector toImmutableSet() {
        // Байткод инструкций: 2
        // Вызовы методов: com.google.common.collect.CollectCollectors.toImmutableSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSet method7() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.RegularImmutableSet.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSet method7(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.SingletonImmutableSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSet method7(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.ImmutableSet.construct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSet method7(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.ImmutableSet.construct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSet method7(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.ImmutableSet.construct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSet method7(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.collect.ImmutableSet.construct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSet method7(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object[] arg6) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.System.arraycopy, com.google.common.collect.ImmutableSet.construct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.ImmutableSet construct(int arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 132
        // Вызовы методов: com.google.common.collect.ImmutableSet.of, com.google.common.collect.ImmutableSet.chooseTableSize, com.google.common.collect.ObjectArrays.checkElementNotNull, java.lang.Object.hashCode, com.google.common.collect.Hashing.smear и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int chooseTableSize(int arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "collection too large"
        // Числовые константы: 751619276, 0.7, 1073741824, 1073741824
        // Вызовы методов: java.lang.Integer.highestOneBit, com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static com.google.common.collect.ImmutableSet copyOf(java.util.Collection arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.google.common.collect.ImmutableSet.isPartialView, com.google.common.collect.ImmutableSet.copyOfEnumSet, java.util.Collection.toArray, com.google.common.collect.ImmutableSet.construct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSet copyOf(java.lang.Iterable arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.ImmutableSet.copyOf, java.lang.Iterable.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSet copyOf(java.util.Iterator arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Iterator.hasNext, com.google.common.collect.ImmutableSet.of, java.util.Iterator.next, com.google.common.collect.ImmutableSet$Builder.<init>, com.google.common.collect.ImmutableSet$Builder.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSet copyOf(java.lang.Object[] arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.collect.ImmutableSet.of, [Ljava.lang.Object;.clone, com.google.common.collect.ImmutableSet.construct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.ImmutableSet copyOfEnumSet(java.util.EnumSet arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.EnumSet.copyOf, com.google.common.collect.ImmutableEnumSet.asImmutable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ImmutableSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableCollection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isHashCodeFast() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.collect.ImmutableSet.isHashCodeFast, com.google.common.collect.ImmutableSet.hashCode, java.lang.Object.hashCode, com.google.common.collect.Sets.equalsImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Sets.hashCodeImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract com.google.common.collect.UnmodifiableIterator iterator();

    public com.google.common.collect.ImmutableList asList() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.ImmutableSet.createAsList
        // Доступ к полям: com.google.common.collect.ImmutableSet.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableList createAsList() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableSet.toArray, com.google.common.collect.RegularImmutableAsList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object writeReplace() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableSet.toArray, com.google.common.collect.ImmutableSet$SerializedForm.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSet$Builder builder() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSet$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ImmutableSet access$000(int arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSet.construct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
