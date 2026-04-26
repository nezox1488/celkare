package javafx.scene.transform;

// Декомпилировано с демаппингом из: javafx/scene/transform/Transform$LazyBooleanProperty.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

abstract class Transform$LazyBooleanProperty extends javafx.beans.property.ReadOnlyBooleanProperty {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.binding.ExpressionHelper helper;
    private boolean valid;
    private boolean value;

    // ========== МЕТОДЫ ==========

    private Transform$LazyBooleanProperty() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanProperty.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addListener(javafx.beans.InvalidationListener arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.addListener
        // Доступ к полям: javafx.scene.transform.Transform$LazyBooleanProperty.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeListener(javafx.beans.InvalidationListener arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.removeListener
        // Доступ к полям: javafx.scene.transform.Transform$LazyBooleanProperty.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addListener(javafx.beans.value.ChangeListener arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.addListener
        // Доступ к полям: javafx.scene.transform.Transform$LazyBooleanProperty.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeListener(javafx.beans.value.ChangeListener arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.removeListener
        // Доступ к полям: javafx.scene.transform.Transform$LazyBooleanProperty.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean get() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.transform.Transform$LazyBooleanProperty.computeValue
        // Доступ к полям: javafx.scene.transform.Transform$LazyBooleanProperty.valid, javafx.scene.transform.Transform$LazyBooleanProperty.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void invalidate() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.fireValueChangedEvent
        // Доступ к полям: javafx.scene.transform.Transform$LazyBooleanProperty.valid, javafx.scene.transform.Transform$LazyBooleanProperty.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract boolean computeValue();

}
