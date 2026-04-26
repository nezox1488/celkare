package javafx.print;

// Декомпилировано с демаппингом из: javafx/print/PageLayout.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class PageLayout {

    // ========== ПОЛЯ ==========
    private javafx.print.PageOrientation orient;
    private javafx.print.Paper paper;
    private double lMargin;
    private double rMargin;
    private double tMargin;
    private double bMargin;

    // ========== МЕТОДЫ ==========

    PageLayout(javafx.print.Paper arg0, javafx.print.PageOrientation arg1) {
        // Байткод инструкций: 9
        // Числовые константы: 56.0, 56.0, 56.0, 56.0
        // Вызовы методов: javafx.print.PageLayout.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    PageLayout(javafx.print.Paper arg0, javafx.print.PageOrientation arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 97
        // Строковые константы: "Illegal parameters", "Bad margins", "Bad margins"
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>, javafx.print.Paper.getWidth, javafx.print.Paper.getHeight и другие...
        // Доступ к полям: javafx.print.PageOrientation.PORTRAIT, javafx.print.PageOrientation.REVERSE_PORTRAIT, javafx.print.PageLayout.paper, javafx.print.PageLayout.orient, javafx.print.PageLayout.lMargin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.print.PageOrientation getPageOrientation() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.print.PageLayout.orient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.print.Paper getPaper() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.print.PageLayout.paper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getPrintableWidth() {
        // Байткод инструкций: 39
        // Вызовы методов: javafx.print.Paper.getWidth, javafx.print.Paper.getHeight
        // Доступ к полям: javafx.print.PageLayout.orient, javafx.print.PageOrientation.PORTRAIT, javafx.print.PageOrientation.REVERSE_PORTRAIT, javafx.print.PageLayout.paper, javafx.print.PageLayout.lMargin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getPrintableHeight() {
        // Байткод инструкций: 39
        // Вызовы методов: javafx.print.Paper.getHeight, javafx.print.Paper.getWidth
        // Доступ к полям: javafx.print.PageLayout.orient, javafx.print.PageOrientation.PORTRAIT, javafx.print.PageOrientation.REVERSE_PORTRAIT, javafx.print.PageLayout.paper, javafx.print.PageLayout.tMargin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getLeftMargin() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.print.PageLayout.lMargin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getRightMargin() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.print.PageLayout.rMargin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getTopMargin() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.print.PageLayout.tMargin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getBottomMargin() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.print.PageLayout.bMargin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: javafx.print.Paper.equals, javafx.print.PageOrientation.equals и другие...
        // Доступ к полям: javafx.print.PageLayout.paper, javafx.print.PageLayout.orient, javafx.print.PageLayout.tMargin, javafx.print.PageLayout.bMargin, javafx.print.PageLayout.rMargin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.print.Paper.hashCode, javafx.print.PageOrientation.hashCode
        // Доступ к полям: javafx.print.PageLayout.paper, javafx.print.PageLayout.orient, javafx.print.PageLayout.tMargin, javafx.print.PageLayout.bMargin, javafx.print.PageLayout.lMargin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 14
        // Доступ к полям: javafx.print.PageLayout.paper, javafx.print.PageLayout.orient, javafx.print.PageLayout.lMargin, javafx.print.PageLayout.rMargin, javafx.print.PageLayout.tMargin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
