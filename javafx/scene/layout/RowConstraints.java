package javafx.scene.layout;

// Декомпилировано с демаппингом из: javafx/scene/layout/RowConstraints.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class RowConstraints extends javafx.scene.layout.ConstraintsBase {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.DoubleProperty minHeight;
    private javafx.beans.property.DoubleProperty prefHeight;
    private javafx.beans.property.DoubleProperty maxHeight;
    private javafx.beans.property.DoubleProperty percentHeight;
    private javafx.beans.property.ObjectProperty vgrow;
    private javafx.beans.property.ObjectProperty valignment;
    private javafx.beans.property.BooleanProperty fillHeight;

    // ========== МЕТОДЫ ==========

    public RowConstraints() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.layout.ConstraintsBase.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RowConstraints(double arg0) {
        // Байткод инструкций: 12
        // Числовые константы: -Infinity, -Infinity
        // Вызовы методов: javafx.scene.layout.RowConstraints.<init>, javafx.scene.layout.RowConstraints.setMinHeight, javafx.scene.layout.RowConstraints.setPrefHeight, javafx.scene.layout.RowConstraints.setMaxHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RowConstraints(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.layout.RowConstraints.<init>, javafx.scene.layout.RowConstraints.setMinHeight, javafx.scene.layout.RowConstraints.setPrefHeight, javafx.scene.layout.RowConstraints.setMaxHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RowConstraints(double arg0, double arg1, double arg2, javafx.scene.layout.Priority arg3, javafx.geometry.VPos arg4, boolean arg5) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.layout.RowConstraints.<init>, javafx.scene.layout.RowConstraints.setVgrow, javafx.scene.layout.RowConstraints.setValignment, javafx.scene.layout.RowConstraints.setFillHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setMinHeight(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.RowConstraints.minHeightProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getMinHeight() {
        // Байткод инструкций: 11
        // Числовые константы: -1.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.RowConstraints.minHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty minHeightProperty() {
        // Байткод инструкций: 14
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.RowConstraints$1.<init>
        // Доступ к полям: javafx.scene.layout.RowConstraints.minHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setPrefHeight(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.RowConstraints.prefHeightProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getPrefHeight() {
        // Байткод инструкций: 11
        // Числовые константы: -1.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.RowConstraints.prefHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty prefHeightProperty() {
        // Байткод инструкций: 14
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.RowConstraints$2.<init>
        // Доступ к полям: javafx.scene.layout.RowConstraints.prefHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setMaxHeight(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.RowConstraints.maxHeightProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getMaxHeight() {
        // Байткод инструкций: 11
        // Числовые константы: -1.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.RowConstraints.maxHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty maxHeightProperty() {
        // Байткод инструкций: 14
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.RowConstraints$3.<init>
        // Доступ к полям: javafx.scene.layout.RowConstraints.maxHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setPercentHeight(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.RowConstraints.percentHeightProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getPercentHeight() {
        // Байткод инструкций: 11
        // Числовые константы: -1.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.RowConstraints.percentHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty percentHeightProperty() {
        // Байткод инструкций: 14
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.RowConstraints$4.<init>
        // Доступ к полям: javafx.scene.layout.RowConstraints.percentHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setVgrow(javafx.scene.layout.Priority arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.RowConstraints.vgrowProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.layout.Priority getVgrow() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.RowConstraints.vgrow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty vgrowProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.layout.RowConstraints$5.<init>
        // Доступ к полям: javafx.scene.layout.RowConstraints.vgrow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setValignment(javafx.geometry.VPos arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.RowConstraints.valignmentProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.VPos getValignment() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.RowConstraints.valignment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty valignmentProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.layout.RowConstraints$6.<init>
        // Доступ к полям: javafx.scene.layout.RowConstraints.valignment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setFillHeight(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.RowConstraints.fillHeightProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isFillHeight() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.scene.layout.RowConstraints.fillHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty fillHeightProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.RowConstraints$7.<init>
        // Доступ к полям: javafx.scene.layout.RowConstraints.fillHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.layout.RowConstraints.getPercentHeight, javafx.scene.layout.RowConstraints.getMinHeight, javafx.scene.layout.RowConstraints.getPrefHeight, javafx.scene.layout.RowConstraints.getMaxHeight, javafx.scene.layout.RowConstraints.getVgrow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
