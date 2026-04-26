package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/Char2IntMaps$SynchronizedMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Char2IntMaps$SynchronizedMap extends it.unimi.dsi.fastutil.chars.Char2IntFunctions$SynchronizedFunction implements it.unimi.dsi.fastutil.chars.Char2IntMap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    protected final it.unimi.dsi.fastutil.chars.Char2IntMap map;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSet entries;
    protected transient it.unimi.dsi.fastutil.chars.CharSet keys;
    protected transient it.unimi.dsi.fastutil.ints.IntCollection values;

    // ========== МЕТОДЫ ==========

    protected Char2IntMaps$SynchronizedMap(it.unimi.dsi.fastutil.chars.Char2IntMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Char2IntMaps$SynchronizedMap(it.unimi.dsi.fastutil.chars.Char2IntMap arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsValue(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet char2IntEntrySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.char2IntEntrySet, it.unimi.dsi.fastutil.objects.ObjectSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.entries, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.char2IntEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharSet keySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.keySet, it.unimi.dsi.fastutil.chars.CharSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.keys, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntCollection values() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.values, it.unimi.dsi.fastutil.ints.IntCollections.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.values, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.isEmpty
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOrDefault(char arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.forEach
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void replaceAll(java.util.function.BiFunction arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.replaceAll
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int putIfAbsent(char arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(char arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int replace(char arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean replace(char arg0, int arg1, int arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int computeIfAbsent(char arg0, java.util.function.IntUnaryOperator arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfAbsentNullable(char arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.computeIfAbsentNullable
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfAbsentPartial(char arg0, it.unimi.dsi.fastutil.chars.Char2IntFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.computeIfAbsentPartial
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfPresent(char arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compute(char arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int merge(char arg0, int arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Integer getOrDefault(java.lang.Object arg0, java.lang.Integer arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Integer replace(java.lang.Character arg0, java.lang.Integer arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Character arg0, java.lang.Integer arg1, java.lang.Integer arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Integer putIfAbsent(java.lang.Character arg0, java.lang.Integer arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Integer computeIfAbsent(java.lang.Character arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Integer computeIfPresent(java.lang.Character arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Integer compute(java.lang.Character arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Integer merge(java.lang.Character arg0, java.lang.Integer arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(java.lang.Object arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.compute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.computeIfPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(java.lang.Object arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.computeIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object replace(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object putIfAbsent(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.putIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.getOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntMaps$SynchronizedMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
