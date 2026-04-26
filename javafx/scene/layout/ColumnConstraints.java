package javafx.scene.layout;

// Декомпилировано с демаппингом из: javafx/scene/layout/ColumnConstraints.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class ColumnConstraints extends javafx.scene.layout.ConstraintsBase {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.DoubleProperty minWidth;
    private javafx.beans.property.DoubleProperty prefWidth;
    private javafx.beans.property.DoubleProperty maxWidth;
    private javafx.beans.property.DoubleProperty percentWidth;
    private javafx.beans.property.ObjectProperty hgrow;
    private javafx.beans.property.ObjectProperty halignment;
    private javafx.beans.property.BooleanProperty fillWidth;

    // ========== МЕТОДЫ ==========

    public ColumnConstraints() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.layout.ConstraintsBase.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ColumnConstraints(double arg0) {
        // Байткод инструкций: 12
        // Числовые константы: -Infinity, -Infinity
        // Вызовы методов: javafx.scene.layout.ColumnConstraints.<init>, javafx.scene.layout.ColumnConstraints.setMinWidth, javafx.scene.layout.ColumnConstraints.setPrefWidth, javafx.scene.layout.ColumnConstraints.setMaxWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ColumnConstraints(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.layout.ColumnConstraints.<init>, javafx.scene.layout.ColumnConstraints.setMinWidth, javafx.scene.layout.ColumnConstraints.setPrefWidth, javafx.scene.layout.ColumnConstraints.setMaxWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ColumnConstraints(double arg0, double arg1, double arg2, javafx.scene.layout.Priority arg3, javafx.geometry.HPos arg4, boolean arg5) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.layout.ColumnConstraints.<init>, javafx.scene.layout.ColumnConstraints.setHgrow, javafx.scene.layout.ColumnConstraints.setHalignment, javafx.scene.layout.ColumnConstraints.setFillWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setMinWidth(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.ColumnConstraints.minWidthProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getMinWidth() {
        // Байткод инструкций: 11
        // Числовые константы: -1.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.ColumnConstraints.minWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty minWidthProperty() {
        // Байткод инструкций: 14
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.ColumnConstraints$1.<init>
        // Доступ к полям: javafx.scene.layout.ColumnConstraints.minWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setPrefWidth(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.ColumnConstraints.prefWidthProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getPrefWidth() {
        // Байткод инструкций: 11
        // Числовые константы: -1.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.ColumnConstraints.prefWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty prefWidthProperty() {
        // Байткод инструкций: 14
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.ColumnConstraints$2.<init>
        // Доступ к полям: javafx.scene.layout.ColumnConstraints.prefWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setMaxWidth(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.ColumnConstraints.maxWidthProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getMaxWidth() {
        // Байткод инструкций: 11
        // Числовые константы: -1.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.ColumnConstraints.maxWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty maxWidthProperty() {
        // Байткод инструкций: 14
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.ColumnConstraints$3.<init>
        // Доступ к полям: javafx.scene.layout.ColumnConstraints.maxWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setPercentWidth(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.ColumnConstraints.percentWidthProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getPercentWidth() {
        // Байткод инструкций: 11
        // Числовые константы: -1.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.ColumnConstraints.percentWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty percentWidthProperty() {
        // Байткод инструкций: 14
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.ColumnConstraints$4.<init>
        // Доступ к полям: javafx.scene.layout.ColumnConstraints.percentWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setHgrow(javafx.scene.layout.Priority arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.ColumnConstraints.hgrowProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.layout.Priority getHgrow() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.ColumnConstraints.hgrow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty hgrowProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.layout.ColumnConstraints$5.<init>
        // Доступ к полям: javafx.scene.layout.ColumnConstraints.hgrow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setHalignment(javafx.geometry.HPos arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.ColumnConstraints.halignmentProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.HPos getHalignment() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.ColumnConstraints.halignment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty halignmentProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.layout.ColumnConstraints$6.<init>
        // Доступ к полям: javafx.scene.layout.ColumnConstraints.halignment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setFillWidth(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.ColumnConstraints.fillWidthProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isFillWidth() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.scene.layout.ColumnConstraints.fillWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty fillWidthProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.ColumnConstraints$7.<init>
        // Доступ к полям: javafx.scene.layout.ColumnConstraints.fillWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.layout.ColumnConstraints.getPercentWidth, javafx.scene.layout.ColumnConstraints.getMinWidth, javafx.scene.layout.ColumnConstraints.getPrefWidth, javafx.scene.layout.ColumnConstraints.getMaxWidth, javafx.scene.layout.ColumnConstraints.getHgrow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
