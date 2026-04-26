package com.google.common.math;

// Декомпилировано с демаппингом из: com/google/common/math/LinearTransformation.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class LinearTransformation {

    // ========== МЕТОДЫ ==========

    public LinearTransformation() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.math.LinearTransformation$LinearTransformationBuilder mapping(double arg0, double arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.math.DoubleUtils.isFinite, com.google.common.base.Preconditions.checkArgument, com.google.common.math.LinearTransformation$LinearTransformationBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.math.LinearTransformation vertical(double arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.math.DoubleUtils.isFinite, com.google.common.base.Preconditions.checkArgument, com.google.common.math.LinearTransformation$VerticalLinearTransformation.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.math.LinearTransformation horizontal(double arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.math.DoubleUtils.isFinite, com.google.common.base.Preconditions.checkArgument, com.google.common.math.LinearTransformation$RegularLinearTransformation.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.math.LinearTransformation forNaN() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.math.LinearTransformation$NaNLinearTransformation.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract boolean isVertical();

    public abstract boolean isHorizontal();

    public abstract double slope();

    public abstract double transform(double arg0);

    public abstract com.google.common.math.LinearTransformation inverse();

}
