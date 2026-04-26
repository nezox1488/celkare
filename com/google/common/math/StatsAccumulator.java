package com.google.common.math;

// Декомпилировано с демаппингом из: com/google/common/math/StatsAccumulator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class StatsAccumulator {

    // ========== ПОЛЯ ==========
    private long count;
    private double mean;
    private double sumOfSquaresOfDeltas;
    private double min;
    private double max;

    // ========== МЕТОДЫ ==========

    public StatsAccumulator() {
        // Байткод инструкций: 18
        // Числовые константы: NaN, NaN
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.math.StatsAccumulator.count, com.google.common.math.StatsAccumulator.mean, com.google.common.math.StatsAccumulator.sumOfSquaresOfDeltas, com.google.common.math.StatsAccumulator.min, com.google.common.math.StatsAccumulator.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(double arg0) {
        // Байткод инструкций: 90
        // Числовые константы: NaN, NaN
        // Вызовы методов: com.google.common.primitives.Doubles.isFinite, com.google.common.math.StatsAccumulator.calculateNewMeanNonFinite, java.lang.Math.min, java.lang.Math.max и другие...
        // Доступ к полям: com.google.common.math.StatsAccumulator.count, com.google.common.math.StatsAccumulator.mean, com.google.common.math.StatsAccumulator.min, com.google.common.math.StatsAccumulator.max, com.google.common.math.StatsAccumulator.sumOfSquaresOfDeltas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Number.doubleValue, com.google.common.math.StatsAccumulator.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addAll(java.util.Iterator arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Number.doubleValue, com.google.common.math.StatsAccumulator.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addAll(double[] arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.math.StatsAccumulator.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addAll(int[] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.math.StatsAccumulator.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addAll(long[] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.math.StatsAccumulator.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addAll(com.google.common.math.Stats arg0) {
        // Байткод инструкций: 117
        // Числовые константы: NaN
        // Вызовы методов: com.google.common.math.Stats.count, com.google.common.math.Stats.mean, com.google.common.math.Stats.sumOfSquaresOfDeltas, com.google.common.math.Stats.min, com.google.common.math.Stats.max и другие...
        // Доступ к полям: com.google.common.math.StatsAccumulator.count, com.google.common.math.StatsAccumulator.mean, com.google.common.math.StatsAccumulator.sumOfSquaresOfDeltas, com.google.common.math.StatsAccumulator.min, com.google.common.math.StatsAccumulator.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.math.Stats snapshot() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.math.Stats.<init>
        // Доступ к полям: com.google.common.math.StatsAccumulator.count, com.google.common.math.StatsAccumulator.mean, com.google.common.math.StatsAccumulator.sumOfSquaresOfDeltas, com.google.common.math.StatsAccumulator.min, com.google.common.math.StatsAccumulator.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long count() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.math.StatsAccumulator.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public double mean() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.math.StatsAccumulator.count, com.google.common.math.StatsAccumulator.mean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double sum() {
        // Байткод инструкций: 7
        // Доступ к полям: com.google.common.math.StatsAccumulator.mean, com.google.common.math.StatsAccumulator.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double populationVariance() {
        // Байткод инструкций: 34
        // Числовые константы: NaN
        // Вызовы методов: com.google.common.base.Preconditions.checkState, java.lang.Double.isNaN, com.google.common.math.DoubleUtils.ensureNonNegative
        // Доступ к полям: com.google.common.math.StatsAccumulator.count, com.google.common.math.StatsAccumulator.sumOfSquaresOfDeltas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double populationStandardDeviation() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.math.StatsAccumulator.populationVariance, java.lang.Math.sqrt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double sampleVariance() {
        // Байткод инструкций: 28
        // Числовые константы: NaN
        // Вызовы методов: com.google.common.base.Preconditions.checkState, java.lang.Double.isNaN, com.google.common.math.DoubleUtils.ensureNonNegative
        // Доступ к полям: com.google.common.math.StatsAccumulator.count, com.google.common.math.StatsAccumulator.sumOfSquaresOfDeltas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double sampleStandardDeviation() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.math.StatsAccumulator.sampleVariance, java.lang.Math.sqrt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double min() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.math.StatsAccumulator.count, com.google.common.math.StatsAccumulator.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double max() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.math.StatsAccumulator.count, com.google.common.math.StatsAccumulator.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double sumOfSquaresOfDeltas() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.math.StatsAccumulator.sumOfSquaresOfDeltas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static double calculateNewMeanNonFinite(double arg0, double arg1) {
        // Байткод инструкций: 19
        // Числовые константы: NaN
        // Вызовы методов: com.google.common.primitives.Doubles.isFinite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
