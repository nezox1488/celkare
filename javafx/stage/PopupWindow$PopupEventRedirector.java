package javafx.stage;

// Декомпилировано с демаппингом из: javafx/stage/PopupWindow$PopupEventRedirector.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class PopupWindow$PopupEventRedirector extends com.sun.javafx.event.EventRedirector {

    // ========== ПОЛЯ ==========
    private static final javafx.scene.input.KeyCombination ESCAPE_KEY_COMBINATION;
    private final javafx.stage.PopupWindow popupWindow;

    // ========== МЕТОДЫ ==========

    public PopupWindow$PopupEventRedirector(javafx.stage.PopupWindow arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.event.EventRedirector.<init>
        // Доступ к полям: javafx.stage.PopupWindow$PopupEventRedirector.popupWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleRedirectedEvent(java.lang.Object arg0, javafx.event.Event arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: javafx.stage.PopupWindow$PopupEventRedirector.handleKeyEvent, javafx.event.Event.getEventType, javafx.stage.PopupWindow$PopupEventRedirector.handleAutoHidingEvents, javafx.stage.PopupWindow$PopupEventRedirector.handleFocusUngrabEvent
        // Доступ к полям: javafx.scene.input.MouseEvent.MOUSE_PRESSED, javafx.scene.input.ScrollEvent.SCROLL, com.sun.javafx.stage.FocusUngrabEvent.FOCUS_UNGRAB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleKeyEvent(javafx.scene.input.KeyEvent arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: javafx.scene.input.KeyEvent.isConsumed, javafx.stage.PopupWindow.getScene, javafx.scene.Scene.getFocusOwner, javafx.scene.input.KeyEvent.copyFor, com.sun.javafx.event.DirectEvent.<init>
        // Доступ к полям: javafx.stage.PopupWindow$PopupEventRedirector.popupWindow, javafx.scene.input.KeyEvent.KEY_PRESSED, javafx.stage.PopupWindow$PopupEventRedirector.ESCAPE_KEY_COMBINATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleEscapeKeyPressedEvent(javafx.event.Event arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.stage.PopupWindow.isHideOnEscape, javafx.stage.PopupWindow.doAutoHide, javafx.stage.PopupWindow.getConsumeAutoHidingEvents, javafx.event.Event.consume
        // Доступ к полям: javafx.stage.PopupWindow$PopupEventRedirector.popupWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleAutoHidingEvents(java.lang.Object arg0, javafx.event.Event arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: javafx.stage.PopupWindow.getOwnerWindow, javafx.stage.PopupWindow.isAutoHide, javafx.stage.PopupWindow$PopupEventRedirector.isOwnerNodeEvent, com.sun.javafx.stage.FocusUngrabEvent.<init>, javafx.event.Event.fireEvent
        // Доступ к полям: javafx.stage.PopupWindow$PopupEventRedirector.popupWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleFocusUngrabEvent() {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.stage.PopupWindow.isAutoHide, javafx.stage.PopupWindow.doAutoHide
        // Доступ к полям: javafx.stage.PopupWindow$PopupEventRedirector.popupWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isOwnerNodeEvent(javafx.event.Event arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: javafx.stage.PopupWindow.getOwnerNode, javafx.event.Event.getTarget, javafx.scene.Node.getParent
        // Доступ к полям: javafx.stage.PopupWindow$PopupEventRedirector.popupWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
