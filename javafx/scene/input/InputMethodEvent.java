package javafx.scene.input;

// Декомпилировано с демаппингом из: javafx/scene/input/InputMethodEvent.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class InputMethodEvent extends javafx.scene.input.InputEvent {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 20121107;
    public static final javafx.event.EventType INPUT_METHOD_TEXT_CHANGED;
    public static final javafx.event.EventType ANY;
    private transient javafx.collections.ObservableList composed;
    private final java.lang.String committed;
    private final int caretPosition;

    // ========== МЕТОДЫ ==========

    public InputMethodEvent(java.lang.Object arg0, javafx.event.EventTarget arg1, javafx.event.EventType arg2, java.util.List arg3, java.lang.String arg4, int arg5) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.input.InputEvent.<init>, javafx.collections.FXCollections.observableArrayList, javafx.collections.FXCollections.unmodifiableObservableList
        // Доступ к полям: javafx.scene.input.InputMethodEvent.composed, javafx.scene.input.InputMethodEvent.committed, javafx.scene.input.InputMethodEvent.caretPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public InputMethodEvent(javafx.event.EventType arg0, java.util.List arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.input.InputMethodEvent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.collections.ObservableList getComposed() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.InputMethodEvent.composed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getCommitted() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.InputMethodEvent.committed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getCaretPosition() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.InputMethodEvent.caretPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 59
        // Строковые константы: "InputMethodEvent [", "source = ", ", target = " и еще 6
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, javafx.scene.input.InputMethodEvent.getSource, javafx.scene.input.InputMethodEvent.getTarget, javafx.scene.input.InputMethodEvent.getEventType и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.input.InputMethodEvent copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.input.InputEvent.copyFor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.event.EventType getEventType() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.input.InputEvent.getEventType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.util.ArrayList.<init>, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: javafx.scene.input.InputMethodEvent.composed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 12
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readObject, javafx.collections.FXCollections.observableArrayList, javafx.collections.FXCollections.unmodifiableObservableList
        // Доступ к полям: javafx.scene.input.InputMethodEvent.composed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.event.Event copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.input.InputMethodEvent.copyFor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
