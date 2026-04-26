package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AtomicLongMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class AtomicLongMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.ConcurrentHashMap map;
    private transient java.util.Map asMap;

    // ========== МЕТОДЫ ==========

    private AtomicLongMap(java.util.concurrent.ConcurrentHashMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.util.concurrent.AtomicLongMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.util.concurrent.AtomicLongMap create() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.<init>, com.google.common.util.concurrent.AtomicLongMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.AtomicLongMap create(java.util.Map arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.util.concurrent.AtomicLongMap.create, com.google.common.util.concurrent.AtomicLongMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long get(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Long.valueOf, java.util.concurrent.ConcurrentHashMap.getOrDefault, java.lang.Long.longValue
        // Доступ к полям: com.google.common.util.concurrent.AtomicLongMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long incrementAndGet(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.AtomicLongMap.addAndGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long decrementAndGet(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Числовые константы: -1
        // Вызовы методов: com.google.common.util.concurrent.AtomicLongMap.addAndGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long addAndGet(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.AtomicLongMap.accumulateAndGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getAndIncrement(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.AtomicLongMap.getAndAdd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getAndDecrement(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Числовые константы: -1
        // Вызовы методов: com.google.common.util.concurrent.AtomicLongMap.getAndAdd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getAndAdd(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.AtomicLongMap.getAndAccumulate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long updateAndGet(java.lang.Object arg0, java.util.function.LongUnaryOperator arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.concurrent.ConcurrentHashMap.compute, java.lang.Long.longValue
        // Доступ к полям: com.google.common.util.concurrent.AtomicLongMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getAndUpdate(java.lang.Object arg0, java.util.function.LongUnaryOperator arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.concurrent.atomic.AtomicLong.<init>, java.util.concurrent.ConcurrentHashMap.compute, java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: com.google.common.util.concurrent.AtomicLongMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long accumulateAndGet(java.lang.Object arg0, long arg1, java.util.function.LongBinaryOperator arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.AtomicLongMap.updateAndGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getAndAccumulate(java.lang.Object arg0, long arg1, java.util.function.LongBinaryOperator arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.AtomicLongMap.getAndUpdate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long put(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.AtomicLongMap.getAndUpdate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.forEach
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long remove(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.remove, java.lang.Long.longValue
        // Доступ к полям: com.google.common.util.concurrent.AtomicLongMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean removeIfZero(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.AtomicLongMap.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void removeAllZeros() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.values, java.util.Collection.removeIf
        // Доступ к полям: com.google.common.util.concurrent.AtomicLongMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long sum() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.values, java.util.Collection.stream, java.util.stream.Stream.mapToLong, java.util.stream.LongStream.sum
        // Доступ к полям: com.google.common.util.concurrent.AtomicLongMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.util.Map asMap() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.util.concurrent.AtomicLongMap.createAsMap
        // Доступ к полям: com.google.common.util.concurrent.AtomicLongMap.asMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map createAsMap() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableMap
        // Доступ к полям: com.google.common.util.concurrent.AtomicLongMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.containsKey
        // Доступ к полям: com.google.common.util.concurrent.AtomicLongMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.size
        // Доступ к полям: com.google.common.util.concurrent.AtomicLongMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.isEmpty
        // Доступ к полям: com.google.common.util.concurrent.AtomicLongMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.clear
        // Доступ к полям: com.google.common.util.concurrent.AtomicLongMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.toString
        // Доступ к полям: com.google.common.util.concurrent.AtomicLongMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    long putIfAbsent(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.<init>, java.util.concurrent.ConcurrentHashMap.compute, java.util.concurrent.atomic.AtomicBoolean.get, java.lang.Long.longValue
        // Доступ к полям: com.google.common.util.concurrent.AtomicLongMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    boolean replace(java.lang.Object arg0, long arg1, long arg2) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.util.concurrent.AtomicLongMap.putIfAbsent, java.lang.Long.valueOf, java.util.concurrent.ConcurrentHashMap.replace
        // Доступ к полям: com.google.common.util.concurrent.AtomicLongMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean remove(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Long.valueOf, java.util.concurrent.ConcurrentHashMap.remove
        // Доступ к полям: com.google.common.util.concurrent.AtomicLongMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.Long lambda$putIfAbsent$6(java.util.concurrent.atomic.AtomicBoolean arg0, long arg1, java.lang.Object arg2, java.lang.Long arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Long.longValue, java.util.concurrent.atomic.AtomicBoolean.set, java.lang.Long.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$removeAllZeros$5(java.lang.Long arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Long.longValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static long lambda$put$4(long arg0, long arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long lambda$getAndAccumulate$3(java.util.function.LongBinaryOperator arg0, long arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.function.LongBinaryOperator.applyAsLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long lambda$accumulateAndGet$2(java.util.function.LongBinaryOperator arg0, long arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.function.LongBinaryOperator.applyAsLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static java.lang.Long lambda$getAndUpdate$1(java.util.concurrent.atomic.AtomicLong arg0, java.util.function.LongUnaryOperator arg1, java.lang.Object arg2, java.lang.Long arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Long.longValue, java.util.concurrent.atomic.AtomicLong.set, java.util.function.LongUnaryOperator.applyAsLong, java.lang.Long.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Long lambda$updateAndGet$0(java.util.function.LongUnaryOperator arg0, java.lang.Object arg1, java.lang.Long arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Long.longValue, java.util.function.LongUnaryOperator.applyAsLong, java.lang.Long.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
