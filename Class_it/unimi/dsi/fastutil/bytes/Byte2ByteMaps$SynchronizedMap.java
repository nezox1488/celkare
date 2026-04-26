package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/Byte2ByteMaps$SynchronizedMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Byte2ByteMaps$SynchronizedMap extends it.unimi.dsi.fastutil.bytes.Byte2ByteFunctions$SynchronizedFunction implements it.unimi.dsi.fastutil.bytes.Byte2ByteMap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    protected final it.unimi.dsi.fastutil.bytes.Byte2ByteMap map;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSet entries;
    protected transient it.unimi.dsi.fastutil.bytes.ByteSet keys;
    protected transient it.unimi.dsi.fastutil.bytes.ByteCollection values;

    // ========== МЕТОДЫ ==========

    protected Byte2ByteMaps$SynchronizedMap(it.unimi.dsi.fastutil.bytes.Byte2ByteMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Byte2ByteMaps$SynchronizedMap(it.unimi.dsi.fastutil.bytes.Byte2ByteMap arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsValue(byte arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet byte2ByteEntrySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.byte2ByteEntrySet, it.unimi.dsi.fastutil.objects.ObjectSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.entries, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.byte2ByteEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSet keySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.keySet, it.unimi.dsi.fastutil.bytes.ByteSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.keys, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteCollection values() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.values, it.unimi.dsi.fastutil.bytes.ByteCollections.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.values, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.isEmpty
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte getOrDefault(byte arg0, byte arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.forEach
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void replaceAll(java.util.function.BiFunction arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.replaceAll
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte putIfAbsent(byte arg0, byte arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(byte arg0, byte arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte replace(byte arg0, byte arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean replace(byte arg0, byte arg1, byte arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte computeIfAbsent(byte arg0, java.util.function.IntUnaryOperator arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte computeIfAbsentNullable(byte arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.computeIfAbsentNullable
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte computeIfAbsentPartial(byte arg0, it.unimi.dsi.fastutil.bytes.Byte2ByteFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.computeIfAbsentPartial
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte computeIfPresent(byte arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte compute(byte arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte merge(byte arg0, byte arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Byte getOrDefault(java.lang.Object arg0, java.lang.Byte arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Byte replace(java.lang.Byte arg0, java.lang.Byte arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Byte arg0, java.lang.Byte arg1, java.lang.Byte arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Byte putIfAbsent(java.lang.Byte arg0, java.lang.Byte arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Byte computeIfAbsent(java.lang.Byte arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Byte computeIfPresent(java.lang.Byte arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Byte compute(java.lang.Byte arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Byte merge(java.lang.Byte arg0, java.lang.Byte arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(java.lang.Object arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.compute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.computeIfPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(java.lang.Object arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.computeIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object replace(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object putIfAbsent(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.putIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.getOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMaps$SynchronizedMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
