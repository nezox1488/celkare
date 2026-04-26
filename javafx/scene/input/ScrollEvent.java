package javafx.scene.input;

// Декомпилировано с демаппингом из: javafx/scene/input/ScrollEvent.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class ScrollEvent extends javafx.scene.input.GestureEvent {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 20121107;
    public static final javafx.event.EventType ANY;
    public static final javafx.event.EventType SCROLL;
    public static final javafx.event.EventType SCROLL_STARTED;
    public static final javafx.event.EventType SCROLL_FINISHED;
    private final double deltaX;
    private final double deltaY;
    private double totalDeltaX;
    private final double totalDeltaY;
    private final javafx.scene.input.ScrollEvent$HorizontalTextScrollUnits textDeltaXUnits;
    private final javafx.scene.input.ScrollEvent$VerticalTextScrollUnits textDeltaYUnits;
    private final double textDeltaX;
    private final double textDeltaY;
    private final int touchCount;
    private final double multiplierX;
    private final double multiplierY;

    // ========== МЕТОДЫ ==========

    private ScrollEvent(java.lang.Object arg0, javafx.event.EventTarget arg1, javafx.event.EventType arg2, double arg3, double arg4, double arg5, double arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, boolean arg11, boolean arg12, double arg13, double arg14, double arg15, double arg16, double arg17, double arg18, javafx.scene.input.ScrollEvent$HorizontalTextScrollUnits arg19, double arg20, javafx.scene.input.ScrollEvent$VerticalTextScrollUnits arg21, double arg22, int arg23, javafx.scene.input.PickResult arg24) {
        // Байткод инструкций: 50
        // Вызовы методов: javafx.scene.input.GestureEvent.<init>
        // Доступ к полям: javafx.scene.input.ScrollEvent.deltaX, javafx.scene.input.ScrollEvent.deltaY, javafx.scene.input.ScrollEvent.totalDeltaX, javafx.scene.input.ScrollEvent.totalDeltaY, javafx.scene.input.ScrollEvent.textDeltaXUnits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ScrollEvent(java.lang.Object arg0, javafx.event.EventTarget arg1, javafx.event.EventType arg2, double arg3, double arg4, double arg5, double arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, boolean arg11, boolean arg12, double arg13, double arg14, double arg15, double arg16, javafx.scene.input.ScrollEvent$HorizontalTextScrollUnits arg17, double arg18, javafx.scene.input.ScrollEvent$VerticalTextScrollUnits arg19, double arg20, int arg21, javafx.scene.input.PickResult arg22) {
        // Байткод инструкций: 28
        // Вызовы методов: javafx.scene.input.ScrollEvent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ScrollEvent(javafx.event.EventType arg0, double arg1, double arg2, double arg3, double arg4, boolean arg5, boolean arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, double arg11, double arg12, double arg13, double arg14, javafx.scene.input.ScrollEvent$HorizontalTextScrollUnits arg15, double arg16, javafx.scene.input.ScrollEvent$VerticalTextScrollUnits arg17, double arg18, int arg19, javafx.scene.input.PickResult arg20) {
        // Байткод инструкций: 28
        // Вызовы методов: javafx.scene.input.ScrollEvent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ScrollEvent(javafx.event.EventType arg0, double arg1, double arg2, double arg3, double arg4, boolean arg5, boolean arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, double arg11, double arg12, double arg13, double arg14, double arg15, double arg16, javafx.scene.input.ScrollEvent$HorizontalTextScrollUnits arg17, double arg18, javafx.scene.input.ScrollEvent$VerticalTextScrollUnits arg19, double arg20, int arg21, javafx.scene.input.PickResult arg22) {
        // Байткод инструкций: 28
        // Вызовы методов: javafx.scene.input.ScrollEvent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getDeltaX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.ScrollEvent.deltaX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getDeltaY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.ScrollEvent.deltaY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getTotalDeltaX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.ScrollEvent.totalDeltaX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getTotalDeltaY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.ScrollEvent.totalDeltaY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public javafx.scene.input.ScrollEvent$HorizontalTextScrollUnits getTextDeltaXUnits() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.ScrollEvent.textDeltaXUnits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.input.ScrollEvent$VerticalTextScrollUnits getTextDeltaYUnits() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.ScrollEvent.textDeltaYUnits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getTextDeltaX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.ScrollEvent.textDeltaX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getTextDeltaY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.ScrollEvent.textDeltaY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public int getTouchCount() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.ScrollEvent.touchCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public double getMultiplierX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.ScrollEvent.multiplierX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMultiplierY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.ScrollEvent.multiplierY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 176
        // Строковые константы: "ScrollEvent [", "source = ", ", target = " и еще 24
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, javafx.scene.input.ScrollEvent.getSource, javafx.scene.input.ScrollEvent.getTarget, javafx.scene.input.ScrollEvent.getEventType и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.input.ScrollEvent copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.input.GestureEvent.copyFor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.input.ScrollEvent copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1, javafx.event.EventType arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.input.ScrollEvent.copyFor
        // Доступ к полям: javafx.scene.input.ScrollEvent.eventType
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
        // Вызовы методов: javafx.scene.input.ScrollEvent.copyFor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.event.Event copyFor(java.lang.Object arg0, javafx.event.EventTarget arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.input.ScrollEvent.copyFor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
