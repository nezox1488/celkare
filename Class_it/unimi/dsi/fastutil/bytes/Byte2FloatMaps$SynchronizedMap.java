package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/Byte2FloatMaps$SynchronizedMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Byte2FloatMaps$SynchronizedMap extends it.unimi.dsi.fastutil.bytes.Byte2FloatFunctions$SynchronizedFunction implements it.unimi.dsi.fastutil.bytes.Byte2FloatMap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    protected final it.unimi.dsi.fastutil.bytes.Byte2FloatMap map;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSet entries;
    protected transient it.unimi.dsi.fastutil.bytes.ByteSet keys;
    protected transient it.unimi.dsi.fastutil.floats.FloatCollection values;

    // ========== МЕТОДЫ ==========

    protected Byte2FloatMaps$SynchronizedMap(it.unimi.dsi.fastutil.bytes.Byte2FloatMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Byte2FloatMaps$SynchronizedMap(it.unimi.dsi.fastutil.bytes.Byte2FloatMap arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsValue(float arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet byte2FloatEntrySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.byte2FloatEntrySet, it.unimi.dsi.fastutil.objects.ObjectSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.entries, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.byte2FloatEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSet keySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.keySet, it.unimi.dsi.fastutil.bytes.ByteSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.keys, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatCollection values() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.values, it.unimi.dsi.fastutil.floats.FloatCollections.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.values, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.isEmpty
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getOrDefault(byte arg0, float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.forEach
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void replaceAll(java.util.function.BiFunction arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.replaceAll
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float putIfAbsent(byte arg0, float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean remove(byte arg0, float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float replace(byte arg0, float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean replace(byte arg0, float arg1, float arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float computeIfAbsent(byte arg0, java.util.function.IntToDoubleFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeIfAbsentNullable(byte arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.computeIfAbsentNullable
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeIfAbsentPartial(byte arg0, it.unimi.dsi.fastutil.bytes.Byte2FloatFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.computeIfAbsentPartial
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeIfPresent(byte arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float compute(byte arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float merge(byte arg0, float arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.lang.Float getOrDefault(java.lang.Object arg0, java.lang.Float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Float replace(java.lang.Byte arg0, java.lang.Float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Byte arg0, java.lang.Float arg1, java.lang.Float arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Float putIfAbsent(java.lang.Byte arg0, java.lang.Float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Float computeIfAbsent(java.lang.Byte arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Float computeIfPresent(java.lang.Byte arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Float compute(java.lang.Byte arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Float merge(java.lang.Byte arg0, java.lang.Float arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(java.lang.Object arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.compute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.computeIfPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(java.lang.Object arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.computeIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object replace(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object putIfAbsent(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.putIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.getOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatMaps$SynchronizedMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
