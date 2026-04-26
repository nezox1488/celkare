package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/AbstractReference2CharMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractReference2CharMap extends it.unimi.dsi.fastutil.objects.AbstractReference2CharFunction implements it.unimi.dsi.fastutil.objects.Reference2CharMap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -4940583368468432370;

    // ========== МЕТОДЫ ==========

    protected AbstractReference2CharMap() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReference2CharFunction.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsValue(char arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReference2CharMap.values, it.unimi.dsi.fastutil.chars.CharCollection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReference2CharMap.reference2CharEntrySet, it.unimi.dsi.fastutil.objects.ObjectSet.iterator, it.unimi.dsi.fastutil.objects.ObjectIterator.hasNext, it.unimi.dsi.fastutil.objects.ObjectIterator.next, it.unimi.dsi.fastutil.objects.Reference2CharMap$Entry.getKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReference2CharMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceSet keySet() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReference2CharMap$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharCollection values() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReference2CharMap$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 52
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMaps.fastIterator, it.unimi.dsi.fastutil.objects.ObjectIterator.hasNext, it.unimi.dsi.fastutil.objects.ObjectIterator.next, it.unimi.dsi.fastutil.objects.Reference2CharMap$Entry.getKey, it.unimi.dsi.fastutil.objects.Reference2CharMap$Entry.getCharValue и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int hashCode() {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReference2CharMap.size, it.unimi.dsi.fastutil.objects.Reference2CharMaps.fastIterator, it.unimi.dsi.fastutil.objects.ObjectIterator.next, java.lang.Object.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.AbstractReference2CharMap.size, it.unimi.dsi.fastutil.objects.AbstractReference2CharMap.reference2CharEntrySet, java.util.Map.entrySet, it.unimi.dsi.fastutil.objects.ObjectSet.containsAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 71
        // Строковые константы: "{", ", ", "(this map)" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, it.unimi.dsi.fastutil.objects.Reference2CharMaps.fastIterator, it.unimi.dsi.fastutil.objects.AbstractReference2CharMap.size, java.lang.StringBuilder.append, it.unimi.dsi.fastutil.objects.ObjectIterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReference2CharMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReference2CharMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
