package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/HLineTo.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class HLineTo extends javafx.scene.shape.PathElement {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.DoubleProperty x;

    // ========== МЕТОДЫ ==========

    public HLineTo() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.shape.PathElement.<init>, javafx.scene.shape.HLineTo$2.<init>, com.sun.javafx.scene.shape.HLineToHelper.initHelper
        // Доступ к полям: javafx.scene.shape.HLineTo.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HLineTo(double arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.shape.PathElement.<init>, javafx.scene.shape.HLineTo$2.<init>, javafx.scene.shape.HLineTo.setX, com.sun.javafx.scene.shape.HLineToHelper.initHelper
        // Доступ к полям: javafx.scene.shape.HLineTo.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setX(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.shape.HLineTo.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getX() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.HLineTo.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty xProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.shape.HLineTo.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void addTo(com.sun.javafx.sg.prism.NGPath arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.scene.shape.HLineTo.isAbsolute, javafx.scene.shape.HLineTo.getX, com.sun.javafx.sg.prism.NGPath.getCurrentY, com.sun.javafx.sg.prism.NGPath.addLineTo, com.sun.javafx.sg.prism.NGPath.getCurrentX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doAddTo(com.sun.javafx.geom.Path2D arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.scene.shape.HLineTo.isAbsolute, javafx.scene.shape.HLineTo.getX, com.sun.javafx.geom.Path2D.getCurrentY, com.sun.javafx.geom.Path2D.lineTo, com.sun.javafx.geom.Path2D.getCurrentX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "HLineTo[", "x=", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, javafx.scene.shape.HLineTo.getX, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
