package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/CubicApproximator.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class CubicApproximator {

    // ========== ПОЛЯ ==========
    private float accuracy;
    private float maxCubicSize;

    // ========== МЕТОДЫ ==========

    public CubicApproximator(float arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.geom.CubicApproximator.accuracy, com.sun.javafx.geom.CubicApproximator.maxCubicSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAccuracy(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.geom.CubicApproximator.accuracy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAccuracy() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.CubicApproximator.accuracy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setMaxCubicSize(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.geom.CubicApproximator.maxCubicSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getMaxCubicSize() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.CubicApproximator.maxCubicSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float approximate(java.util.List arg0, java.util.List arg1, com.sun.javafx.geom.CubicCurve2D arg2) {
        // Байткод инструкций: 71
        // Вызовы методов: com.sun.javafx.geom.CubicApproximator.getApproxError, java.util.List.add, com.sun.javafx.geom.CubicApproximator.approximate, com.sun.javafx.geom.CubicApproximator.SplitCubic и другие...
        // Доступ к полям: com.sun.javafx.geom.CubicApproximator.accuracy, com.sun.javafx.geom.CubicCurve2D.x1, com.sun.javafx.geom.CubicCurve2D.y1, com.sun.javafx.geom.CubicCurve2D.ctrlx1, com.sun.javafx.geom.CubicCurve2D.ctrly1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float approximate(java.util.List arg0, com.sun.javafx.geom.CubicCurve2D arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.ArrayList.<init>, com.sun.javafx.geom.CubicApproximator.approximate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private com.sun.javafx.geom.QuadCurve2D approximate(com.sun.javafx.geom.CubicCurve2D arg0) {
        // Байткод инструкций: 46
        // Числовые константы: 3.0, 3.0, 4.0, 3.0, 3.0 и еще 1
        // Вызовы методов: com.sun.javafx.geom.QuadCurve2D.<init>
        // Доступ к полям: com.sun.javafx.geom.CubicCurve2D.x1, com.sun.javafx.geom.CubicCurve2D.y1, com.sun.javafx.geom.CubicCurve2D.ctrlx1, com.sun.javafx.geom.CubicCurve2D.ctrlx2, com.sun.javafx.geom.CubicCurve2D.x2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float approximate(java.util.List arg0, java.util.List arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: java.util.List.get, com.sun.javafx.geom.CubicApproximator.approximate, com.sun.javafx.geom.CubicApproximator.elevate, com.sun.javafx.geom.CubicApproximator.compareCPs, java.util.List.add и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private static com.sun.javafx.geom.CubicCurve2D elevate(com.sun.javafx.geom.QuadCurve2D arg0) {
        // Байткод инструкций: 48
        // Числовые константы: 3.0, 3.0, 3.0, 3.0
        // Вызовы методов: com.sun.javafx.geom.CubicCurve2D.<init>
        // Доступ к полям: com.sun.javafx.geom.QuadCurve2D.x1, com.sun.javafx.geom.QuadCurve2D.y1, com.sun.javafx.geom.QuadCurve2D.ctrlx, com.sun.javafx.geom.QuadCurve2D.ctrly, com.sun.javafx.geom.QuadCurve2D.x2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static float compare(com.sun.javafx.geom.CubicCurve2D arg0, com.sun.javafx.geom.CubicCurve2D arg1) {
        // Байткод инструкций: 107
        // Вызовы методов: java.lang.Math.abs и другие...
        // Доступ к полям: com.sun.javafx.geom.CubicCurve2D.x1, com.sun.javafx.geom.CubicCurve2D.y1, com.sun.javafx.geom.CubicCurve2D.ctrlx1, com.sun.javafx.geom.CubicCurve2D.ctrly1, com.sun.javafx.geom.CubicCurve2D.ctrlx2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private static float getApproxError(float[] arg0) {
        // Байткод инструкций: 111
        // Числовые константы: -3.0, 3.0, 6.0, -3.0, 3.0 и еще 7
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float getApproxError(com.sun.javafx.geom.CubicCurve2D arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: com.sun.javafx.geom.CubicApproximator.getApproxError
        // Доступ к полям: com.sun.javafx.geom.CubicCurve2D.x1, com.sun.javafx.geom.CubicCurve2D.y1, com.sun.javafx.geom.CubicCurve2D.ctrlx1, com.sun.javafx.geom.CubicCurve2D.ctrly1, com.sun.javafx.geom.CubicCurve2D.ctrlx2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private static float compareCPs(com.sun.javafx.geom.CubicCurve2D arg0, com.sun.javafx.geom.CubicCurve2D arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.Math.abs и другие...
        // Доступ к полям: com.sun.javafx.geom.CubicCurve2D.ctrlx1, com.sun.javafx.geom.CubicCurve2D.ctrly1, com.sun.javafx.geom.CubicCurve2D.ctrlx2, com.sun.javafx.geom.CubicCurve2D.ctrly2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private void ProcessMonotonicCubic(java.util.List arg0, float[] arg1) {
        // Байткод инструкций: 303
        // Вызовы методов: com.sun.javafx.geom.CubicApproximator.getApproxError, com.sun.javafx.geom.CubicApproximator.ProcessMonotonicCubic, com.sun.javafx.geom.CubicCurve2D.<init>, java.util.List.add и другие...
        // Доступ к полям: com.sun.javafx.geom.CubicApproximator.maxCubicSize, com.sun.javafx.geom.CubicApproximator.accuracy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void SplitCubic(java.util.List arg0, float[] arg1) {
        // Байткод инструкций: 336
        // Числовые константы: 3.0, 3.0, 3.0, 3.0
        // Вызовы методов: com.sun.javafx.geom.QuadCurve2D.solveQuadratic, java.util.Arrays.sort, com.sun.javafx.geom.CubicApproximator.ProcessFirstMonotonicPartOfCubic, com.sun.javafx.geom.CubicApproximator.ProcessMonotonicCubic и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ProcessFirstMonotonicPartOfCubic(java.util.List arg0, float[] arg1, float arg2) {
        // Байткод инструкций: 204
        // Вызовы методов: com.sun.javafx.geom.CubicApproximator.ProcessMonotonicCubic и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
