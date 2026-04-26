package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2LongMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Long2LongMap implements it.unimi.dsi.fastutil.longs.Long2LongFunction, java.util.Map {

    // ========== МЕТОДЫ ==========

    public abstract int size();

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void defaultReturnValue(long arg0);

    public abstract long defaultReturnValue();

    public abstract it.unimi.dsi.fastutil.objects.ObjectSet long2LongEntrySet();

    public it.unimi.dsi.fastutil.objects.ObjectSet entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongMap.long2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Long put(java.lang.Long arg0, java.lang.Long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongFunction.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Long get(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongFunction.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Long remove(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongFunction.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract it.unimi.dsi.fastutil.longs.LongSet keySet();

    public abstract it.unimi.dsi.fastutil.longs.LongCollection values();

    public abstract boolean containsKey(long arg0);

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongFunction.containsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean containsValue(long arg0);

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Long.longValue, it.unimi.dsi.fastutil.longs.Long2LongMap.containsValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getOrDefault(long arg0, long arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongMap.get, it.unimi.dsi.fastutil.longs.Long2LongMap.defaultReturnValue, it.unimi.dsi.fastutil.longs.Long2LongMap.containsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long putIfAbsent(long arg0, long arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongMap.get, it.unimi.dsi.fastutil.longs.Long2LongMap.defaultReturnValue, it.unimi.dsi.fastutil.longs.Long2LongMap.containsKey, it.unimi.dsi.fastutil.longs.Long2LongMap.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean remove(long arg0, long arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongMap.get, it.unimi.dsi.fastutil.longs.Long2LongMap.defaultReturnValue, it.unimi.dsi.fastutil.longs.Long2LongMap.containsKey, it.unimi.dsi.fastutil.longs.Long2LongMap.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongMap.get, it.unimi.dsi.fastutil.longs.Long2LongMap.defaultReturnValue, it.unimi.dsi.fastutil.longs.Long2LongMap.containsKey, it.unimi.dsi.fastutil.longs.Long2LongMap.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long replace(long arg0, long arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongMap.containsKey, it.unimi.dsi.fastutil.longs.Long2LongMap.put, it.unimi.dsi.fastutil.longs.Long2LongMap.defaultReturnValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeIfAbsent(long arg0, java.util.function.LongUnaryOperator arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2LongMap.get, it.unimi.dsi.fastutil.longs.Long2LongMap.defaultReturnValue, it.unimi.dsi.fastutil.longs.Long2LongMap.containsKey, java.util.function.LongUnaryOperator.applyAsLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeIfAbsentNullable(long arg0, java.util.function.LongFunction arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2LongMap.get, it.unimi.dsi.fastutil.longs.Long2LongMap.defaultReturnValue, it.unimi.dsi.fastutil.longs.Long2LongMap.containsKey, java.util.function.LongFunction.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeIfAbsentPartial(long arg0, it.unimi.dsi.fastutil.longs.Long2LongFunction arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2LongMap.get, it.unimi.dsi.fastutil.longs.Long2LongMap.defaultReturnValue, it.unimi.dsi.fastutil.longs.Long2LongMap.containsKey, it.unimi.dsi.fastutil.longs.Long2LongFunction.containsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeIfPresent(long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 48
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2LongMap.get, it.unimi.dsi.fastutil.longs.Long2LongMap.defaultReturnValue, it.unimi.dsi.fastutil.longs.Long2LongMap.containsKey, java.lang.Long.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long compute(long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2LongMap.get, it.unimi.dsi.fastutil.longs.Long2LongMap.defaultReturnValue, it.unimi.dsi.fastutil.longs.Long2LongMap.containsKey, java.lang.Long.valueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long merge(long arg0, long arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 51
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2LongMap.get, it.unimi.dsi.fastutil.longs.Long2LongMap.defaultReturnValue, it.unimi.dsi.fastutil.longs.Long2LongMap.containsKey, java.lang.Long.valueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Long getOrDefault(java.lang.Object arg0, java.lang.Long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.getOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Long putIfAbsent(java.lang.Long arg0, java.lang.Long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.putIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Long arg0, java.lang.Long arg1, java.lang.Long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Long replace(java.lang.Long arg0, java.lang.Long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Long computeIfAbsent(java.lang.Long arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.computeIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Long computeIfPresent(java.lang.Long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.computeIfPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Long compute(java.lang.Long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.compute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Long merge(java.lang.Long arg0, java.lang.Long arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongMap.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongMap.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongMap.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(java.lang.Object arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongMap.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongMap.compute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongMap.computeIfPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(java.lang.Object arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongMap.computeIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object replace(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object putIfAbsent(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongMap.putIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongMap.getOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
