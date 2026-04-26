package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/Int2DoubleMaps$SynchronizedMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Int2DoubleMaps$SynchronizedMap extends it.unimi.dsi.fastutil.ints.Int2DoubleFunctions$SynchronizedFunction implements it.unimi.dsi.fastutil.ints.Int2DoubleMap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    protected final it.unimi.dsi.fastutil.ints.Int2DoubleMap map;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSet entries;
    protected transient it.unimi.dsi.fastutil.ints.IntSet keys;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleCollection values;

    // ========== МЕТОДЫ ==========

    protected Int2DoubleMaps$SynchronizedMap(it.unimi.dsi.fastutil.ints.Int2DoubleMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Int2DoubleMaps$SynchronizedMap(it.unimi.dsi.fastutil.ints.Int2DoubleMap arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsValue(double arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet int2DoubleEntrySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.int2DoubleEntrySet, it.unimi.dsi.fastutil.objects.ObjectSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.entries, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.int2DoubleEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntSet keySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.keySet, it.unimi.dsi.fastutil.ints.IntSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.keys, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleCollection values() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.values, it.unimi.dsi.fastutil.doubles.DoubleCollections.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.values, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.isEmpty
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getOrDefault(int arg0, double arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.forEach
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void replaceAll(java.util.function.BiFunction arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.replaceAll
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double putIfAbsent(int arg0, double arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean remove(int arg0, double arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double replace(int arg0, double arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean replace(int arg0, double arg1, double arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double computeIfAbsent(int arg0, java.util.function.IntToDoubleFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double computeIfAbsentNullable(int arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.computeIfAbsentNullable
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double computeIfAbsentPartial(int arg0, it.unimi.dsi.fastutil.ints.Int2DoubleFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.computeIfAbsentPartial
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double computeIfPresent(int arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double compute(int arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double merge(int arg0, double arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.Double getOrDefault(java.lang.Object arg0, java.lang.Double arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Double replace(java.lang.Integer arg0, java.lang.Double arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Integer arg0, java.lang.Double arg1, java.lang.Double arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Double putIfAbsent(java.lang.Integer arg0, java.lang.Double arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Double computeIfAbsent(java.lang.Integer arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Double computeIfPresent(java.lang.Integer arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Double compute(java.lang.Integer arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Double merge(java.lang.Integer arg0, java.lang.Double arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(java.lang.Object arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.compute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.computeIfPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(java.lang.Object arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.computeIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object replace(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object putIfAbsent(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.putIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.getOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleMaps$SynchronizedMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
