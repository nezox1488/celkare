package javafx.scene.input;

// Декомпилировано с демаппингом из: javafx/scene/input/SwipeEvent.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class SwipeEvent extends javafx.scene.input.GestureEvent {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 20121107;
    public static final javafx.event.EventType ANY;
    public static final javafx.event.EventType SWIPE_LEFT;
    public static final javafx.event.EventType SWIPE_RIGHT;
    public static final javafx.event.EventType SWIPE_UP;
    public static final javafx.event.EventType SWIPE_DOWN;
    private final int touchCount;

    // ========== МЕТОДЫ ==========

    public SwipeEvent(java.lang.Object arg0, javafx.event.EventTarget arg1, javafx.event.EventType arg2, double arg3, double arg4, double arg5, double arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, boolean arg11, int arg12, javafx.scene.input.PickResult arg13) {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.scene.input.GestureEvent.<init>
        // Доступ к полям: javafx.scene.input.SwipeEvent.touchCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SwipeEvent(javafx.event.EventType arg0, double arg1, double arg2, double arg3, double arg4, boolean arg5, boolean arg6, boolean arg7, boolean arg8, boolean arg9, int arg10, javafx.scene.input.PickResult arg11) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.input.SwipeEvent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getTouchCount() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.SwipeEvent.touchCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 120
        // Строковые константы: "SwipeEvent [", "source = ", ", target = " и еще 15
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, javafx.scene.input.SwipeEvent.getSource, javafx.scene.input.SwipeEvent.getTarget, javafx.scene.input.SwipeEvent.getEventType и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.input.SwipeEvent copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.input.GestureEvent.copyFor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.input.SwipeEvent copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1, javafx.event.EventType arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.input.SwipeEvent.copyFor
        // Доступ к полям: javafx.scene.input.SwipeEvent.eventType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.event.EventType getEventType() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.input.GestureEvent.getEventType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.input.GestureEvent copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.input.SwipeEvent.copyFor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.event.Event copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.input.SwipeEvent.copyFor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
