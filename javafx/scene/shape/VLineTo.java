package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/VLineTo.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class VLineTo extends javafx.scene.shape.PathElement {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.DoubleProperty y;

    // ========== МЕТОДЫ ==========

    public VLineTo() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.shape.PathElement.<init>, javafx.scene.shape.VLineTo$2.<init>, com.sun.javafx.scene.shape.VLineToHelper.initHelper
        // Доступ к полям: javafx.scene.shape.VLineTo.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public VLineTo(double arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.shape.PathElement.<init>, javafx.scene.shape.VLineTo$2.<init>, javafx.scene.shape.VLineTo.setY, com.sun.javafx.scene.shape.VLineToHelper.initHelper
        // Доступ к полям: javafx.scene.shape.VLineTo.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setY(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.shape.VLineTo.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getY() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.VLineTo.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty yProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.shape.VLineTo.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void addTo(com.sun.javafx.sg.prism.NGPath arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.scene.shape.VLineTo.isAbsolute, com.sun.javafx.sg.prism.NGPath.getCurrentX, javafx.scene.shape.VLineTo.getY, com.sun.javafx.sg.prism.NGPath.addLineTo, com.sun.javafx.sg.prism.NGPath.getCurrentY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doAddTo(com.sun.javafx.geom.Path2D arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.scene.shape.VLineTo.isAbsolute, com.sun.javafx.geom.Path2D.getCurrentX, javafx.scene.shape.VLineTo.getY, com.sun.javafx.geom.Path2D.lineTo, com.sun.javafx.geom.Path2D.getCurrentY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "VLineTo[", "y=", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, javafx.scene.shape.VLineTo.getY, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
