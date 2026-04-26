package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/Byte2LongMaps$SynchronizedMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Byte2LongMaps$SynchronizedMap extends it.unimi.dsi.fastutil.bytes.Byte2LongFunctions$SynchronizedFunction implements it.unimi.dsi.fastutil.bytes.Byte2LongMap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    protected final it.unimi.dsi.fastutil.bytes.Byte2LongMap map;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSet entries;
    protected transient it.unimi.dsi.fastutil.bytes.ByteSet keys;
    protected transient it.unimi.dsi.fastutil.longs.LongCollection values;

    // ========== МЕТОДЫ ==========

    protected Byte2LongMaps$SynchronizedMap(it.unimi.dsi.fastutil.bytes.Byte2LongMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Byte2LongMaps$SynchronizedMap(it.unimi.dsi.fastutil.bytes.Byte2LongMap arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsValue(long arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet byte2LongEntrySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.byte2LongEntrySet, it.unimi.dsi.fastutil.objects.ObjectSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.entries, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.byte2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSet keySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.keySet, it.unimi.dsi.fastutil.bytes.ByteSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.keys, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongCollection values() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.values, it.unimi.dsi.fastutil.longs.LongCollections.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.values, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.isEmpty
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getOrDefault(byte arg0, long arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.forEach
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void replaceAll(java.util.function.BiFunction arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.replaceAll
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long putIfAbsent(byte arg0, long arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean remove(byte arg0, long arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long replace(byte arg0, long arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean replace(byte arg0, long arg1, long arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long computeIfAbsent(byte arg0, java.util.function.IntToLongFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeIfAbsentNullable(byte arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.computeIfAbsentNullable
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeIfAbsentPartial(byte arg0, it.unimi.dsi.fastutil.bytes.Byte2LongFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.computeIfAbsentPartial
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeIfPresent(byte arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long compute(byte arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long merge(byte arg0, long arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Long getOrDefault(java.lang.Object arg0, java.lang.Long arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Long replace(java.lang.Byte arg0, java.lang.Long arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Byte arg0, java.lang.Long arg1, java.lang.Long arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Long putIfAbsent(java.lang.Byte arg0, java.lang.Long arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Long computeIfAbsent(java.lang.Byte arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Long computeIfPresent(java.lang.Byte arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Long compute(java.lang.Byte arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Long merge(java.lang.Byte arg0, java.lang.Long arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(java.lang.Object arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.compute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.computeIfPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(java.lang.Object arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.computeIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object replace(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object putIfAbsent(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.putIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.getOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMaps$SynchronizedMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
