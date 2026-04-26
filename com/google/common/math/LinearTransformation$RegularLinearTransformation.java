package com.google.common.math;

// Декомпилировано с демаппингом из: com/google/common/math/LinearTransformation$RegularLinearTransformation.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class LinearTransformation$RegularLinearTransformation extends com.google.common.math.LinearTransformation {

    // ========== ПОЛЯ ==========
    final double slope;
    final double yIntercept;
    com.google.common.math.LinearTransformation inverse;

    // ========== МЕТОДЫ ==========

    LinearTransformation$RegularLinearTransformation(double arg0, double arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.math.LinearTransformation.<init>
        // Доступ к полям: com.google.common.math.LinearTransformation$RegularLinearTransformation.slope, com.google.common.math.LinearTransformation$RegularLinearTransformation.yIntercept, com.google.common.math.LinearTransformation$RegularLinearTransformation.inverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    LinearTransformation$RegularLinearTransformation(double arg0, double arg1, com.google.common.math.LinearTransformation arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.math.LinearTransformation.<init>
        // Доступ к полям: com.google.common.math.LinearTransformation$RegularLinearTransformation.slope, com.google.common.math.LinearTransformation$RegularLinearTransformation.yIntercept, com.google.common.math.LinearTransformation$RegularLinearTransformation.inverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isVertical() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isHorizontal() {
        // Байткод инструкций: 11
        // Доступ к полям: com.google.common.math.LinearTransformation$RegularLinearTransformation.slope
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double slope() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.math.LinearTransformation$RegularLinearTransformation.slope
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double transform(double arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.google.common.math.LinearTransformation$RegularLinearTransformation.slope, com.google.common.math.LinearTransformation$RegularLinearTransformation.yIntercept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public com.google.common.math.LinearTransformation inverse() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.math.LinearTransformation$RegularLinearTransformation.createInverse
        // Доступ к полям: com.google.common.math.LinearTransformation$RegularLinearTransformation.inverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "y = %g * x + %g"
        // Вызовы методов: java.lang.Double.valueOf, java.lang.String.format
        // Доступ к полям: com.google.common.math.LinearTransformation$RegularLinearTransformation.slope, com.google.common.math.LinearTransformation$RegularLinearTransformation.yIntercept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.math.LinearTransformation createInverse() {
        // Байткод инструкций: 29
        // Числовые константы: -1.0
        // Вызовы методов: com.google.common.math.LinearTransformation$RegularLinearTransformation.<init>, com.google.common.math.LinearTransformation$VerticalLinearTransformation.<init>
        // Доступ к полям: com.google.common.math.LinearTransformation$RegularLinearTransformation.slope, com.google.common.math.LinearTransformation$RegularLinearTransformation.yIntercept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
