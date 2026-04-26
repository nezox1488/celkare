package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/Char2ReferenceMaps$SynchronizedMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Char2ReferenceMaps$SynchronizedMap extends it.unimi.dsi.fastutil.chars.Char2ReferenceFunctions$SynchronizedFunction implements it.unimi.dsi.fastutil.chars.Char2ReferenceMap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    protected final it.unimi.dsi.fastutil.chars.Char2ReferenceMap map;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSet entries;
    protected transient it.unimi.dsi.fastutil.chars.CharSet keys;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceCollection values;

    // ========== МЕТОДЫ ==========

    protected Char2ReferenceMaps$SynchronizedMap(it.unimi.dsi.fastutil.chars.Char2ReferenceMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Char2ReferenceMaps$SynchronizedMap(it.unimi.dsi.fastutil.chars.Char2ReferenceMap arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet char2ReferenceEntrySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.char2ReferenceEntrySet, it.unimi.dsi.fastutil.objects.ObjectSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.entries, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.char2ReferenceEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharSet keySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.keySet, it.unimi.dsi.fastutil.chars.CharSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.keys, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceCollection values() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.values, it.unimi.dsi.fastutil.objects.ReferenceCollections.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.values, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.isEmpty
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getOrDefault(char arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.forEach
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void replaceAll(java.util.function.BiFunction arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.replaceAll
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object putIfAbsent(char arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(char arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object replace(char arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(char arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object computeIfAbsent(char arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsentPartial(char arg0, it.unimi.dsi.fastutil.chars.Char2ReferenceFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.computeIfAbsentPartial
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(char arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(char arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(char arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object replace(java.lang.Character arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Character arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object putIfAbsent(java.lang.Character arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(java.lang.Character arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(java.lang.Character arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(java.lang.Character arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(java.lang.Character arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(java.lang.Object arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.compute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.computeIfPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(java.lang.Object arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.computeIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object replace(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object putIfAbsent(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.putIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMaps$SynchronizedMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
