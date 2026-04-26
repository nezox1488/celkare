package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2FloatMaps$SynchronizedMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Long2FloatMaps$SynchronizedMap extends it.unimi.dsi.fastutil.longs.Long2FloatFunctions$SynchronizedFunction implements it.unimi.dsi.fastutil.longs.Long2FloatMap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    protected final it.unimi.dsi.fastutil.longs.Long2FloatMap map;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSet entries;
    protected transient it.unimi.dsi.fastutil.longs.LongSet keys;
    protected transient it.unimi.dsi.fastutil.floats.FloatCollection values;

    // ========== МЕТОДЫ ==========

    protected Long2FloatMaps$SynchronizedMap(it.unimi.dsi.fastutil.longs.Long2FloatMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Long2FloatMaps$SynchronizedMap(it.unimi.dsi.fastutil.longs.Long2FloatMap arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsValue(float arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet long2FloatEntrySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.long2FloatEntrySet, it.unimi.dsi.fastutil.objects.ObjectSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.entries, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.long2FloatEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSet keySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.keySet, it.unimi.dsi.fastutil.longs.LongSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.keys, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatCollection values() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.values, it.unimi.dsi.fastutil.floats.FloatCollections.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.values, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.isEmpty
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getOrDefault(long arg0, float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.forEach
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void replaceAll(java.util.function.BiFunction arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.replaceAll
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float putIfAbsent(long arg0, float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean remove(long arg0, float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float replace(long arg0, float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean replace(long arg0, float arg1, float arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float computeIfAbsent(long arg0, java.util.function.LongToDoubleFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeIfAbsentNullable(long arg0, java.util.function.LongFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.computeIfAbsentNullable
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeIfAbsentPartial(long arg0, it.unimi.dsi.fastutil.longs.Long2FloatFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.computeIfAbsentPartial
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeIfPresent(long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float compute(long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float merge(long arg0, float arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.lang.Float getOrDefault(java.lang.Object arg0, java.lang.Float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Float replace(java.lang.Long arg0, java.lang.Float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Long arg0, java.lang.Float arg1, java.lang.Float arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Float putIfAbsent(java.lang.Long arg0, java.lang.Float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Float computeIfAbsent(java.lang.Long arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Float computeIfPresent(java.lang.Long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Float compute(java.lang.Long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Float merge(java.lang.Long arg0, java.lang.Float arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(java.lang.Object arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.compute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.computeIfPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(java.lang.Object arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.computeIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object replace(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object putIfAbsent(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.putIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.getOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMaps$SynchronizedMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
