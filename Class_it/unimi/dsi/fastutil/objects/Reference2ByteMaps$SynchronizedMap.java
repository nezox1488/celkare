package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Reference2ByteMaps$SynchronizedMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Reference2ByteMaps$SynchronizedMap extends it.unimi.dsi.fastutil.objects.Reference2ByteFunctions$SynchronizedFunction implements it.unimi.dsi.fastutil.objects.Reference2ByteMap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    protected final it.unimi.dsi.fastutil.objects.Reference2ByteMap map;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSet entries;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceSet keys;
    protected transient it.unimi.dsi.fastutil.bytes.ByteCollection values;

    // ========== МЕТОДЫ ==========

    protected Reference2ByteMaps$SynchronizedMap(it.unimi.dsi.fastutil.objects.Reference2ByteMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Reference2ByteMaps$SynchronizedMap(it.unimi.dsi.fastutil.objects.Reference2ByteMap arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsValue(byte arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet reference2ByteEntrySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.reference2ByteEntrySet, it.unimi.dsi.fastutil.objects.ObjectSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.entries, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.reference2ByteEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceSet keySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.keySet, it.unimi.dsi.fastutil.objects.ReferenceSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.keys, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteCollection values() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.values, it.unimi.dsi.fastutil.bytes.ByteCollections.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.values, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.isEmpty
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte getOrDefault(java.lang.Object arg0, byte arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.forEach
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void replaceAll(java.util.function.BiFunction arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.replaceAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte putIfAbsent(java.lang.Object arg0, byte arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(java.lang.Object arg0, byte arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte replace(java.lang.Object arg0, byte arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean replace(java.lang.Object arg0, byte arg1, byte arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte computeByteIfAbsent(java.lang.Object arg0, java.util.function.ToIntFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.computeByteIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte computeByteIfAbsentPartial(java.lang.Object arg0, it.unimi.dsi.fastutil.objects.Reference2ByteFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.computeByteIfAbsentPartial
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte computeByteIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.computeByteIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte computeByte(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.computeByte
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte mergeByte(java.lang.Object arg0, byte arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.mergeByte
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Byte getOrDefault(java.lang.Object arg0, java.lang.Byte arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Byte replace(java.lang.Object arg0, java.lang.Byte arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Object arg0, java.lang.Byte arg1, java.lang.Byte arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Byte putIfAbsent(java.lang.Object arg0, java.lang.Byte arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Byte computeIfAbsent(java.lang.Object arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Byte computeIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Byte compute(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Byte merge(java.lang.Object arg0, java.lang.Byte arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(java.lang.Object arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.compute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.computeIfPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(java.lang.Object arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.computeIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object replace(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object putIfAbsent(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.putIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.getOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ByteMaps$SynchronizedMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
