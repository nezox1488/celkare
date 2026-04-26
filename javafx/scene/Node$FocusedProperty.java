package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/Node$FocusedProperty.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class Node$FocusedProperty extends javafx.beans.property.ReadOnlyBooleanPropertyBase {

    // ========== ПОЛЯ ==========
    private boolean value;
    private boolean valid;
    private boolean needsChangeEvent;
    final javafx.scene.Node this$0;

    // ========== МЕТОДЫ ==========

    Node$FocusedProperty(javafx.scene.Node arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanPropertyBase.<init>
        // Доступ к полям: javafx.scene.Node$FocusedProperty.this$0, javafx.scene.Node$FocusedProperty.valid, javafx.scene.Node$FocusedProperty.needsChangeEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void store(boolean arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.Node$FocusedProperty.markInvalid
        // Доступ к полям: javafx.scene.Node$FocusedProperty.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyListeners() {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.Node$FocusedProperty.fireValueChangedEvent
        // Доступ к полям: javafx.scene.Node$FocusedProperty.needsChangeEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void markInvalid() {
        // Байткод инструкций: 34
        // Вызовы методов: javafx.scene.Node$FocusedProperty.get, javafx.scene.Node.pseudoClassStateChanged, com.sun.javafx.util.Logging.getFocusLogger, com.sun.javafx.logging.PlatformLogger.isLoggable, com.sun.javafx.logging.PlatformLogger.fine
        // Доступ к полям: javafx.scene.Node$FocusedProperty.valid, javafx.scene.Node$FocusedProperty.this$0, javafx.scene.Node.FOCUSED_PSEUDOCLASS_STATE, com.sun.javafx.logging.PlatformLogger$Level.FINE, javafx.scene.Node$FocusedProperty.needsChangeEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean get() {
        // Байткод инструкций: 6
        // Доступ к полям: javafx.scene.Node$FocusedProperty.valid, javafx.scene.Node$FocusedProperty.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object getBean() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Node$FocusedProperty.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 2
        // Строковые константы: "focused"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
