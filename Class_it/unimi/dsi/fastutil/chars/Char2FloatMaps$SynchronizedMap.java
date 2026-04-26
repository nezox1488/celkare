package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/Char2FloatMaps$SynchronizedMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Char2FloatMaps$SynchronizedMap extends it.unimi.dsi.fastutil.chars.Char2FloatFunctions$SynchronizedFunction implements it.unimi.dsi.fastutil.chars.Char2FloatMap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    protected final it.unimi.dsi.fastutil.chars.Char2FloatMap map;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSet entries;
    protected transient it.unimi.dsi.fastutil.chars.CharSet keys;
    protected transient it.unimi.dsi.fastutil.floats.FloatCollection values;

    // ========== МЕТОДЫ ==========

    protected Char2FloatMaps$SynchronizedMap(it.unimi.dsi.fastutil.chars.Char2FloatMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Char2FloatMaps$SynchronizedMap(it.unimi.dsi.fastutil.chars.Char2FloatMap arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsValue(float arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet char2FloatEntrySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.char2FloatEntrySet, it.unimi.dsi.fastutil.objects.ObjectSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.entries, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.char2FloatEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharSet keySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.keySet, it.unimi.dsi.fastutil.chars.CharSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.keys, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatCollection values() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.values, it.unimi.dsi.fastutil.floats.FloatCollections.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.values, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.isEmpty
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getOrDefault(char arg0, float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.forEach
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void replaceAll(java.util.function.BiFunction arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.replaceAll
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float putIfAbsent(char arg0, float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean remove(char arg0, float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float replace(char arg0, float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean replace(char arg0, float arg1, float arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float computeIfAbsent(char arg0, java.util.function.IntToDoubleFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeIfAbsentNullable(char arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.computeIfAbsentNullable
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeIfAbsentPartial(char arg0, it.unimi.dsi.fastutil.chars.Char2FloatFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.computeIfAbsentPartial
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeIfPresent(char arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float compute(char arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float merge(char arg0, float arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.lang.Float getOrDefault(java.lang.Object arg0, java.lang.Float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Float replace(java.lang.Character arg0, java.lang.Float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Character arg0, java.lang.Float arg1, java.lang.Float arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Float putIfAbsent(java.lang.Character arg0, java.lang.Float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Float computeIfAbsent(java.lang.Character arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Float computeIfPresent(java.lang.Character arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Float compute(java.lang.Character arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Float merge(java.lang.Character arg0, java.lang.Float arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(java.lang.Object arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.compute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.computeIfPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(java.lang.Object arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.computeIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object replace(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object putIfAbsent(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.putIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.getOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMaps$SynchronizedMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
