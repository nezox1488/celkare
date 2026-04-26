package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableSetMultimap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ImmutableSetMultimap extends com.google.common.collect.ImmutableMultimap implements com.google.common.collect.SetMultimap {

    // ========== ПОЛЯ ==========
    private final transient com.google.common.collect.ImmutableSet emptySet;
    private transient com.google.common.collect.ImmutableSetMultimap inverse;
    private transient com.google.common.collect.ImmutableSet entries;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    public static java.util.stream.Collector toImmutableSetMultimap(java.util.function.Function arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "keyFunction", "valueFunction"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.stream.Collector.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Collector flatteningToImmutableSetMultimap(java.util.function.Function arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.MultimapBuilder.linkedHashKeys, com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys.linkedHashSetValues, java.lang.Object.getClass, com.google.common.collect.Multimaps.flatteningToMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSetMultimap method7() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.EmptyImmutableSetMultimap.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSetMultimap method7(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap.builder, com.google.common.collect.ImmutableSetMultimap$Builder.put, com.google.common.collect.ImmutableSetMultimap$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSetMultimap method7(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap.builder, com.google.common.collect.ImmutableSetMultimap$Builder.put, com.google.common.collect.ImmutableSetMultimap$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSetMultimap method7(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap.builder, com.google.common.collect.ImmutableSetMultimap$Builder.put, com.google.common.collect.ImmutableSetMultimap$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSetMultimap method7(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap.builder, com.google.common.collect.ImmutableSetMultimap$Builder.put, com.google.common.collect.ImmutableSetMultimap$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSetMultimap method7(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap.builder, com.google.common.collect.ImmutableSetMultimap$Builder.put, com.google.common.collect.ImmutableSetMultimap$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSetMultimap$Builder builder() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSetMultimap copyOf(com.google.common.collect.Multimap arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap.copyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.ImmutableSetMultimap copyOf(com.google.common.collect.Multimap arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Multimap.isEmpty, com.google.common.collect.ImmutableSetMultimap.of, com.google.common.collect.ImmutableSetMultimap.isPartialView, com.google.common.collect.Multimap.asMap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSetMultimap copyOf(java.lang.Iterable arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap$Builder.<init>, com.google.common.collect.ImmutableSetMultimap$Builder.putAll, com.google.common.collect.ImmutableSetMultimap$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ImmutableSetMultimap(com.google.common.collect.ImmutableMap arg0, int arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.ImmutableMultimap.<init>, com.google.common.collect.ImmutableSetMultimap.emptySet
        // Доступ к полям: com.google.common.collect.ImmutableSetMultimap.emptySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.ImmutableSet get(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.ImmutableMap.get, com.google.common.base.MoreObjects.firstNonNull
        // Доступ к полям: com.google.common.collect.ImmutableSetMultimap.map, com.google.common.collect.ImmutableSetMultimap.emptySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSetMultimap inverse() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap.invert
        // Доступ к полям: com.google.common.collect.ImmutableSetMultimap.inverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.collect.ImmutableSetMultimap invert() {
        // Байткод инструкций: 31
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap.builder, com.google.common.collect.ImmutableSetMultimap.entries, com.google.common.collect.ImmutableSet.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.google.common.collect.ImmutableSetMultimap.inverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSet removeAll(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSet replaceValues(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSet entries() {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap$EntrySet.<init>
        // Доступ к полям: com.google.common.collect.ImmutableSetMultimap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.ImmutableSet valueSet(java.util.Comparator arg0, java.util.Collection arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.ImmutableSet.copyOf, com.google.common.collect.ImmutableSortedSet.copyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.ImmutableSet emptySet(java.util.Comparator arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.ImmutableSet.of, com.google.common.collect.ImmutableSortedSet.emptySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.ImmutableSet$Builder valuesBuilder(java.util.Comparator arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.ImmutableSet$Builder.<init>, com.google.common.collect.ImmutableSortedSet$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, com.google.common.collect.ImmutableSetMultimap.valueComparator, java.io.ObjectOutputStream.writeObject, com.google.common.collect.Serialization.writeMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.Comparator valueComparator() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.comparator
        // Доступ к полям: com.google.common.collect.ImmutableSetMultimap.emptySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 135
        // Строковые константы: "Invalid key count ", "Invalid value count ", "Duplicate key-value pairs exis..."
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readInt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.google.common.collect.ImmutableMultimap$FieldSettersHolder.MAP_FIELD_SETTER, com.google.common.collect.ImmutableMultimap$FieldSettersHolder.SIZE_FIELD_SETTER, com.google.common.collect.ImmutableMultimap$FieldSettersHolder.EMPTY_SET_FIELD_SETTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.ImmutableCollection entries() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMultimap inverse() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap.inverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableCollection get(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableCollection replaceValues(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap.replaceValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableCollection removeAll(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap.removeAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection entries() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection replaceValues(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap.replaceValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection get(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection removeAll(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap.removeAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entries() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set replaceValues(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap.replaceValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set removeAll(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap.removeAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set get(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.stream.Stream lambda$flatteningToImmutableSetMultimap$2(java.util.function.Function arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.function.Function.apply, java.util.stream.Stream.peek
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$flatteningToImmutableSetMultimap$1(java.util.function.Function arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.function.Function.apply, com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$toImmutableSetMultimap$0(java.util.function.Function arg0, java.util.function.Function arg1, com.google.common.collect.ImmutableSetMultimap$Builder arg2, java.lang.Object arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.function.Function.apply, com.google.common.collect.ImmutableSetMultimap$Builder.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.collect.ImmutableSetMultimap access$000(com.google.common.collect.Multimap arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap.copyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
