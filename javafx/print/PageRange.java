package javafx.print;

// Декомпилировано с демаппингом из: javafx/print/PageRange.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class PageRange {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.ReadOnlyIntegerWrapper startPage;
    private javafx.beans.property.ReadOnlyIntegerWrapper endPage;

    // ========== МЕТОДЫ ==========

    public PageRange(int arg0, int arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>, javafx.print.PageRange.startPageImplProperty, javafx.beans.property.ReadOnlyIntegerWrapper.set, javafx.print.PageRange.endPageImplProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.beans.property.ReadOnlyIntegerWrapper startPageImplProperty() {
        // Байткод инструкций: 16
        // Строковые константы: "startPage"
        // Вызовы методов: javafx.print.PageRange$1.<init>
        // Доступ к полям: javafx.print.PageRange.startPage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.beans.property.ReadOnlyIntegerProperty startPageProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.print.PageRange.startPageImplProperty, javafx.beans.property.ReadOnlyIntegerWrapper.getReadOnlyProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getStartPage() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.print.PageRange.startPageProperty, javafx.beans.property.ReadOnlyIntegerProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private javafx.beans.property.ReadOnlyIntegerWrapper endPageImplProperty() {
        // Байткод инструкций: 16
        // Строковые константы: "endPage"
        // Вызовы методов: javafx.print.PageRange$2.<init>
        // Доступ к полям: javafx.print.PageRange.endPage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.beans.property.ReadOnlyIntegerProperty endPageProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.print.PageRange.endPageImplProperty, javafx.beans.property.ReadOnlyIntegerWrapper.getReadOnlyProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getEndPage() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.print.PageRange.endPageProperty, javafx.beans.property.ReadOnlyIntegerProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
