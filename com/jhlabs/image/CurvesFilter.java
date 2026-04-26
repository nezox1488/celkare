package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/CurvesFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CurvesFilter extends com.jhlabs.image.TransferFilter {

    // ========== ПОЛЯ ==========
    private com.jhlabs.image.Curve[] curves;

    // ========== МЕТОДЫ ==========

    public CurvesFilter() {
        // Байткод инструкций: 32
        // Вызовы методов: com.jhlabs.image.TransferFilter.<init>, com.jhlabs.image.Curve.<init>
        // Доступ к полям: com.jhlabs.image.CurvesFilter.curves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void initialize() {
        // Байткод инструкций: 46
        // Вызовы методов: com.jhlabs.image.Curve.makeTable
        // Доступ к полям: com.jhlabs.image.CurvesFilter.initialized, com.jhlabs.image.CurvesFilter.curves, com.jhlabs.image.CurvesFilter.bTable, com.jhlabs.image.CurvesFilter.gTable, com.jhlabs.image.CurvesFilter.rTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCurve(com.jhlabs.image.Curve arg0) {
        // Байткод инструкций: 12
        // Доступ к полям: com.jhlabs.image.CurvesFilter.curves, com.jhlabs.image.CurvesFilter.initialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCurves(com.jhlabs.image.Curve[] arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "Curves must be length 1 or 3"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.jhlabs.image.CurvesFilter.curves, com.jhlabs.image.CurvesFilter.initialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.jhlabs.image.Curve[] getCurves() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CurvesFilter.curves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Colors/Curves..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
