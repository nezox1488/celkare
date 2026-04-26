package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/TreeMultiset$AvlNode.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TreeMultiset$AvlNode extends com.google.common.collect.Multisets$AbstractEntry {

    // ========== ПОЛЯ ==========
    private final java.lang.Object elem;
    private int elemCount;
    private int distinctElements;
    private long totalCount;
    private int height;
    private com.google.common.collect.TreeMultiset$AvlNode left;
    private com.google.common.collect.TreeMultiset$AvlNode right;
    private com.google.common.collect.TreeMultiset$AvlNode pred;
    private com.google.common.collect.TreeMultiset$AvlNode succ;

    // ========== МЕТОДЫ ==========

    TreeMultiset$AvlNode(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: com.google.common.collect.Multisets$AbstractEntry.<init>, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.elem, com.google.common.collect.TreeMultiset$AvlNode.elemCount, com.google.common.collect.TreeMultiset$AvlNode.totalCount, com.google.common.collect.TreeMultiset$AvlNode.distinctElements, com.google.common.collect.TreeMultiset$AvlNode.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int count(java.util.Comparator arg0, java.lang.Object arg1) {
        // Байткод инструкций: 41
        // Вызовы методов: java.util.Comparator.compare, com.google.common.collect.TreeMultiset$AvlNode.count
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.elem, com.google.common.collect.TreeMultiset$AvlNode.left, com.google.common.collect.TreeMultiset$AvlNode.right, com.google.common.collect.TreeMultiset$AvlNode.elemCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private com.google.common.collect.TreeMultiset$AvlNode addRightChild(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.common.collect.TreeMultiset$AvlNode.<init>, com.google.common.collect.TreeMultiset.access$1700, java.lang.Math.max
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.right, com.google.common.collect.TreeMultiset$AvlNode.succ, com.google.common.collect.TreeMultiset$AvlNode.height, com.google.common.collect.TreeMultiset$AvlNode.distinctElements, com.google.common.collect.TreeMultiset$AvlNode.totalCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.collect.TreeMultiset$AvlNode addLeftChild(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.common.collect.TreeMultiset$AvlNode.<init>, com.google.common.collect.TreeMultiset.access$1700, java.lang.Math.max
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.left, com.google.common.collect.TreeMultiset$AvlNode.pred, com.google.common.collect.TreeMultiset$AvlNode.height, com.google.common.collect.TreeMultiset$AvlNode.distinctElements, com.google.common.collect.TreeMultiset$AvlNode.totalCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.TreeMultiset$AvlNode add(java.util.Comparator arg0, java.lang.Object arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 161
        // Числовые константы: 2147483647
        // Вызовы методов: java.util.Comparator.compare, com.google.common.collect.TreeMultiset$AvlNode.addLeftChild, com.google.common.collect.TreeMultiset$AvlNode.add, com.google.common.collect.TreeMultiset$AvlNode.rebalance, com.google.common.collect.TreeMultiset$AvlNode.addRightChild и другие...
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.elem, com.google.common.collect.TreeMultiset$AvlNode.left, com.google.common.collect.TreeMultiset$AvlNode.height, com.google.common.collect.TreeMultiset$AvlNode.distinctElements, com.google.common.collect.TreeMultiset$AvlNode.totalCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.TreeMultiset$AvlNode remove(java.util.Comparator arg0, java.lang.Object arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 162
        // Вызовы методов: java.util.Comparator.compare, com.google.common.collect.TreeMultiset$AvlNode.remove, com.google.common.collect.TreeMultiset$AvlNode.rebalance, com.google.common.collect.TreeMultiset$AvlNode.deleteMe и другие...
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.elem, com.google.common.collect.TreeMultiset$AvlNode.left, com.google.common.collect.TreeMultiset$AvlNode.distinctElements, com.google.common.collect.TreeMultiset$AvlNode.totalCount, com.google.common.collect.TreeMultiset$AvlNode.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.TreeMultiset$AvlNode setCount(java.util.Comparator arg0, java.lang.Object arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 178
        // Вызовы методов: java.util.Comparator.compare, com.google.common.collect.TreeMultiset$AvlNode.addLeftChild, com.google.common.collect.TreeMultiset$AvlNode.setCount, com.google.common.collect.TreeMultiset$AvlNode.rebalance, com.google.common.collect.TreeMultiset$AvlNode.addRightChild и другие...
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.elem, com.google.common.collect.TreeMultiset$AvlNode.left, com.google.common.collect.TreeMultiset$AvlNode.distinctElements, com.google.common.collect.TreeMultiset$AvlNode.totalCount, com.google.common.collect.TreeMultiset$AvlNode.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.TreeMultiset$AvlNode setCount(java.util.Comparator arg0, java.lang.Object arg1, int arg2, int arg3, int[] arg4) {
        // Байткод инструкций: 199
        // Вызовы методов: java.util.Comparator.compare, com.google.common.collect.TreeMultiset$AvlNode.addLeftChild, com.google.common.collect.TreeMultiset$AvlNode.setCount, com.google.common.collect.TreeMultiset$AvlNode.rebalance, com.google.common.collect.TreeMultiset$AvlNode.addRightChild и другие...
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.elem, com.google.common.collect.TreeMultiset$AvlNode.left, com.google.common.collect.TreeMultiset$AvlNode.distinctElements, com.google.common.collect.TreeMultiset$AvlNode.totalCount, com.google.common.collect.TreeMultiset$AvlNode.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.collect.TreeMultiset$AvlNode deleteMe() {
        // Байткод инструкций: 91
        // Вызовы методов: com.google.common.collect.TreeMultiset.access$1800, com.google.common.collect.TreeMultiset$AvlNode.removeMax, com.google.common.collect.TreeMultiset$AvlNode.rebalance, com.google.common.collect.TreeMultiset$AvlNode.removeMin и другие...
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.elemCount, com.google.common.collect.TreeMultiset$AvlNode.pred, com.google.common.collect.TreeMultiset$AvlNode.succ, com.google.common.collect.TreeMultiset$AvlNode.left, com.google.common.collect.TreeMultiset$AvlNode.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.collect.TreeMultiset$AvlNode removeMin(com.google.common.collect.TreeMultiset$AvlNode arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.collect.TreeMultiset$AvlNode.removeMin, com.google.common.collect.TreeMultiset$AvlNode.rebalance
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.left, com.google.common.collect.TreeMultiset$AvlNode.right, com.google.common.collect.TreeMultiset$AvlNode.distinctElements, com.google.common.collect.TreeMultiset$AvlNode.totalCount, com.google.common.collect.TreeMultiset$AvlNode.elemCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.collect.TreeMultiset$AvlNode removeMax(com.google.common.collect.TreeMultiset$AvlNode arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.collect.TreeMultiset$AvlNode.removeMax, com.google.common.collect.TreeMultiset$AvlNode.rebalance
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.right, com.google.common.collect.TreeMultiset$AvlNode.left, com.google.common.collect.TreeMultiset$AvlNode.distinctElements, com.google.common.collect.TreeMultiset$AvlNode.totalCount, com.google.common.collect.TreeMultiset$AvlNode.elemCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void recomputeMultiset() {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.collect.TreeMultiset.distinctElements, com.google.common.collect.TreeMultiset$AvlNode.totalCount
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.left, com.google.common.collect.TreeMultiset$AvlNode.right, com.google.common.collect.TreeMultiset$AvlNode.distinctElements, com.google.common.collect.TreeMultiset$AvlNode.elemCount, com.google.common.collect.TreeMultiset$AvlNode.totalCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void recomputeHeight() {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.TreeMultiset$AvlNode.height, java.lang.Math.max
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.left, com.google.common.collect.TreeMultiset$AvlNode.right, com.google.common.collect.TreeMultiset$AvlNode.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void recompute() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.TreeMultiset$AvlNode.recomputeMultiset, com.google.common.collect.TreeMultiset$AvlNode.recomputeHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.google.common.collect.TreeMultiset$AvlNode rebalance() {
        // Байткод инструкций: 36
        // Вызовы методов: com.google.common.collect.TreeMultiset$AvlNode.balanceFactor, com.google.common.collect.TreeMultiset$AvlNode.rotateRight, com.google.common.collect.TreeMultiset$AvlNode.rotateLeft, com.google.common.collect.TreeMultiset$AvlNode.recomputeHeight
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.right, com.google.common.collect.TreeMultiset$AvlNode.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int balanceFactor() {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.TreeMultiset$AvlNode.height
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.left, com.google.common.collect.TreeMultiset$AvlNode.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private com.google.common.collect.TreeMultiset$AvlNode rotateLeft() {
        // Байткод инструкций: 33
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.collect.TreeMultiset$AvlNode.recompute, com.google.common.collect.TreeMultiset$AvlNode.recomputeHeight
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.right, com.google.common.collect.TreeMultiset$AvlNode.left, com.google.common.collect.TreeMultiset$AvlNode.totalCount, com.google.common.collect.TreeMultiset$AvlNode.distinctElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.collect.TreeMultiset$AvlNode rotateRight() {
        // Байткод инструкций: 33
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.collect.TreeMultiset$AvlNode.recompute, com.google.common.collect.TreeMultiset$AvlNode.recomputeHeight
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.left, com.google.common.collect.TreeMultiset$AvlNode.right, com.google.common.collect.TreeMultiset$AvlNode.totalCount, com.google.common.collect.TreeMultiset$AvlNode.distinctElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static long totalCount(com.google.common.collect.TreeMultiset$AvlNode arg0) {
        // Байткод инструкций: 9
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.totalCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static int height(com.google.common.collect.TreeMultiset$AvlNode arg0) {
        // Байткод инструкций: 9
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private com.google.common.collect.TreeMultiset$AvlNode ceiling(java.util.Comparator arg0, java.lang.Object arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: java.util.Comparator.compare, com.google.common.collect.TreeMultiset$AvlNode.ceiling, com.google.common.base.MoreObjects.firstNonNull
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.elem, com.google.common.collect.TreeMultiset$AvlNode.left, com.google.common.collect.TreeMultiset$AvlNode.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.collect.TreeMultiset$AvlNode floor(java.util.Comparator arg0, java.lang.Object arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: java.util.Comparator.compare, com.google.common.collect.TreeMultiset$AvlNode.floor, com.google.common.base.MoreObjects.firstNonNull
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.elem, com.google.common.collect.TreeMultiset$AvlNode.right, com.google.common.collect.TreeMultiset$AvlNode.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getElement() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.elem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getCount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.elemCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.TreeMultiset$AvlNode.getElement, com.google.common.collect.TreeMultiset$AvlNode.getCount, com.google.common.collect.Multisets.immutableEntry, com.google.common.collect.Multiset$Entry.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$200(com.google.common.collect.TreeMultiset$AvlNode arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.elemCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static long access$300(com.google.common.collect.TreeMultiset$AvlNode arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.totalCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static int access$400(com.google.common.collect.TreeMultiset$AvlNode arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.distinctElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.lang.Object access$500(com.google.common.collect.TreeMultiset$AvlNode arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.elem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.TreeMultiset$AvlNode access$600(com.google.common.collect.TreeMultiset$AvlNode arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.TreeMultiset$AvlNode access$700(com.google.common.collect.TreeMultiset$AvlNode arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.TreeMultiset$AvlNode access$800(com.google.common.collect.TreeMultiset$AvlNode arg0, java.util.Comparator arg1, java.lang.Object arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.TreeMultiset$AvlNode.ceiling
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.TreeMultiset$AvlNode access$900(com.google.common.collect.TreeMultiset$AvlNode arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.succ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.TreeMultiset$AvlNode access$1000(com.google.common.collect.TreeMultiset$AvlNode arg0, java.util.Comparator arg1, java.lang.Object arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.TreeMultiset$AvlNode.floor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.TreeMultiset$AvlNode access$1100(com.google.common.collect.TreeMultiset$AvlNode arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.pred
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.TreeMultiset$AvlNode access$902(com.google.common.collect.TreeMultiset$AvlNode arg0, com.google.common.collect.TreeMultiset$AvlNode arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.succ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.TreeMultiset$AvlNode access$1102(com.google.common.collect.TreeMultiset$AvlNode arg0, com.google.common.collect.TreeMultiset$AvlNode arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.collect.TreeMultiset$AvlNode.pred
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
