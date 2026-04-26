package com.google.common.math;

// Декомпилировано с демаппингом из: com/google/common/math/Stats.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Stats implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final long count;
    private final double mean;
    private final double sumOfSquaresOfDeltas;
    private final double min;
    private final double max;
    static final int BYTES = 40;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    Stats(long arg0, double arg1, double arg2, double arg3, double arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.math.Stats.count, com.google.common.math.Stats.mean, com.google.common.math.Stats.sumOfSquaresOfDeltas, com.google.common.math.Stats.min, com.google.common.math.Stats.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.math.Stats method7(java.lang.Iterable arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.math.StatsAccumulator.<init>, com.google.common.math.StatsAccumulator.addAll, com.google.common.math.StatsAccumulator.snapshot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.math.Stats method7(java.util.Iterator arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.math.StatsAccumulator.<init>, com.google.common.math.StatsAccumulator.addAll, com.google.common.math.StatsAccumulator.snapshot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.math.Stats method7(double[] arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.math.StatsAccumulator.<init>, com.google.common.math.StatsAccumulator.addAll, com.google.common.math.StatsAccumulator.snapshot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.math.Stats method7(int[] arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.math.StatsAccumulator.<init>, com.google.common.math.StatsAccumulator.addAll, com.google.common.math.StatsAccumulator.snapshot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.math.Stats method7(long[] arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.math.StatsAccumulator.<init>, com.google.common.math.StatsAccumulator.addAll, com.google.common.math.StatsAccumulator.snapshot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long count() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.math.Stats.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public double mean() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.math.Stats.count, com.google.common.math.Stats.mean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double sum() {
        // Байткод инструкций: 7
        // Доступ к полям: com.google.common.math.Stats.mean, com.google.common.math.Stats.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double populationVariance() {
        // Байткод инструкций: 34
        // Числовые константы: NaN
        // Вызовы методов: com.google.common.base.Preconditions.checkState, java.lang.Double.isNaN, com.google.common.math.DoubleUtils.ensureNonNegative, com.google.common.math.Stats.count
        // Доступ к полям: com.google.common.math.Stats.count, com.google.common.math.Stats.sumOfSquaresOfDeltas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double populationStandardDeviation() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.math.Stats.populationVariance, java.lang.Math.sqrt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double sampleVariance() {
        // Байткод инструкций: 28
        // Числовые константы: NaN
        // Вызовы методов: com.google.common.base.Preconditions.checkState, java.lang.Double.isNaN, com.google.common.math.DoubleUtils.ensureNonNegative
        // Доступ к полям: com.google.common.math.Stats.count, com.google.common.math.Stats.sumOfSquaresOfDeltas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double sampleStandardDeviation() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.math.Stats.sampleVariance, java.lang.Math.sqrt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double min() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.math.Stats.count, com.google.common.math.Stats.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double max() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.math.Stats.count, com.google.common.math.Stats.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: java.lang.Object.getClass, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: com.google.common.math.Stats.count, com.google.common.math.Stats.mean, com.google.common.math.Stats.sumOfSquaresOfDeltas, com.google.common.math.Stats.min, com.google.common.math.Stats.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.Long.valueOf, java.lang.Double.valueOf, com.google.common.base.Objects.hashCode
        // Доступ к полям: com.google.common.math.Stats.count, com.google.common.math.Stats.mean, com.google.common.math.Stats.sumOfSquaresOfDeltas, com.google.common.math.Stats.min, com.google.common.math.Stats.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 38
        // Строковые константы: "count", "mean", "populationStandardDeviation" и еще 3
        // Вызовы методов: com.google.common.math.Stats.count, com.google.common.base.MoreObjects.toStringHelper, com.google.common.base.MoreObjects$ToStringHelper.add, com.google.common.math.Stats.populationStandardDeviation, com.google.common.base.MoreObjects$ToStringHelper.toString
        // Доступ к полям: com.google.common.math.Stats.count, com.google.common.math.Stats.mean, com.google.common.math.Stats.min, com.google.common.math.Stats.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    double sumOfSquaresOfDeltas() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.math.Stats.sumOfSquaresOfDeltas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static double meanOf(java.lang.Iterable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Iterable.iterator, com.google.common.math.Stats.meanOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static double meanOf(java.util.Iterator arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: java.util.Iterator.hasNext, com.google.common.base.Preconditions.checkArgument, java.util.Iterator.next, java.lang.Number.doubleValue, com.google.common.primitives.Doubles.isFinite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static double meanOf(double[] arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.primitives.Doubles.isFinite, com.google.common.math.StatsAccumulator.calculateNewMeanNonFinite и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static double meanOf(int[] arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.primitives.Doubles.isFinite, com.google.common.math.StatsAccumulator.calculateNewMeanNonFinite и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static double meanOf(long[] arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.primitives.Doubles.isFinite, com.google.common.math.StatsAccumulator.calculateNewMeanNonFinite и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public byte[] toByteArray() {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.ByteBuffer.allocate, java.nio.ByteBuffer.order, com.google.common.math.Stats.writeTo, java.nio.ByteBuffer.array
        // Доступ к полям: java.nio.ByteOrder.LITTLE_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void writeTo(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 35
        // Строковые константы: "Expected at least Stats.BYTES ..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.nio.ByteBuffer.remaining, com.google.common.base.Preconditions.checkArgument, java.nio.ByteBuffer.putLong, java.nio.ByteBuffer.putDouble
        // Доступ к полям: com.google.common.math.Stats.count, com.google.common.math.Stats.mean, com.google.common.math.Stats.sumOfSquaresOfDeltas, com.google.common.math.Stats.min, com.google.common.math.Stats.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.math.Stats fromByteArray(byte[] arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "Expected Stats.BYTES = %s rema..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument, java.nio.ByteBuffer.wrap, java.nio.ByteBuffer.order, com.google.common.math.Stats.readFrom
        // Доступ к полям: java.nio.ByteOrder.LITTLE_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.math.Stats readFrom(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "Expected at least Stats.BYTES ..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.nio.ByteBuffer.remaining, com.google.common.base.Preconditions.checkArgument, java.nio.ByteBuffer.getLong, java.nio.ByteBuffer.getDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
