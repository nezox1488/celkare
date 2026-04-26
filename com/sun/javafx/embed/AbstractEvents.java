package com.sun.javafx.embed;

// Декомпилировано с демаппингом из: com/sun/javafx/embed/AbstractEvents.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class AbstractEvents {

    // ========== ПОЛЯ ==========
    public static final int MOUSEEVENT_PRESSED = 0;
    public static final int MOUSEEVENT_RELEASED = 1;
    public static final int MOUSEEVENT_CLICKED = 2;
    public static final int MOUSEEVENT_ENTERED = 3;
    public static final int MOUSEEVENT_EXITED = 4;
    public static final int MOUSEEVENT_MOVED = 5;
    public static final int MOUSEEVENT_DRAGGED = 6;
    public static final int MOUSEEVENT_VERTICAL_WHEEL = 7;
    public static final int MOUSEEVENT_HORIZONTAL_WHEEL = 8;
    public static final int MOUSEEVENT_NONE_BUTTON = 0;
    public static final int MOUSEEVENT_PRIMARY_BUTTON = 1;
    public static final int MOUSEEVENT_SECONDARY_BUTTON = 2;
    public static final int MOUSEEVENT_MIDDLE_BUTTON = 4;
    public static final int MOUSEEVENT_BACK_BUTTON = 8;
    public static final int MOUSEEVENT_FORWARD_BUTTON = 16;
    public static final int KEYEVENT_PRESSED = 0;
    public static final int KEYEVENT_RELEASED = 1;
    public static final int KEYEVENT_TYPED = 2;
    public static final int ZOOMEVENT_STARTED = 0;
    public static final int ZOOMEVENT_ZOOM = 1;
    public static final int ZOOMEVENT_FINISHED = 2;
    public static final int ROTATEEVENT_STARTED = 0;
    public static final int ROTATEEVENT_ROTATE = 1;
    public static final int ROTATEEVENT_FINISHED = 2;
    public static final int SCROLLEVENT_STARTED = 0;
    public static final int SCROLLEVENT_SCROLL = 1;
    public static final int SCROLLEVENT_FINISHED = 2;
    public static final int SWIPEEVENT_DOWN = 0;
    public static final int SWIPEEVENT_UP = 1;
    public static final int SWIPEEVENT_LEFT = 2;
    public static final int SWIPEEVENT_RIGHT = 3;
    public static final int FOCUSEVENT_ACTIVATED = 0;
    public static final int FOCUSEVENT_TRAVERSED_FORWARD = 1;
    public static final int FOCUSEVENT_TRAVERSED_BACKWARD = 2;
    public static final int FOCUSEVENT_DEACTIVATED = 3;
    public static final int MODIFIER_SHIFT = 1;
    public static final int MODIFIER_CONTROL = 2;
    public static final int MODIFIER_ALT = 4;
    public static final int MODIFIER_META = 8;

    // ========== МЕТОДЫ ==========

    public AbstractEvents() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.event.EventType mouseIDToFXEventID(int arg0) {
        // Байткод инструкций: 26
        // Доступ к полям: javafx.scene.input.MouseEvent.MOUSE_PRESSED, javafx.scene.input.MouseEvent.MOUSE_RELEASED, javafx.scene.input.MouseEvent.MOUSE_CLICKED, javafx.scene.input.MouseEvent.MOUSE_ENTERED, javafx.scene.input.MouseEvent.MOUSE_EXITED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.input.MouseButton mouseButtonToFXMouseButton(int arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: javafx.scene.input.MouseButton.PRIMARY, javafx.scene.input.MouseButton.SECONDARY, javafx.scene.input.MouseButton.MIDDLE, javafx.scene.input.MouseButton.BACK, javafx.scene.input.MouseButton.FORWARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.event.EventType keyIDToFXEventType(int arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: javafx.scene.input.KeyEvent.KEY_PRESSED, javafx.scene.input.KeyEvent.KEY_RELEASED, javafx.scene.input.KeyEvent.KEY_TYPED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.event.EventType zoomIDToFXEventType(int arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: javafx.scene.input.ZoomEvent.ZOOM_STARTED, javafx.scene.input.ZoomEvent.ZOOM, javafx.scene.input.ZoomEvent.ZOOM_FINISHED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.event.EventType rotateIDToFXEventType(int arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: javafx.scene.input.RotateEvent.ROTATION_STARTED, javafx.scene.input.RotateEvent.ROTATE, javafx.scene.input.RotateEvent.ROTATION_FINISHED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.event.EventType swipeIDToFXEventType(int arg0) {
        // Байткод инструкций: 17
        // Доступ к полям: javafx.scene.input.SwipeEvent.SWIPE_UP, javafx.scene.input.SwipeEvent.SWIPE_DOWN, javafx.scene.input.SwipeEvent.SWIPE_LEFT, javafx.scene.input.SwipeEvent.SWIPE_RIGHT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.event.EventType scrollIDToFXEventType(int arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: javafx.scene.input.ScrollEvent.SCROLL_STARTED, javafx.scene.input.ScrollEvent.SCROLL_FINISHED, javafx.scene.input.ScrollEvent.SCROLL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.tk.FocusCause focusCauseToPeerFocusCause(int arg0) {
        // Байткод инструкций: 17
        // Доступ к полям: com.sun.javafx.tk.FocusCause.ACTIVATED, com.sun.javafx.tk.FocusCause.TRAVERSED_FORWARD, com.sun.javafx.tk.FocusCause.TRAVERSED_BACKWARD, com.sun.javafx.tk.FocusCause.DEACTIVATED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
