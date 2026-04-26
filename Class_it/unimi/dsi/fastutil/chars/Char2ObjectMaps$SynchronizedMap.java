package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/Char2ObjectMaps$SynchronizedMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Char2ObjectMaps$SynchronizedMap extends it.unimi.dsi.fastutil.chars.Char2ObjectFunctions$SynchronizedFunction implements it.unimi.dsi.fastutil.chars.Char2ObjectMap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    protected final it.unimi.dsi.fastutil.chars.Char2ObjectMap map;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSet entries;
    protected transient it.unimi.dsi.fastutil.chars.CharSet keys;
    protected transient it.unimi.dsi.fastutil.objects.ObjectCollection values;

    // ========== МЕТОДЫ ==========

    protected Char2ObjectMaps$SynchronizedMap(it.unimi.dsi.fastutil.chars.Char2ObjectMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Char2ObjectMaps$SynchronizedMap(it.unimi.dsi.fastutil.chars.Char2ObjectMap arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet char2ObjectEntrySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.char2ObjectEntrySet, it.unimi.dsi.fastutil.objects.ObjectSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.entries, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.char2ObjectEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharSet keySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.keySet, it.unimi.dsi.fastutil.chars.CharSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.keys, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectCollection values() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.values, it.unimi.dsi.fastutil.objects.ObjectCollections.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.values, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.isEmpty
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getOrDefault(char arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.forEach
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void replaceAll(java.util.function.BiFunction arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.replaceAll
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object putIfAbsent(char arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(char arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object replace(char arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(char arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object computeIfAbsent(char arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsentPartial(char arg0, it.unimi.dsi.fastutil.chars.Char2ObjectFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.computeIfAbsentPartial
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(char arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(char arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(char arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object replace(java.lang.Character arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Character arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object putIfAbsent(java.lang.Character arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(java.lang.Character arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(java.lang.Character arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(java.lang.Character arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(java.lang.Character arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(java.lang.Object arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.compute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.computeIfPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(java.lang.Object arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.computeIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object replace(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object putIfAbsent(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.putIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectMaps$SynchronizedMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
