package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Maps$AsMapView.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Maps$AsMapView extends com.google.common.collect.Maps$ViewCachingAbstractMap {

    // ========== ПОЛЯ ==========
    private final java.util.Set set;
    final com.google.common.base.Function function;

    // ========== МЕТОДЫ ==========

    java.util.Set backingSet() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.Maps$AsMapView.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Maps$AsMapView(java.util.Set arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.Maps$ViewCachingAbstractMap.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.Maps$AsMapView.set, com.google.common.collect.Maps$AsMapView.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set createKeySet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps$AsMapView.backingSet, com.google.common.collect.Maps.access$200
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Collection createValues() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Collections2.transform
        // Доступ к полям: com.google.common.collect.Maps$AsMapView.set, com.google.common.collect.Maps$AsMapView.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps$AsMapView.backingSet, java.util.Set.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$AsMapView.backingSet, java.util.Set.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$AsMapView.getOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.Maps$AsMapView.backingSet, com.google.common.collect.Collections2.safeContains, com.google.common.base.Function.apply
        // Доступ к полям: com.google.common.collect.Maps$AsMapView.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.Maps$AsMapView.backingSet, java.util.Set.remove, com.google.common.base.Function.apply
        // Доступ к полям: com.google.common.collect.Maps$AsMapView.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps$AsMapView.backingSet, java.util.Set.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.Set createEntrySet() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$AsMapView$1EntrySetImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Maps$AsMapView.backingSet, java.util.Set.forEach
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$forEach$0(java.util.function.BiConsumer arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Function.apply, java.util.function.BiConsumer.accept
        // Доступ к полям: com.google.common.collect.Maps$AsMapView.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
