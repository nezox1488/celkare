package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2DoubleMaps$SynchronizedMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Long2DoubleMaps$SynchronizedMap extends it.unimi.dsi.fastutil.longs.Long2DoubleFunctions$SynchronizedFunction implements it.unimi.dsi.fastutil.longs.Long2DoubleMap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    protected final it.unimi.dsi.fastutil.longs.Long2DoubleMap map;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSet entries;
    protected transient it.unimi.dsi.fastutil.longs.LongSet keys;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleCollection values;

    // ========== МЕТОДЫ ==========

    protected Long2DoubleMaps$SynchronizedMap(it.unimi.dsi.fastutil.longs.Long2DoubleMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Long2DoubleMaps$SynchronizedMap(it.unimi.dsi.fastutil.longs.Long2DoubleMap arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsValue(double arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet long2DoubleEntrySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.long2DoubleEntrySet, it.unimi.dsi.fastutil.objects.ObjectSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.entries, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.long2DoubleEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSet keySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.keySet, it.unimi.dsi.fastutil.longs.LongSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.keys, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleCollection values() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.values, it.unimi.dsi.fastutil.doubles.DoubleCollections.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.values, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.isEmpty
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getOrDefault(long arg0, double arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.forEach
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void replaceAll(java.util.function.BiFunction arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.replaceAll
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double putIfAbsent(long arg0, double arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean remove(long arg0, double arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double replace(long arg0, double arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean replace(long arg0, double arg1, double arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double computeIfAbsent(long arg0, java.util.function.LongToDoubleFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double computeIfAbsentNullable(long arg0, java.util.function.LongFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.computeIfAbsentNullable
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double computeIfAbsentPartial(long arg0, it.unimi.dsi.fastutil.longs.Long2DoubleFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.computeIfAbsentPartial
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double computeIfPresent(long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double compute(long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double merge(long arg0, double arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.Double getOrDefault(java.lang.Object arg0, java.lang.Double arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Double replace(java.lang.Long arg0, java.lang.Double arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Long arg0, java.lang.Double arg1, java.lang.Double arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Double putIfAbsent(java.lang.Long arg0, java.lang.Double arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Double computeIfAbsent(java.lang.Long arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Double computeIfPresent(java.lang.Long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Double compute(java.lang.Long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Double merge(java.lang.Long arg0, java.lang.Double arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(java.lang.Object arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.compute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.computeIfPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(java.lang.Object arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.computeIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object replace(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object putIfAbsent(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.putIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.getOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleMaps$SynchronizedMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
