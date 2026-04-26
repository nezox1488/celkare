package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/Group.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Group extends javafx.scene.Parent {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.BooleanProperty autoSizeChildren;

    // ========== МЕТОДЫ ==========

    public Group() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Parent.<init>, com.sun.javafx.scene.GroupHelper.initHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Group(javafx.scene.Node[] arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.Parent.<init>, com.sun.javafx.scene.GroupHelper.initHelper, javafx.scene.Group.getChildren, javafx.collections.ObservableList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Group(java.util.Collection arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.Parent.<init>, com.sun.javafx.scene.GroupHelper.initHelper, javafx.scene.Group.getChildren, javafx.collections.ObservableList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setAutoSizeChildren(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Group.autoSizeChildrenProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isAutoSizeChildren() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.scene.Group.autoSizeChildren
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty autoSizeChildrenProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Group$2.<init>
        // Доступ к полям: javafx.scene.Group.autoSizeChildren
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.collections.ObservableList getChildren() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.Parent.getChildren
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.geometry.Bounds doComputeLayoutBounds() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Group.layout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double prefWidth(double arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: javafx.scene.Group.isAutoSizeChildren, javafx.scene.Group.layout, javafx.scene.Group.getLayoutBounds, javafx.geometry.Bounds.getWidth, java.lang.Double.isNaN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double prefHeight(double arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: javafx.scene.Group.isAutoSizeChildren, javafx.scene.Group.layout, javafx.scene.Group.getLayoutBounds, javafx.geometry.Bounds.getHeight, java.lang.Double.isNaN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double minHeight(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Group.prefHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double minWidth(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Group.prefWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected void layoutChildren() {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.Group.isAutoSizeChildren, javafx.scene.Parent.layoutChildren
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
