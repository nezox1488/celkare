package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Reference2LongMaps$Singleton.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Reference2LongMaps$Singleton extends it.unimi.dsi.fastutil.objects.Reference2LongFunctions$Singleton implements it.unimi.dsi.fastutil.objects.Reference2LongMap, java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSet entries;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceSet keys;
    protected transient it.unimi.dsi.fastutil.longs.LongCollection values;

    // ========== МЕТОДЫ ==========

    protected Reference2LongMaps$Singleton(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongFunctions$Singleton.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsValue(long arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$Singleton.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Long.longValue
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$Singleton.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet reference2LongEntrySet() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReference2LongMap$BasicEntry.<init>, it.unimi.dsi.fastutil.objects.ObjectSets.singleton
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$Singleton.entries, it.unimi.dsi.fastutil.objects.Reference2LongMaps$Singleton.key, it.unimi.dsi.fastutil.objects.Reference2LongMaps$Singleton.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMaps$Singleton.reference2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceSet keySet() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceSets.singleton
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$Singleton.keys, it.unimi.dsi.fastutil.objects.Reference2LongMaps$Singleton.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongCollection values() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongSets.singleton
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$Singleton.values, it.unimi.dsi.fastutil.objects.Reference2LongMaps$Singleton.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.long2int
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$Singleton.key, it.unimi.dsi.fastutil.objects.Reference2LongMaps$Singleton.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.Map.size, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.next, it.unimi.dsi.fastutil.objects.Reference2LongMaps$Singleton.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "{", "=>", "}"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$Singleton.key, it.unimi.dsi.fastutil.objects.Reference2LongMaps$Singleton.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMaps$Singleton.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMaps$Singleton.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMaps$Singleton.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
