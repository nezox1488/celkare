package org.apache.commons.lang3;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/ClassUtils$2$1.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class ClassUtils$2$1 implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    java.util.Iterator interfaces;
    final java.util.Iterator val$wrapped;
    final java.util.Set val$seenInterfaces;
    final org.apache.commons.lang3.ClassUtils$2 this$0;

    // ========== МЕТОДЫ ==========

    ClassUtils$2$1(org.apache.commons.lang3.ClassUtils$2 arg0, java.util.Iterator arg1, java.util.Set arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, java.util.Collections.emptySet, java.util.Set.iterator
        // Доступ к полям: org.apache.commons.lang3.ClassUtils$2$1.this$0, org.apache.commons.lang3.ClassUtils$2$1.val$wrapped, org.apache.commons.lang3.ClassUtils$2$1.val$seenInterfaces, org.apache.commons.lang3.ClassUtils$2$1.interfaces
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Iterator.hasNext
        // Доступ к полям: org.apache.commons.lang3.ClassUtils$2$1.interfaces, org.apache.commons.lang3.ClassUtils$2$1.val$wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Class next() {
        // Байткод инструкций: 36
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Set.add, java.util.LinkedHashSet.<init>, org.apache.commons.lang3.ClassUtils$2$1.walkInterfaces
        // Доступ к полям: org.apache.commons.lang3.ClassUtils$2$1.interfaces, org.apache.commons.lang3.ClassUtils$2$1.val$seenInterfaces, org.apache.commons.lang3.ClassUtils$2$1.val$wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void walkInterfaces(java.util.Set arg0, java.lang.Class arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.Class.getInterfaces, java.util.Set.contains, java.util.Set.add, org.apache.commons.lang3.ClassUtils$2$1.walkInterfaces
        // Доступ к полям: org.apache.commons.lang3.ClassUtils$2$1.val$seenInterfaces
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.ClassUtils$2$1.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
