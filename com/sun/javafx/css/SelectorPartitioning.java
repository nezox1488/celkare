package com.sun.javafx.css;

// Декомпилировано с демаппингом из: com/sun/javafx/css/SelectorPartitioning.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class SelectorPartitioning {

    // ========== ПОЛЯ ==========
    private final java.util.Map idMap;
    private final java.util.Map typeMap;
    private final java.util.Map styleClassMap;
    private int ordinal;
    private static final int ID_BIT = 4;
    private static final int TYPE_BIT = 2;
    private static final int STYLECLASS_BIT = 1;
    private static final com.sun.javafx.css.SelectorPartitioning$PartitionKey WILDCARD;
    private static final java.util.Comparator COMPARATOR;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public SelectorPartitioning() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.sun.javafx.css.SelectorPartitioning.idMap, com.sun.javafx.css.SelectorPartitioning.typeMap, com.sun.javafx.css.SelectorPartitioning.styleClassMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Map.clear
        // Доступ к полям: com.sun.javafx.css.SelectorPartitioning.idMap, com.sun.javafx.css.SelectorPartitioning.typeMap, com.sun.javafx.css.SelectorPartitioning.styleClassMap, com.sun.javafx.css.SelectorPartitioning.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.sun.javafx.css.SelectorPartitioning$Partition getPartition(com.sun.javafx.css.SelectorPartitioning$PartitionKey arg0, java.util.Map arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.Map.get, com.sun.javafx.css.SelectorPartitioning$Partition.<init>, java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void partition(javafx.css.Selector arg0) {
        // Байткод инструкций: 202
        // Вызовы методов: javafx.css.CompoundSelector.getSelectors, java.util.List.size, java.util.List.get, javafx.css.SimpleSelector.getId, java.lang.String.isEmpty и другие...
        // Доступ к полям: com.sun.javafx.css.SelectorPartitioning.ordinal, com.sun.javafx.css.SelectorPartitioning.idMap, com.sun.javafx.css.SelectorPartitioning.typeMap, com.sun.javafx.css.SelectorPartitioning.styleClassMap, com.sun.javafx.css.SelectorPartitioning.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List match(java.lang.String arg0, java.lang.String arg1, java.util.Set arg2) {
        // Байткод инструкций: 308
        // Вызовы методов: java.lang.String.isEmpty, com.sun.javafx.css.SelectorPartitioning$PartitionKey.<init>, java.util.Set.size, java.util.ArrayList.<init>, java.util.Map.get и другие...
        // Доступ к полям: com.sun.javafx.css.SelectorPartitioning.idMap, com.sun.javafx.css.SelectorPartitioning$Partition.selectors, com.sun.javafx.css.SelectorPartitioning$Partition.slots, com.sun.javafx.css.SelectorPartitioning$Slot.selectors, com.sun.javafx.css.SelectorPartitioning$PartitionKey.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int lambda$static$0(javafx.css.Selector arg0, javafx.css.Selector arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.css.Selector.getOrdinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
