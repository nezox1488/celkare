package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/TreeRangeMap$SubRangeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class TreeRangeMap$SubRangeMap implements com.google.common.collect.RangeMap {

    // ========== ПОЛЯ ==========
    private final com.google.common.collect.Range subRange;
    final com.google.common.collect.TreeRangeMap this$0;

    // ========== МЕТОДЫ ==========

    TreeRangeMap$SubRangeMap(com.google.common.collect.TreeRangeMap arg0, com.google.common.collect.Range arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.collect.TreeRangeMap$SubRangeMap.this$0, com.google.common.collect.TreeRangeMap$SubRangeMap.subRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get(java.lang.Comparable arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.Range.contains, com.google.common.collect.TreeRangeMap.get
        // Доступ к полям: com.google.common.collect.TreeRangeMap$SubRangeMap.subRange, com.google.common.collect.TreeRangeMap$SubRangeMap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry getEntry(java.lang.Comparable arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.collect.Range.contains, com.google.common.collect.TreeRangeMap.getEntry, java.util.Map$Entry.getKey, com.google.common.collect.Range.intersection, java.util.Map$Entry.getValue
        // Доступ к полям: com.google.common.collect.TreeRangeMap$SubRangeMap.subRange, com.google.common.collect.TreeRangeMap$SubRangeMap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Range span() {
        // Байткод инструкций: 88
        // Вызовы методов: com.google.common.collect.TreeRangeMap.access$000, java.util.NavigableMap.floorEntry, java.util.Map$Entry.getValue, com.google.common.collect.TreeRangeMap$RangeMapEntry.getUpperBound, com.google.common.collect.Cut.compareTo и другие...
        // Доступ к полям: com.google.common.collect.TreeRangeMap$SubRangeMap.this$0, com.google.common.collect.TreeRangeMap$SubRangeMap.subRange, com.google.common.collect.Range.lowerBound, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void put(com.google.common.collect.Range arg0, java.lang.Object arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "Cannot put range %s into a sub..."
        // Вызовы методов: com.google.common.collect.Range.encloses, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.TreeRangeMap.put
        // Доступ к полям: com.google.common.collect.TreeRangeMap$SubRangeMap.subRange, com.google.common.collect.TreeRangeMap$SubRangeMap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putAll(com.google.common.collect.RangeMap arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "Cannot putAll rangeMap with sp..."
        // Вызовы методов: com.google.common.collect.RangeMap.asMapOfRanges, java.util.Map.isEmpty, com.google.common.collect.RangeMap.span, com.google.common.collect.Range.encloses, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.collect.TreeRangeMap$SubRangeMap.subRange, com.google.common.collect.TreeRangeMap$SubRangeMap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.TreeRangeMap.remove
        // Доступ к полям: com.google.common.collect.TreeRangeMap$SubRangeMap.this$0, com.google.common.collect.TreeRangeMap$SubRangeMap.subRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.Range.isConnected, com.google.common.collect.Range.intersection, com.google.common.collect.TreeRangeMap.remove
        // Доступ к полям: com.google.common.collect.TreeRangeMap$SubRangeMap.subRange, com.google.common.collect.TreeRangeMap$SubRangeMap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.RangeMap subRangeMap(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.Range.isConnected, com.google.common.collect.TreeRangeMap.access$100, com.google.common.collect.Range.intersection, com.google.common.collect.TreeRangeMap.subRangeMap
        // Доступ к полям: com.google.common.collect.TreeRangeMap$SubRangeMap.subRange, com.google.common.collect.TreeRangeMap$SubRangeMap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map asMapOfRanges() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.TreeRangeMap$SubRangeMap$SubRangeMapAsMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map asDescendingMapOfRanges() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.TreeRangeMap$SubRangeMap$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.TreeRangeMap$SubRangeMap.asMapOfRanges, com.google.common.collect.RangeMap.asMapOfRanges, java.util.Map.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.TreeRangeMap$SubRangeMap.asMapOfRanges, java.util.Map.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.TreeRangeMap$SubRangeMap.asMapOfRanges, java.lang.Object.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.Range access$200(com.google.common.collect.TreeRangeMap$SubRangeMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.TreeRangeMap$SubRangeMap.subRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
