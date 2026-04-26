package javafx.scene.input;

// Декомпилировано с демаппингом из: javafx/scene/input/ZoomEvent.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class ZoomEvent extends javafx.scene.input.GestureEvent {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 20121107;
    public static final javafx.event.EventType ANY;
    public static final javafx.event.EventType ZOOM;
    public static final javafx.event.EventType ZOOM_STARTED;
    public static final javafx.event.EventType ZOOM_FINISHED;
    private final double zoomFactor;
    private final double totalZoomFactor;

    // ========== МЕТОДЫ ==========

    public ZoomEvent(java.lang.Object arg0, javafx.event.EventTarget arg1, javafx.event.EventType arg2, double arg3, double arg4, double arg5, double arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, boolean arg11, boolean arg12, double arg13, double arg14, javafx.scene.input.PickResult arg15) {
        // Байткод инструкций: 23
        // Вызовы методов: javafx.scene.input.GestureEvent.<init>
        // Доступ к полям: javafx.scene.input.ZoomEvent.zoomFactor, javafx.scene.input.ZoomEvent.totalZoomFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ZoomEvent(javafx.event.EventType arg0, double arg1, double arg2, double arg3, double arg4, boolean arg5, boolean arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, double arg11, double arg12, javafx.scene.input.PickResult arg13) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.scene.input.ZoomEvent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getZoomFactor() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.ZoomEvent.zoomFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getTotalZoomFactor() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.ZoomEvent.totalZoomFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 135
        // Строковые константы: "ZoomEvent [", "source = ", ", target = " и еще 17
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, javafx.scene.input.ZoomEvent.getSource, javafx.scene.input.ZoomEvent.getTarget, javafx.scene.input.ZoomEvent.getEventType и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.input.ZoomEvent copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.input.GestureEvent.copyFor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.input.ZoomEvent copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1, javafx.event.EventType arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.input.ZoomEvent.copyFor
        // Доступ к полям: javafx.scene.input.ZoomEvent.eventType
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
        // Вызовы методов: javafx.scene.input.ZoomEvent.copyFor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.event.Event copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.input.ZoomEvent.copyFor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
