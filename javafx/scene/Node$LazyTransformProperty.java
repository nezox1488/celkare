package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/Node$LazyTransformProperty.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

abstract class Node$LazyTransformProperty extends javafx.beans.property.ReadOnlyObjectProperty {

    // ========== ПОЛЯ ==========
    protected static final int VALID = 0;
    protected static final int INVALID = 1;
    protected static final int VALIDITY_UNKNOWN = 2;
    protected int valid;
    private com.sun.javafx.binding.ExpressionHelper helper;
    private javafx.scene.transform.Transform transform;
    private boolean canReuse;

    // ========== МЕТОДЫ ==========

    private Node$LazyTransformProperty() {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectProperty.<init>
        // Доступ к полям: javafx.scene.Node$LazyTransformProperty.valid, javafx.scene.Node$LazyTransformProperty.canReuse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addListener(javafx.beans.InvalidationListener arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.addListener
        // Доступ к полям: javafx.scene.Node$LazyTransformProperty.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeListener(javafx.beans.InvalidationListener arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.removeListener
        // Доступ к полям: javafx.scene.Node$LazyTransformProperty.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addListener(javafx.beans.value.ChangeListener arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.addListener
        // Доступ к полям: javafx.scene.Node$LazyTransformProperty.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeListener(javafx.beans.value.ChangeListener arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.removeListener
        // Доступ к полям: javafx.scene.Node$LazyTransformProperty.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected javafx.scene.transform.Transform getInternalValue() {
        // Байткод инструкций: 43
        // Вызовы методов: javafx.scene.Node$LazyTransformProperty.computeValidity, javafx.scene.Node$LazyTransformProperty.computeTransform, javafx.scene.Node$LazyTransformProperty.validityKnown
        // Доступ к полям: javafx.scene.Node$LazyTransformProperty.valid, javafx.scene.Node$LazyTransformProperty.canReuse, javafx.scene.Node$LazyTransformProperty.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.transform.Transform get() {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.Node$LazyTransformProperty.getInternalValue
        // Доступ к полям: javafx.scene.Node$LazyTransformProperty.transform, javafx.scene.Node$LazyTransformProperty.canReuse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void validityUnknown() {
        // Байткод инструкций: 8
        // Доступ к полям: javafx.scene.Node$LazyTransformProperty.valid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void invalidate() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.fireValueChangedEvent
        // Доступ к полям: javafx.scene.Node$LazyTransformProperty.valid, javafx.scene.Node$LazyTransformProperty.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract boolean validityKnown();

    protected abstract int computeValidity();

    protected abstract javafx.scene.transform.Transform computeTransform(javafx.scene.transform.Transform arg0);

    public java.lang.Object get() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.Node$LazyTransformProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
