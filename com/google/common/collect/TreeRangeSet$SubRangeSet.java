package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/TreeRangeSet$SubRangeSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TreeRangeSet$SubRangeSet extends com.google.common.collect.TreeRangeSet {

    // ========== ПОЛЯ ==========
    private final com.google.common.collect.Range restriction;
    final com.google.common.collect.TreeRangeSet this$0;

    // ========== МЕТОДЫ ==========

    TreeRangeSet$SubRangeSet(com.google.common.collect.TreeRangeSet arg0, com.google.common.collect.Range arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.Range.all, com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.<init>, com.google.common.collect.TreeRangeSet.<init>
        // Доступ к полям: com.google.common.collect.TreeRangeSet$SubRangeSet.this$0, com.google.common.collect.TreeRangeSet.rangesByLowerBound, com.google.common.collect.TreeRangeSet$SubRangeSet.restriction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean encloses(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: com.google.common.collect.Range.isEmpty, com.google.common.collect.Range.encloses, com.google.common.collect.TreeRangeSet.access$600, com.google.common.collect.Range.intersection
        // Доступ к полям: com.google.common.collect.TreeRangeSet$SubRangeSet.restriction, com.google.common.collect.TreeRangeSet$SubRangeSet.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.collect.Range rangeContaining(java.lang.Comparable arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.collect.Range.contains, com.google.common.collect.TreeRangeSet.rangeContaining, com.google.common.collect.Range.intersection
        // Доступ к полям: com.google.common.collect.TreeRangeSet$SubRangeSet.restriction, com.google.common.collect.TreeRangeSet$SubRangeSet.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void add(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Cannot add range %s to subRang..."
        // Вызовы методов: com.google.common.collect.Range.encloses, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.TreeRangeSet.add
        // Доступ к полям: com.google.common.collect.TreeRangeSet$SubRangeSet.restriction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.Range.isConnected, com.google.common.collect.Range.intersection, com.google.common.collect.TreeRangeSet.remove
        // Доступ к полям: com.google.common.collect.TreeRangeSet$SubRangeSet.restriction, com.google.common.collect.TreeRangeSet$SubRangeSet.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean contains(java.lang.Comparable arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.Range.contains, com.google.common.collect.TreeRangeSet.contains
        // Доступ к полям: com.google.common.collect.TreeRangeSet$SubRangeSet.restriction, com.google.common.collect.TreeRangeSet$SubRangeSet.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.TreeRangeSet.remove
        // Доступ к полям: com.google.common.collect.TreeRangeSet$SubRangeSet.this$0, com.google.common.collect.TreeRangeSet$SubRangeSet.restriction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.RangeSet subRangeSet(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.collect.Range.encloses, com.google.common.collect.Range.isConnected, com.google.common.collect.Range.intersection, com.google.common.collect.TreeRangeSet$SubRangeSet.<init>, com.google.common.collect.ImmutableRangeSet.of
        // Доступ к полям: com.google.common.collect.TreeRangeSet$SubRangeSet.restriction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
