package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/AbstractDouble2BooleanMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractDouble2BooleanMap extends it.unimi.dsi.fastutil.doubles.AbstractDouble2BooleanFunction implements it.unimi.dsi.fastutil.doubles.Double2BooleanMap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -4940583368468432370;

    // ========== МЕТОДЫ ==========

    protected AbstractDouble2BooleanMap() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2BooleanFunction.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsValue(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2BooleanMap.values, it.unimi.dsi.fastutil.booleans.BooleanCollection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsKey(double arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2BooleanMap.double2BooleanEntrySet, it.unimi.dsi.fastutil.objects.ObjectSet.iterator, it.unimi.dsi.fastutil.objects.ObjectIterator.hasNext, it.unimi.dsi.fastutil.objects.ObjectIterator.next, it.unimi.dsi.fastutil.doubles.Double2BooleanMap$Entry.getDoubleKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2BooleanMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSet keySet() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2BooleanMap$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanCollection values() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2BooleanMap$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps.fastIterator, it.unimi.dsi.fastutil.objects.ObjectIterator.hasNext, it.unimi.dsi.fastutil.objects.ObjectIterator.next, it.unimi.dsi.fastutil.doubles.Double2BooleanMap$Entry.getDoubleKey, it.unimi.dsi.fastutil.doubles.Double2BooleanMap$Entry.getBooleanValue и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int hashCode() {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2BooleanMap.size, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps.fastIterator, it.unimi.dsi.fastutil.objects.ObjectIterator.next, java.lang.Object.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.doubles.AbstractDouble2BooleanMap.size, it.unimi.dsi.fastutil.doubles.AbstractDouble2BooleanMap.double2BooleanEntrySet, java.util.Map.entrySet, it.unimi.dsi.fastutil.objects.ObjectSet.containsAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 60
        // Строковые константы: "{", ", ", "=>" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps.fastIterator, it.unimi.dsi.fastutil.doubles.AbstractDouble2BooleanMap.size, java.lang.StringBuilder.append, it.unimi.dsi.fastutil.objects.ObjectIterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2BooleanMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2BooleanMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
