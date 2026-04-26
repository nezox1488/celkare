package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/Node$LazyBoundsProperty.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

abstract class Node$LazyBoundsProperty extends javafx.beans.property.ReadOnlyObjectProperty {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.binding.ExpressionHelper helper;
    private boolean valid;
    private javafx.geometry.Bounds bounds;

    // ========== МЕТОДЫ ==========

    private Node$LazyBoundsProperty() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectProperty.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addListener(javafx.beans.InvalidationListener arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.addListener
        // Доступ к полям: javafx.scene.Node$LazyBoundsProperty.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeListener(javafx.beans.InvalidationListener arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.removeListener
        // Доступ к полям: javafx.scene.Node$LazyBoundsProperty.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addListener(javafx.beans.value.ChangeListener arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.addListener
        // Доступ к полям: javafx.scene.Node$LazyBoundsProperty.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeListener(javafx.beans.value.ChangeListener arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.removeListener
        // Доступ к полям: javafx.scene.Node$LazyBoundsProperty.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.geometry.Bounds get() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Node$LazyBoundsProperty.computeBounds
        // Доступ к полям: javafx.scene.Node$LazyBoundsProperty.valid, javafx.scene.Node$LazyBoundsProperty.bounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void invalidate() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.fireValueChangedEvent
        // Доступ к полям: javafx.scene.Node$LazyBoundsProperty.valid, javafx.scene.Node$LazyBoundsProperty.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract javafx.geometry.Bounds computeBounds();

    public java.lang.Object get() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.Node$LazyBoundsProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
