package javafx.scene.input;

// Декомпилировано с демаппингом из: javafx/scene/input/TouchEvent.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class TouchEvent extends javafx.scene.input.InputEvent {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 20121107;
    public static final javafx.event.EventType ANY;
    public static final javafx.event.EventType TOUCH_PRESSED;
    public static final javafx.event.EventType TOUCH_MOVED;
    public static final javafx.event.EventType TOUCH_RELEASED;
    public static final javafx.event.EventType TOUCH_STATIONARY;
    private final int eventSetId;
    private final boolean shiftDown;
    private final boolean controlDown;
    private final boolean altDown;
    private final boolean metaDown;
    private final javafx.scene.input.TouchPoint touchPoint;
    private final java.util.List touchPoints;

    // ========== МЕТОДЫ ==========

    public TouchEvent(java.lang.Object arg0, javafx.event.EventTarget arg1, javafx.event.EventType arg2, javafx.scene.input.TouchPoint arg3, java.util.List arg4, int arg5, boolean arg6, boolean arg7, boolean arg8, boolean arg9) {
        // Байткод инструкций: 34
        // Вызовы методов: javafx.scene.input.InputEvent.<init>, java.util.Collections.unmodifiableList
        // Доступ к полям: javafx.scene.input.TouchEvent.touchPoints, javafx.scene.input.TouchEvent.eventSetId, javafx.scene.input.TouchEvent.shiftDown, javafx.scene.input.TouchEvent.controlDown, javafx.scene.input.TouchEvent.altDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TouchEvent(javafx.event.EventType arg0, javafx.scene.input.TouchPoint arg1, java.util.List arg2, int arg3, boolean arg4, boolean arg5, boolean arg6, boolean arg7) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.input.TouchEvent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getTouchCount() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.size
        // Доступ к полям: javafx.scene.input.TouchEvent.touchPoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void recomputeToSource(javafx.scene.input.TouchEvent arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, javafx.scene.input.TouchPoint.recomputeToSource
        // Доступ к полям: javafx.scene.input.TouchEvent.touchPoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.input.TouchEvent copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.input.InputEvent.copyFor, javafx.scene.input.TouchEvent.getSource, javafx.scene.input.TouchEvent.recomputeToSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.input.TouchEvent copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1, javafx.event.EventType arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.input.TouchEvent.copyFor
        // Доступ к полям: javafx.scene.input.TouchEvent.eventType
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

    public final int getEventSetId() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.TouchEvent.eventSetId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean isShiftDown() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.TouchEvent.shiftDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isControlDown() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.TouchEvent.controlDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isAltDown() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.TouchEvent.altDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isMetaDown() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.TouchEvent.metaDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public javafx.scene.input.TouchPoint getTouchPoint() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.TouchEvent.touchPoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getTouchPoints() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.TouchEvent.touchPoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 60
        // Строковые константы: "TouchEvent [", "source = ", ", target = " и еще 6
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, javafx.scene.input.TouchEvent.getSource, javafx.scene.input.TouchEvent.getTarget, javafx.scene.input.TouchEvent.getEventType и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.event.Event copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.input.TouchEvent.copyFor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
