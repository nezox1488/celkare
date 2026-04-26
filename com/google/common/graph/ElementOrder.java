package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/ElementOrder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ElementOrder {

    // ========== ПОЛЯ ==========
    private final com.google.common.graph.ElementOrder$Type type;
    private final java.util.Comparator comparator;

    // ========== МЕТОДЫ ==========

    private ElementOrder(com.google.common.graph.ElementOrder$Type arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.graph.ElementOrder.type, com.google.common.graph.ElementOrder.comparator, com.google.common.graph.ElementOrder$Type.SORTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.graph.ElementOrder unordered() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.graph.ElementOrder.<init>
        // Доступ к полям: com.google.common.graph.ElementOrder$Type.UNORDERED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.graph.ElementOrder insertion() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.graph.ElementOrder.<init>
        // Доступ к полям: com.google.common.graph.ElementOrder$Type.INSERTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.graph.ElementOrder natural() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.graph.ElementOrder.<init>
        // Доступ к полям: com.google.common.graph.ElementOrder$Type.SORTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.graph.ElementOrder sorted(java.util.Comparator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.graph.ElementOrder.<init>
        // Доступ к полям: com.google.common.graph.ElementOrder$Type.SORTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.graph.ElementOrder$Type type() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.graph.ElementOrder.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 12
        // Строковые константы: "This ordering does not define ..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: com.google.common.graph.ElementOrder.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.google.common.base.Objects.equal
        // Доступ к полям: com.google.common.graph.ElementOrder.type, com.google.common.graph.ElementOrder.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.base.Objects.hashCode
        // Доступ к полям: com.google.common.graph.ElementOrder.type, com.google.common.graph.ElementOrder.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 20
        // Строковые константы: "type", "comparator"
        // Вызовы методов: com.google.common.base.MoreObjects.toStringHelper, com.google.common.base.MoreObjects$ToStringHelper.add, com.google.common.base.MoreObjects$ToStringHelper.toString
        // Доступ к полям: com.google.common.graph.ElementOrder.type, com.google.common.graph.ElementOrder.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Map createMap(int arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.graph.ElementOrder$Type.ordinal, com.google.common.collect.Maps.newHashMapWithExpectedSize, com.google.common.collect.Maps.newLinkedHashMapWithExpectedSize, com.google.common.graph.ElementOrder.comparator, com.google.common.collect.Maps.newTreeMap
        // Доступ к полям: com.google.common.graph.ElementOrder$1.$SwitchMap$com$google$common$graph$ElementOrder$Type, com.google.common.graph.ElementOrder.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.graph.ElementOrder cast() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
