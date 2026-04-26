package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Reference2CharMaps$SynchronizedMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Reference2CharMaps$SynchronizedMap extends it.unimi.dsi.fastutil.objects.Reference2CharFunctions$SynchronizedFunction implements it.unimi.dsi.fastutil.objects.Reference2CharMap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    protected final it.unimi.dsi.fastutil.objects.Reference2CharMap map;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSet entries;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceSet keys;
    protected transient it.unimi.dsi.fastutil.chars.CharCollection values;

    // ========== МЕТОДЫ ==========

    protected Reference2CharMaps$SynchronizedMap(it.unimi.dsi.fastutil.objects.Reference2CharMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Reference2CharMaps$SynchronizedMap(it.unimi.dsi.fastutil.objects.Reference2CharMap arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsValue(char arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet reference2CharEntrySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.reference2CharEntrySet, it.unimi.dsi.fastutil.objects.ObjectSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.entries, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.reference2CharEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceSet keySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.keySet, it.unimi.dsi.fastutil.objects.ReferenceSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.keys, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharCollection values() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.values, it.unimi.dsi.fastutil.chars.CharCollections.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.values, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.isEmpty
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char getOrDefault(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.forEach
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void replaceAll(java.util.function.BiFunction arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.replaceAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char putIfAbsent(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean remove(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char replace(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean replace(java.lang.Object arg0, char arg1, char arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char computeCharIfAbsent(java.lang.Object arg0, java.util.function.ToIntFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.computeCharIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char computeCharIfAbsentPartial(java.lang.Object arg0, it.unimi.dsi.fastutil.objects.Reference2CharFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.computeCharIfAbsentPartial
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char computeCharIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.computeCharIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char computeChar(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.computeChar
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char mergeChar(java.lang.Object arg0, char arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.mergeChar
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public java.lang.Character getOrDefault(java.lang.Object arg0, java.lang.Character arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Character replace(java.lang.Object arg0, java.lang.Character arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Object arg0, java.lang.Character arg1, java.lang.Character arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Character putIfAbsent(java.lang.Object arg0, java.lang.Character arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Character computeIfAbsent(java.lang.Object arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Character computeIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Character compute(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Character merge(java.lang.Object arg0, java.lang.Character arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(java.lang.Object arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.compute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.computeIfPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(java.lang.Object arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.computeIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object replace(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object putIfAbsent(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.putIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.getOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMaps$SynchronizedMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
