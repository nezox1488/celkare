package javafx.stage;

// Декомпилировано с демаппингом из: javafx/stage/Stage$ResizableProperty.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class Stage$ResizableProperty extends javafx.beans.property.SimpleBooleanProperty {

    // ========== ПОЛЯ ==========
    private boolean noInvalidate;
    final javafx.stage.Stage this$0;

    // ========== МЕТОДЫ ==========

    public Stage$ResizableProperty(javafx.stage.Stage arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "resizable"
        // Вызовы методов: javafx.beans.property.SimpleBooleanProperty.<init>
        // Доступ к полям: javafx.stage.Stage$ResizableProperty.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setNoInvalidate(boolean arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.stage.Stage$ResizableProperty.set
        // Доступ к полям: javafx.stage.Stage$ResizableProperty.noInvalidate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void invalidated() {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.stage.Stage.getPeer, javafx.stage.Stage.applyBounds, javafx.stage.Stage$ResizableProperty.get, com.sun.javafx.tk.TKStage.setResizable
        // Доступ к полям: javafx.stage.Stage$ResizableProperty.noInvalidate, javafx.stage.Stage$ResizableProperty.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void bind(javafx.beans.value.ObservableValue arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Resizable property cannot be b..."
        // Вызовы методов: java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
