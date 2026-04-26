package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2BooleanMaps$SynchronizedMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Double2BooleanMaps$SynchronizedMap extends it.unimi.dsi.fastutil.doubles.Double2BooleanFunctions$SynchronizedFunction implements it.unimi.dsi.fastutil.doubles.Double2BooleanMap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    protected final it.unimi.dsi.fastutil.doubles.Double2BooleanMap map;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSet entries;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleSet keys;
    protected transient it.unimi.dsi.fastutil.booleans.BooleanCollection values;

    // ========== МЕТОДЫ ==========

    protected Double2BooleanMaps$SynchronizedMap(it.unimi.dsi.fastutil.doubles.Double2BooleanMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Double2BooleanMaps$SynchronizedMap(it.unimi.dsi.fastutil.doubles.Double2BooleanMap arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanFunctions$SynchronizedFunction.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsValue(boolean arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.containsValue
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet double2BooleanEntrySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.double2BooleanEntrySet, it.unimi.dsi.fastutil.objects.ObjectSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.entries, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.double2BooleanEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSet keySet() {
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.keySet, it.unimi.dsi.fastutil.doubles.DoubleSets.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.keys, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanCollection values() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.values, it.unimi.dsi.fastutil.booleans.BooleanCollections.synchronize
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.values, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.isEmpty
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getOrDefault(double arg0, boolean arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.forEach
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void replaceAll(java.util.function.BiFunction arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.replaceAll
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean putIfAbsent(double arg0, boolean arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(double arg0, boolean arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(double arg0, boolean arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(double arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeIfAbsent(double arg0, java.util.function.DoublePredicate arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeIfAbsentNullable(double arg0, java.util.function.DoubleFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.computeIfAbsentNullable
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeIfAbsentPartial(double arg0, it.unimi.dsi.fastutil.doubles.Double2BooleanFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.computeIfAbsentPartial
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeIfPresent(double arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean compute(double arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean merge(double arg0, boolean arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Boolean getOrDefault(java.lang.Object arg0, java.lang.Boolean arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.getOrDefault
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Boolean replace(java.lang.Double arg0, java.lang.Boolean arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Double arg0, java.lang.Boolean arg1, java.lang.Boolean arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.replace
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Boolean putIfAbsent(java.lang.Double arg0, java.lang.Boolean arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.putIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Boolean computeIfAbsent(java.lang.Double arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.computeIfAbsent
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Boolean computeIfPresent(java.lang.Double arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.computeIfPresent
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Boolean compute(java.lang.Double arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.compute
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Boolean merge(java.lang.Double arg0, java.lang.Boolean arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.merge
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.sync, it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(java.lang.Object arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.compute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.computeIfPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(java.lang.Object arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.computeIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object replace(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object putIfAbsent(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.putIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.getOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMaps$SynchronizedMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
