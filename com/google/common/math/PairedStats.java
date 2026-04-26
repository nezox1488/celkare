package com.google.common.math;

// Декомпилировано с демаппингом из: com/google/common/math/PairedStats.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class PairedStats implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final com.google.common.math.Stats xStats;
    private final com.google.common.math.Stats yStats;
    private final double sumOfProductsOfDeltas;
    private static final int BYTES = 88;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    PairedStats(com.google.common.math.Stats arg0, com.google.common.math.Stats arg1, double arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.math.PairedStats.xStats, com.google.common.math.PairedStats.yStats, com.google.common.math.PairedStats.sumOfProductsOfDeltas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long count() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.math.Stats.count
        // Доступ к полям: com.google.common.math.PairedStats.xStats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.google.common.math.Stats xStats() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.math.PairedStats.xStats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.math.Stats yStats() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.math.PairedStats.yStats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double populationCovariance() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.math.PairedStats.count, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.math.PairedStats.sumOfProductsOfDeltas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double sampleCovariance() {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.math.PairedStats.count, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.math.PairedStats.sumOfProductsOfDeltas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double pearsonsCorrelationCoefficient() {
        // Байткод инструкций: 58
        // Числовые константы: NaN
        // Вызовы методов: com.google.common.math.PairedStats.count, com.google.common.base.Preconditions.checkState, java.lang.Double.isNaN, com.google.common.math.PairedStats.xStats, com.google.common.math.Stats.sumOfSquaresOfDeltas и другие...
        // Доступ к полям: com.google.common.math.PairedStats.sumOfProductsOfDeltas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public com.google.common.math.LinearTransformation leastSquaresFit() {
        // Байткод инструкций: 69
        // Вызовы методов: com.google.common.math.PairedStats.count, com.google.common.base.Preconditions.checkState, java.lang.Double.isNaN, com.google.common.math.LinearTransformation.forNaN, com.google.common.math.Stats.sumOfSquaresOfDeltas и другие...
        // Доступ к полям: com.google.common.math.PairedStats.sumOfProductsOfDeltas, com.google.common.math.PairedStats.xStats, com.google.common.math.PairedStats.yStats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.Object.getClass, com.google.common.math.Stats.equals, java.lang.Double.doubleToLongBits
        // Доступ к полям: com.google.common.math.PairedStats.xStats, com.google.common.math.PairedStats.yStats, com.google.common.math.PairedStats.sumOfProductsOfDeltas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Double.valueOf, com.google.common.base.Objects.hashCode
        // Доступ к полям: com.google.common.math.PairedStats.xStats, com.google.common.math.PairedStats.yStats, com.google.common.math.PairedStats.sumOfProductsOfDeltas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 34
        // Строковые константы: "xStats", "yStats", "populationCovariance" и еще 2
        // Вызовы методов: com.google.common.math.PairedStats.count, com.google.common.base.MoreObjects.toStringHelper, com.google.common.base.MoreObjects$ToStringHelper.add, com.google.common.math.PairedStats.populationCovariance, com.google.common.base.MoreObjects$ToStringHelper.toString
        // Доступ к полям: com.google.common.math.PairedStats.xStats, com.google.common.math.PairedStats.yStats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    double sumOfProductsOfDeltas() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.math.PairedStats.sumOfProductsOfDeltas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double ensurePositive(double arg0) {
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

    public byte[] toByteArray() {
        // Байткод инструкций: 21
        // Вызовы методов: java.nio.ByteBuffer.allocate, java.nio.ByteBuffer.order, com.google.common.math.Stats.writeTo, java.nio.ByteBuffer.putDouble, java.nio.ByteBuffer.array
        // Доступ к полям: java.nio.ByteOrder.LITTLE_ENDIAN, com.google.common.math.PairedStats.xStats, com.google.common.math.PairedStats.yStats, com.google.common.math.PairedStats.sumOfProductsOfDeltas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.math.PairedStats fromByteArray(byte[] arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "Expected PairedStats.BYTES = %..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument, java.nio.ByteBuffer.wrap, java.nio.ByteBuffer.order, com.google.common.math.Stats.readFrom
        // Доступ к полям: java.nio.ByteOrder.LITTLE_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
