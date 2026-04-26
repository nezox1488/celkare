package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/AbstractChar2CharMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractChar2CharMap extends it.unimi.dsi.fastutil.chars.AbstractChar2CharFunction implements it.unimi.dsi.fastutil.chars.Char2CharMap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -4940583368468432370;

    // ========== МЕТОДЫ ==========

    protected AbstractChar2CharMap() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2CharFunction.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsValue(char arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2CharMap.values, it.unimi.dsi.fastutil.chars.CharCollection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsKey(char arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2CharMap.char2CharEntrySet, it.unimi.dsi.fastutil.objects.ObjectSet.iterator, it.unimi.dsi.fastutil.objects.ObjectIterator.hasNext, it.unimi.dsi.fastutil.objects.ObjectIterator.next, it.unimi.dsi.fastutil.chars.Char2CharMap$Entry.getCharKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2CharMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.chars.CharSet keySet() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2CharMap$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharCollection values() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2CharMap$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2CharMaps.fastIterator, it.unimi.dsi.fastutil.objects.ObjectIterator.hasNext, it.unimi.dsi.fastutil.objects.ObjectIterator.next, it.unimi.dsi.fastutil.chars.Char2CharMap$Entry.getCharKey, it.unimi.dsi.fastutil.chars.Char2CharMap$Entry.getCharValue и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int hashCode() {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2CharMap.size, it.unimi.dsi.fastutil.chars.Char2CharMaps.fastIterator, it.unimi.dsi.fastutil.objects.ObjectIterator.next, java.lang.Object.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.chars.AbstractChar2CharMap.size, it.unimi.dsi.fastutil.chars.AbstractChar2CharMap.char2CharEntrySet, java.util.Map.entrySet, it.unimi.dsi.fastutil.objects.ObjectSet.containsAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 60
        // Строковые константы: "{", ", ", "=>" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, it.unimi.dsi.fastutil.chars.Char2CharMaps.fastIterator, it.unimi.dsi.fastutil.chars.AbstractChar2CharMap.size, java.lang.StringBuilder.append, it.unimi.dsi.fastutil.objects.ObjectIterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2CharMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2CharMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
