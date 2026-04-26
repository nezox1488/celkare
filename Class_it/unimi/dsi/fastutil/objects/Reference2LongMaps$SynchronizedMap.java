package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Reference2LongMaps$SynchronizedMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Reference2LongMaps$SynchronizedMap extends it.unimi.dsi.fastutil.objects.Reference2LongFunctions$SynchronizedFunction implements it.unimi.dsi.fastutil.objects.Reference2LongMap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    protected final it.unimi.dsi.fastutil.objects.Reference2LongMap map;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSet entries;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceSet keys;
    protected transient it.unimi.dsi.fastutil.longs.LongCollection values;

    // ========== МЕТОДЫ ==========

    protected Reference2LongMaps$SynchronizedMap(it.unimi.dsi.fastutil.objects.Reference2LongMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Reference2LongMaps$SynchronizedMap(it.unimi.dsi.fastutil.objects.Reference2LongMap arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsValue(long arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet reference2LongEntrySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.reference2LongEntrySet, it.unimi.dsi.fastutil.objects.ObjectSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.entries, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.reference2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceSet keySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.keySet, it.unimi.dsi.fastutil.objects.ReferenceSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.keys, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongCollection values() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.values, it.unimi.dsi.fastutil.longs.LongCollections.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.values, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.isEmpty
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getOrDefault(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.forEach
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void replaceAll(java.util.function.BiFunction arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.replaceAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long putIfAbsent(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean remove(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long replace(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean replace(java.lang.Object arg0, long arg1, long arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long computeLongIfAbsent(java.lang.Object arg0, java.util.function.ToLongFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.computeLongIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeLongIfAbsentPartial(java.lang.Object arg0, it.unimi.dsi.fastutil.objects.Reference2LongFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.computeLongIfAbsentPartial
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeLongIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.computeLongIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeLong(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.computeLong
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long mergeLong(java.lang.Object arg0, long arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.mergeLong
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Long getOrDefault(java.lang.Object arg0, java.lang.Long arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Long replace(java.lang.Object arg0, java.lang.Long arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Object arg0, java.lang.Long arg1, java.lang.Long arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Long putIfAbsent(java.lang.Object arg0, java.lang.Long arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Long computeIfAbsent(java.lang.Object arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Long computeIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Long compute(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Long merge(java.lang.Object arg0, java.lang.Long arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(java.lang.Object arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.compute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.computeIfPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(java.lang.Object arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.computeIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object replace(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object putIfAbsent(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.putIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.getOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongMaps$SynchronizedMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
