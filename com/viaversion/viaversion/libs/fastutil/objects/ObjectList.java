package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/ObjectList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ObjectList implements java.util.List, java.lang.Comparable, com.viaversion.viaversion.libs.fastutil.objects.ObjectCollection {

    // ========== МЕТОДЫ ==========

    public abstract com.viaversion.viaversion.libs.fastutil.objects.ObjectListIterator iterator();

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator spliterator() {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.AbstractObjectList$IndexBasedSpliterator.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectList.iterator, com.viaversion.viaversion.libs.fastutil.Size64.sizeOf, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators.asSpliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.fastutil.objects.ObjectListIterator listIterator();

    public abstract com.viaversion.viaversion.libs.fastutil.objects.ObjectListIterator listIterator(int arg0);

    public abstract com.viaversion.viaversion.libs.fastutil.objects.ObjectList subList(int arg0, int arg1);

    public abstract void size(int arg0);

    public abstract void getElements(int arg0, java.lang.Object[] arg1, int arg2, int arg3);

    public abstract void removeElements(int arg0, int arg1);

    public abstract void addElements(int arg0, java.lang.Object[] arg1);

    public abstract void addElements(int arg0, java.lang.Object[] arg1, int arg2, int arg3);

    public void setElements(java.lang.Object[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectList.setElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setElements(int arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectList.setElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setElements(int arg0, java.lang.Object[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 97
        // Строковые константы: "Index (", ") is negative", "Index (" и еще 5
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectList.size и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(int arg0, com.viaversion.viaversion.libs.fastutil.objects.ObjectList arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(com.viaversion.viaversion.libs.fastutil.objects.ObjectList arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectList method7() {
        // Байткод инструкций: 2
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectList method7(java.lang.Object arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLists.singleton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectList method7(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectList method7(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectList method7(java.lang.Object[] arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectList.of, com.viaversion.viaversion.libs.fastutil.objects.ObjectImmutableList.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void sort(java.util.Comparator arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectList.toArray, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.stableSort, com.viaversion.viaversion.libs.fastutil.objects.ObjectList.setElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unstableSort(java.util.Comparator arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectList.toArray, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.unstableSort, com.viaversion.viaversion.libs.fastutil.objects.ObjectList.setElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Spliterator spliterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectList.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List subList(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectList.subList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ListIterator listIterator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ListIterator listIterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectList.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectList.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
