package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/MoveTo.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class MoveTo extends javafx.scene.shape.PathElement {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.DoubleProperty x;
    private javafx.beans.property.DoubleProperty y;

    // ========== МЕТОДЫ ==========

    public MoveTo() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.PathElement.<init>, com.sun.javafx.scene.shape.MoveToHelper.initHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MoveTo(double arg0, double arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.shape.PathElement.<init>, javafx.scene.shape.MoveTo.setX, javafx.scene.shape.MoveTo.setY, com.sun.javafx.scene.shape.MoveToHelper.initHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setX(double arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.shape.MoveTo.xProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.shape.MoveTo.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getX() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.MoveTo.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty xProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.shape.MoveTo$2.<init>
        // Доступ к полям: javafx.scene.shape.MoveTo.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setY(double arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.shape.MoveTo.yProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.shape.MoveTo.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getY() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.MoveTo.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty yProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.shape.MoveTo$3.<init>
        // Доступ к полям: javafx.scene.shape.MoveTo.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void addTo(com.sun.javafx.sg.prism.NGPath arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: javafx.scene.shape.MoveTo.isAbsolute, javafx.scene.shape.MoveTo.getX, javafx.scene.shape.MoveTo.getY, com.sun.javafx.sg.prism.NGPath.addMoveTo, com.sun.javafx.sg.prism.NGPath.getCurrentX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doAddTo(com.sun.javafx.geom.Path2D arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: javafx.scene.shape.MoveTo.isAbsolute, javafx.scene.shape.MoveTo.getX, javafx.scene.shape.MoveTo.getY, com.sun.javafx.geom.Path2D.moveTo, com.sun.javafx.geom.Path2D.getCurrentX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 24
        // Строковые константы: "MoveTo[", "x=", ", y=" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, javafx.scene.shape.MoveTo.getX, javafx.scene.shape.MoveTo.getY, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
