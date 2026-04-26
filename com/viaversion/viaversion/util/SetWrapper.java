package com.viaversion.viaversion.util;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/util/SetWrapper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class SetWrapper extends com.google.common.collect.ForwardingSet {

    // ========== ПОЛЯ ==========
    private final java.util.Set set;
    private final java.util.function.Consumer addListener;

    // ========== МЕТОДЫ ==========

    public SetWrapper(java.util.Set arg0, java.util.function.Consumer arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.ForwardingSet.<init>
        // Доступ к полям: com.viaversion.viaversion.util.SetWrapper.set, com.viaversion.viaversion.util.SetWrapper.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.function.Consumer.accept, com.google.common.collect.ForwardingSet.add
        // Доступ к полям: com.viaversion.viaversion.util.SetWrapper.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.function.Consumer.accept, com.google.common.collect.ForwardingSet.addAll
        // Доступ к полям: com.viaversion.viaversion.util.SetWrapper.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.util.Set delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.util.SetWrapper.originalSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set originalSet() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.util.SetWrapper.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Collection delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.util.SetWrapper.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.util.SetWrapper.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
