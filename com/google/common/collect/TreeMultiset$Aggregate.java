package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/TreeMultiset$Aggregate.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract enum TreeMultiset$Aggregate extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final com.google.common.collect.TreeMultiset$Aggregate SIZE;
    public static final com.google.common.collect.TreeMultiset$Aggregate DISTINCT;
    private static final com.google.common.collect.TreeMultiset$Aggregate[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.google.common.collect.TreeMultiset$Aggregate[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.google.common.collect.TreeMultiset$Aggregate;.clone
        // Доступ к полям: com.google.common.collect.TreeMultiset$Aggregate.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.TreeMultiset$Aggregate valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private TreeMultiset$Aggregate(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract int nodeAggregate(com.google.common.collect.TreeMultiset$AvlNode arg0);

    abstract long treeAggregate(com.google.common.collect.TreeMultiset$AvlNode arg0);

    TreeMultiset$Aggregate(java.lang.String arg0, int arg1, com.google.common.collect.TreeMultiset$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.TreeMultiset$Aggregate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
