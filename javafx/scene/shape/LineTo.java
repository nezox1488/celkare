package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/LineTo.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class LineTo extends javafx.scene.shape.PathElement {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.DoubleProperty x;
    private javafx.beans.property.DoubleProperty y;

    // ========== МЕТОДЫ ==========

    public LineTo() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.PathElement.<init>, com.sun.javafx.scene.shape.LineToHelper.initHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LineTo(double arg0, double arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.shape.PathElement.<init>, javafx.scene.shape.LineTo.setX, javafx.scene.shape.LineTo.setY, com.sun.javafx.scene.shape.LineToHelper.initHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setX(double arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.shape.LineTo.xProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.shape.LineTo.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getX() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.LineTo.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty xProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.shape.LineTo$2.<init>
        // Доступ к полям: javafx.scene.shape.LineTo.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setY(double arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.shape.LineTo.yProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.shape.LineTo.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getY() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.LineTo.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty yProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.shape.LineTo$3.<init>
        // Доступ к полям: javafx.scene.shape.LineTo.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void addTo(com.sun.javafx.sg.prism.NGPath arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: javafx.scene.shape.LineTo.isAbsolute, javafx.scene.shape.LineTo.getX, javafx.scene.shape.LineTo.getY, com.sun.javafx.sg.prism.NGPath.addLineTo, com.sun.javafx.sg.prism.NGPath.getCurrentX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doAddTo(com.sun.javafx.geom.Path2D arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: javafx.scene.shape.LineTo.isAbsolute, javafx.scene.shape.LineTo.getX, javafx.scene.shape.LineTo.getY, com.sun.javafx.geom.Path2D.lineTo, com.sun.javafx.geom.Path2D.getCurrentX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 24
        // Строковые константы: "LineTo[", "x=", ", y=" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, javafx.scene.shape.LineTo.getX, javafx.scene.shape.LineTo.getY, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
