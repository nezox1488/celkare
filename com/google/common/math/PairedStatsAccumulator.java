package com.google.common.math;

// Декомпилировано с демаппингом из: com/google/common/math/PairedStatsAccumulator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class PairedStatsAccumulator {

    // ========== ПОЛЯ ==========
    private final com.google.common.math.StatsAccumulator xStats;
    private final com.google.common.math.StatsAccumulator yStats;
    private double sumOfProductsOfDeltas;

    // ========== МЕТОДЫ ==========

    public PairedStatsAccumulator() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, com.google.common.math.StatsAccumulator.<init>
        // Доступ к полям: com.google.common.math.PairedStatsAccumulator.xStats, com.google.common.math.PairedStatsAccumulator.yStats, com.google.common.math.PairedStatsAccumulator.sumOfProductsOfDeltas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(double arg0, double arg1) {
        // Байткод инструкций: 43
        // Числовые константы: NaN
        // Вызовы методов: com.google.common.math.StatsAccumulator.add, com.google.common.primitives.Doubles.isFinite, com.google.common.math.StatsAccumulator.count, com.google.common.math.StatsAccumulator.mean
        // Доступ к полям: com.google.common.math.PairedStatsAccumulator.xStats, com.google.common.math.PairedStatsAccumulator.sumOfProductsOfDeltas, com.google.common.math.PairedStatsAccumulator.yStats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addAll(com.google.common.math.PairedStats arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: com.google.common.math.PairedStats.count, com.google.common.math.PairedStats.xStats, com.google.common.math.StatsAccumulator.addAll, com.google.common.math.StatsAccumulator.count, com.google.common.math.PairedStats.sumOfProductsOfDeltas и другие...
        // Доступ к полям: com.google.common.math.PairedStatsAccumulator.xStats, com.google.common.math.PairedStatsAccumulator.yStats, com.google.common.math.PairedStatsAccumulator.sumOfProductsOfDeltas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.math.PairedStats snapshot() {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.math.StatsAccumulator.snapshot, com.google.common.math.PairedStats.<init>
        // Доступ к полям: com.google.common.math.PairedStatsAccumulator.xStats, com.google.common.math.PairedStatsAccumulator.yStats, com.google.common.math.PairedStatsAccumulator.sumOfProductsOfDeltas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long count() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.math.StatsAccumulator.count
        // Доступ к полям: com.google.common.math.PairedStatsAccumulator.xStats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.google.common.math.Stats xStats() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.math.StatsAccumulator.snapshot
        // Доступ к полям: com.google.common.math.PairedStatsAccumulator.xStats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.math.Stats yStats() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.math.StatsAccumulator.snapshot
        // Доступ к полям: com.google.common.math.PairedStatsAccumulator.yStats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double populationCovariance() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.math.PairedStatsAccumulator.count, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.math.PairedStatsAccumulator.sumOfProductsOfDeltas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double sampleCovariance() {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.math.PairedStatsAccumulator.count, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.math.PairedStatsAccumulator.sumOfProductsOfDeltas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double pearsonsCorrelationCoefficient() {
        // Байткод инструкций: 59
        // Числовые константы: NaN
        // Вызовы методов: com.google.common.math.PairedStatsAccumulator.count, com.google.common.base.Preconditions.checkState, java.lang.Double.isNaN, com.google.common.math.StatsAccumulator.sumOfSquaresOfDeltas, com.google.common.math.PairedStatsAccumulator.ensurePositive и другие...
        // Доступ к полям: com.google.common.math.PairedStatsAccumulator.sumOfProductsOfDeltas, com.google.common.math.PairedStatsAccumulator.xStats, com.google.common.math.PairedStatsAccumulator.yStats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final com.google.common.math.LinearTransformation leastSquaresFit() {
        // Байткод инструкций: 69
        // Вызовы методов: com.google.common.math.PairedStatsAccumulator.count, com.google.common.base.Preconditions.checkState, java.lang.Double.isNaN, com.google.common.math.LinearTransformation.forNaN, com.google.common.math.StatsAccumulator.sumOfSquaresOfDeltas и другие...
        // Доступ к полям: com.google.common.math.PairedStatsAccumulator.sumOfProductsOfDeltas, com.google.common.math.PairedStatsAccumulator.xStats, com.google.common.math.PairedStatsAccumulator.yStats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private double ensurePositive(double arg0) {
        // Байткод инструкций: 9
        // Числовые константы: 4.9E-324
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double ensureInUnitRange(double arg0) {
        // Байткод инструкций: 16
        // Числовые константы: -1.0, -1.0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
