package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Lists$ReverseList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Lists$ReverseList extends java.util.AbstractList {

    // ========== ПОЛЯ ==========
    private final java.util.List forwardList;

    // ========== МЕТОДЫ ==========

    Lists$ReverseList(java.util.List arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.AbstractList.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.Lists$ReverseList.forwardList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.List getForwardList() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.Lists$ReverseList.forwardList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int reverseIndex(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.Lists$ReverseList.size, com.google.common.base.Preconditions.checkElementIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int reversePosition(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.Lists$ReverseList.size, com.google.common.base.Preconditions.checkPositionIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void add(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Lists$ReverseList.reversePosition, java.util.List.add
        // Доступ к полям: com.google.common.collect.Lists$ReverseList.forwardList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.clear
        // Доступ к полям: com.google.common.collect.Lists$ReverseList.forwardList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Lists$ReverseList.reverseIndex, java.util.List.remove
        // Доступ к полям: com.google.common.collect.Lists$ReverseList.forwardList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void removeRange(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Lists$ReverseList.subList, java.util.List.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object set(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Lists$ReverseList.reverseIndex, java.util.List.set
        // Доступ к полям: com.google.common.collect.Lists$ReverseList.forwardList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Lists$ReverseList.reverseIndex, java.util.List.get
        // Доступ к полям: com.google.common.collect.Lists$ReverseList.forwardList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.size
        // Доступ к полям: com.google.common.collect.Lists$ReverseList.forwardList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.List subList(int arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.Lists$ReverseList.size, com.google.common.base.Preconditions.checkPositionIndexes, com.google.common.collect.Lists$ReverseList.reversePosition, java.util.List.subList, com.google.common.collect.Lists.reverse
        // Доступ к полям: com.google.common.collect.Lists$ReverseList.forwardList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Lists$ReverseList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ListIterator listIterator(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.Lists$ReverseList.reversePosition, java.util.List.listIterator, com.google.common.collect.Lists$ReverseList$1.<init>
        // Доступ к полям: com.google.common.collect.Lists$ReverseList.forwardList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(com.google.common.collect.Lists$ReverseList arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Lists$ReverseList.reversePosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
