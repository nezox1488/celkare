package javafx.scene.input;

// Декомпилировано с демаппингом из: javafx/scene/input/KeyEvent.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class KeyEvent extends javafx.scene.input.InputEvent {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 20121107;
    public static final javafx.event.EventType ANY;
    public static final javafx.event.EventType KEY_PRESSED;
    public static final javafx.event.EventType KEY_RELEASED;
    public static final javafx.event.EventType KEY_TYPED;
    public static final java.lang.String CHAR_UNDEFINED;
    private final java.lang.String character;
    private final java.lang.String text;
    private final javafx.scene.input.KeyCode code;
    private final boolean shiftDown;
    private final boolean controlDown;
    private final boolean altDown;
    private final boolean metaDown;

    // ========== МЕТОДЫ ==========

    public KeyEvent(java.lang.Object arg0, javafx.event.EventTarget arg1, javafx.event.EventType arg2, java.lang.String arg3, java.lang.String arg4, javafx.scene.input.KeyCode arg5, boolean arg6, boolean arg7, boolean arg8, boolean arg9) {
        // Байткод инструкций: 54
        // Строковые константы: ""
        // Вызовы методов: javafx.scene.input.InputEvent.<init> и другие...
        // Доступ к полям: javafx.scene.input.KeyEvent.KEY_TYPED, javafx.scene.input.KeyEvent.CHAR_UNDEFINED, javafx.scene.input.KeyEvent.character, javafx.scene.input.KeyEvent.text, javafx.scene.input.KeyCode.UNDEFINED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public KeyEvent(javafx.event.EventType arg0, java.lang.String arg1, java.lang.String arg2, javafx.scene.input.KeyCode arg3, boolean arg4, boolean arg5, boolean arg6, boolean arg7) {
        // Байткод инструкций: 52
        // Строковые константы: ""
        // Вызовы методов: javafx.scene.input.InputEvent.<init> и другие...
        // Доступ к полям: javafx.scene.input.KeyEvent.KEY_TYPED, javafx.scene.input.KeyEvent.CHAR_UNDEFINED, javafx.scene.input.KeyEvent.character, javafx.scene.input.KeyEvent.text, javafx.scene.input.KeyCode.UNDEFINED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String getCharacter() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.KeyEvent.character
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getText() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.KeyEvent.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.scene.input.KeyCode getCode() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.KeyEvent.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isShiftDown() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.KeyEvent.shiftDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isControlDown() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.KeyEvent.controlDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isAltDown() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.KeyEvent.altDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isMetaDown() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.KeyEvent.metaDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isShortcutDown() {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getPlatformShortcutKey, javafx.scene.input.KeyCode.ordinal
        // Доступ к полям: javafx.scene.input.KeyEvent$1.$SwitchMap$javafx$scene$input$KeyCode, javafx.scene.input.KeyEvent.shiftDown, javafx.scene.input.KeyEvent.controlDown, javafx.scene.input.KeyEvent.altDown, javafx.scene.input.KeyEvent.metaDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 99
        // Строковые константы: "KeyEvent [", "source = ", ", target = " и еще 11
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, javafx.scene.input.KeyEvent.getSource, javafx.scene.input.KeyEvent.getTarget, javafx.scene.input.KeyEvent.getEventType и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.input.KeyEvent copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.input.InputEvent.copyFor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.input.KeyEvent copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1, javafx.event.EventType arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.input.KeyEvent.copyFor
        // Доступ к полям: javafx.scene.input.KeyEvent.eventType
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

    public javafx.event.Event copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.input.KeyEvent.copyFor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
