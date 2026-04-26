package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/GlassViewEventHandler.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class GlassViewEventHandler extends com.sun.glass.ui.View$EventHandler {

    // ========== ПОЛЯ ==========
    static boolean zoomGestureEnabled;
    static boolean rotateGestureEnabled;
    static boolean scrollGestureEnabled;
    private com.sun.javafx.tk.quantum.ViewScene scene;
    private final com.sun.javafx.tk.quantum.GlassSceneDnDEventHandler dndHandler;
    private final com.sun.javafx.tk.quantum.GestureRecognizers gestures;
    private final com.sun.javafx.tk.quantum.PaintCollector collector;
    private final com.sun.javafx.tk.quantum.GlassViewEventHandler$KeyEventNotification keyNotification;
    private int mouseButtonPressedMask;
    private final com.sun.javafx.tk.quantum.GlassViewEventHandler$MouseEventNotification mouseNotification;
    private com.sun.glass.ui.ClipboardAssistance dropSourceAssistant;
    private final com.sun.javafx.tk.quantum.GlassViewEventHandler$ViewEventNotification viewNotification;

    // ========== МЕТОДЫ ==========

    public GlassViewEventHandler(com.sun.javafx.tk.quantum.ViewScene arg0) {
        // Байткод инструкций: 86
        // Вызовы методов: com.sun.glass.ui.View$EventHandler.<init>, com.sun.javafx.tk.quantum.PaintCollector.getInstance, com.sun.javafx.tk.quantum.GlassViewEventHandler$KeyEventNotification.<init>, com.sun.javafx.tk.quantum.GlassViewEventHandler$MouseEventNotification.<init>, com.sun.javafx.tk.quantum.GlassViewEventHandler$ViewEventNotification.<init> и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.collector, com.sun.javafx.tk.quantum.GlassViewEventHandler.keyNotification, com.sun.javafx.tk.quantum.GlassViewEventHandler.mouseButtonPressedMask, com.sun.javafx.tk.quantum.GlassViewEventHandler.mouseNotification, com.sun.javafx.tk.quantum.GlassViewEventHandler.viewNotification
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean allowableFullScreenKeys(int arg0) {
        // Байткод инструкций: 8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean checkFullScreenKeyEvent(int arg0, int arg1, char[] arg2, int arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getWindowStage, com.sun.javafx.tk.quantum.WindowStage.isTrustedFullScreen, com.sun.javafx.tk.quantum.GlassViewEventHandler.allowableFullScreenKeys
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static javafx.event.EventType keyEventType(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.PrintStream.println
        // Доступ к полям: javafx.scene.input.KeyEvent.KEY_PRESSED, javafx.scene.input.KeyEvent.KEY_RELEASED, javafx.scene.input.KeyEvent.KEY_TYPED, com.sun.javafx.tk.quantum.QuantumToolkit.verbose, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void handleKeyEvent(com.sun.glass.ui.View arg0, long arg1, int arg2, int arg3, char[] arg4, int arg5) {
        // Байткод инструкций: 29
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.runWithoutRenderLock
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.keyNotification, com.sun.javafx.tk.quantum.GlassViewEventHandler$KeyEventNotification.view, com.sun.javafx.tk.quantum.GlassViewEventHandler$KeyEventNotification.time, com.sun.javafx.tk.quantum.GlassViewEventHandler$KeyEventNotification.type, com.sun.javafx.tk.quantum.GlassViewEventHandler$KeyEventNotification.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static javafx.event.EventType mouseEventType(int arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "WHEEL event cannot be translat..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.io.PrintStream.println
        // Доступ к полям: javafx.scene.input.MouseEvent.MOUSE_PRESSED, javafx.scene.input.MouseEvent.MOUSE_RELEASED, javafx.scene.input.MouseEvent.MOUSE_ENTERED, javafx.scene.input.MouseEvent.MOUSE_EXITED, javafx.scene.input.MouseEvent.MOUSE_MOVED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.scene.input.MouseButton mouseEventButton(int arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: javafx.scene.input.MouseButton.PRIMARY, javafx.scene.input.MouseButton.SECONDARY, javafx.scene.input.MouseButton.MIDDLE, javafx.scene.input.MouseButton.BACK, javafx.scene.input.MouseButton.FORWARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void handleMouseEvent(com.sun.glass.ui.View arg0, long arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, boolean arg9, boolean arg10) {
        // Байткод инструкций: 49
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.runWithoutRenderLock
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.mouseNotification, com.sun.javafx.tk.quantum.GlassViewEventHandler$MouseEventNotification.view, com.sun.javafx.tk.quantum.GlassViewEventHandler$MouseEventNotification.time, com.sun.javafx.tk.quantum.GlassViewEventHandler$MouseEventNotification.type, com.sun.javafx.tk.quantum.GlassViewEventHandler$MouseEventNotification.button
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleMenuEvent(com.sun.glass.ui.View arg0, int arg1, int arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 56
        // Строковые константы: "MENU_EVENT"
        // Вызовы методов: com.sun.javafx.logging.PulseLogger.newInput, com.sun.javafx.tk.quantum.ViewScene.getWindowStage, com.sun.javafx.tk.quantum.WindowStage.setInAllowedEventHandler, com.sun.javafx.tk.quantum.QuantumToolkit.runWithoutRenderLock и другие...
        // Доступ к полям: com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED, com.sun.javafx.tk.quantum.GlassViewEventHandler.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleScrollEvent(com.sun.glass.ui.View arg0, long arg1, int arg2, int arg3, int arg4, int arg5, double arg6, double arg7, int arg8, int arg9, int arg10, int arg11, int arg12, double arg13, double arg14) {
        // Байткод инструкций: 64
        // Строковые константы: "SCROLL_EVENT"
        // Вызовы методов: com.sun.javafx.logging.PulseLogger.newInput, com.sun.javafx.tk.quantum.ViewScene.getWindowStage, com.sun.javafx.tk.quantum.WindowStage.setInAllowedEventHandler, com.sun.javafx.tk.quantum.QuantumToolkit.runWithoutRenderLock и другие...
        // Доступ к полям: com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED, com.sun.javafx.tk.quantum.GlassViewEventHandler.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static byte inputMethodEventAttrValue(int arg0, int[] arg1, byte[] arg2) {
        // Байткод инструкций: 33
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static javafx.collections.ObservableList inputMethodEventComposed(java.lang.String arg0, int arg1, int[] arg2, int[] arg3, byte[] arg4) {
        // Байткод инструкций: 84
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassViewEventHandler$1.<init>, java.lang.String.length, java.lang.String.substring, javafx.scene.input.InputMethodTextRun.<init>, javafx.collections.ObservableList.add и другие...
        // Доступ к полям: javafx.scene.input.InputMethodHighlight.UNSELECTED_RAW, javafx.scene.input.InputMethodHighlight.SELECTED_CONVERTED, javafx.scene.input.InputMethodHighlight.UNSELECTED_CONVERTED, javafx.scene.input.InputMethodHighlight.SELECTED_RAW
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void handleInputMethodEvent(long arg0, java.lang.String arg1, int[] arg2, int[] arg3, byte[] arg4, int arg5, int arg6) {
        // Байткод инструкций: 56
        // Строковые константы: "INPUT_METHOD_EVENT"
        // Вызовы методов: com.sun.javafx.logging.PulseLogger.newInput, com.sun.javafx.tk.quantum.ViewScene.getWindowStage, com.sun.javafx.tk.quantum.WindowStage.setInAllowedEventHandler, com.sun.javafx.tk.quantum.QuantumToolkit.runWithoutRenderLock и другие...
        // Доступ к полям: com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED, com.sun.javafx.tk.quantum.GlassViewEventHandler.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double[] getInputMethodCandidatePos(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.input.InputMethodRequests.getTextLocation, javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.scene, com.sun.javafx.tk.quantum.ViewScene.inputMethodRequests
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.scene.input.TransferMode actionToTransferMode(int arg0) {
        // Байткод инструкций: 53
        // Числовые константы: 1073741825, 1073741826, 1073741824
        // Вызовы методов: java.lang.Integer.toHexString, java.io.PrintStream.println и другие...
        // Доступ к полям: javafx.scene.input.TransferMode.COPY, javafx.scene.input.TransferMode.MOVE, javafx.scene.input.TransferMode.LINK, com.sun.javafx.tk.quantum.QuantumToolkit.verbose, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int transferModeToAction(javafx.scene.input.TransferMode arg0) {
        // Байткод инструкций: 22
        // Числовые константы: 1073741824
        // Вызовы методов: javafx.scene.input.TransferMode.ordinal
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler$2.$SwitchMap$javafx$scene$input$TransferMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int handleDragEnter(com.sun.glass.ui.View arg0, int arg1, int arg2, int arg3, int arg4, int arg5, com.sun.glass.ui.ClipboardAssistance arg6) {
        // Байткод инструкций: 36
        // Строковые константы: "DRAG_ENTER"
        // Вызовы методов: com.sun.javafx.logging.PulseLogger.newInput, com.sun.javafx.tk.quantum.QuantumToolkit.runWithoutRenderLock, com.sun.javafx.tk.quantum.GlassViewEventHandler.transferModeToAction
        // Доступ к полям: com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void handleDragLeave(com.sun.glass.ui.View arg0, com.sun.glass.ui.ClipboardAssistance arg1) {
        // Байткод инструкций: 27
        // Строковые константы: "DRAG_LEAVE"
        // Вызовы методов: com.sun.javafx.logging.PulseLogger.newInput, com.sun.javafx.tk.quantum.QuantumToolkit.runWithoutRenderLock
        // Доступ к полям: com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int handleDragDrop(com.sun.glass.ui.View arg0, int arg1, int arg2, int arg3, int arg4, int arg5, com.sun.glass.ui.ClipboardAssistance arg6) {
        // Байткод инструкций: 36
        // Строковые константы: "DRAG_DROP"
        // Вызовы методов: com.sun.javafx.logging.PulseLogger.newInput, com.sun.javafx.tk.quantum.QuantumToolkit.runWithoutRenderLock, com.sun.javafx.tk.quantum.GlassViewEventHandler.transferModeToAction
        // Доступ к полям: com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int handleDragOver(com.sun.glass.ui.View arg0, int arg1, int arg2, int arg3, int arg4, int arg5, com.sun.glass.ui.ClipboardAssistance arg6) {
        // Байткод инструкций: 36
        // Строковые константы: "DRAG_OVER"
        // Вызовы методов: com.sun.javafx.logging.PulseLogger.newInput, com.sun.javafx.tk.quantum.QuantumToolkit.runWithoutRenderLock, com.sun.javafx.tk.quantum.GlassViewEventHandler.transferModeToAction
        // Доступ к полям: com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void handleDragStart(com.sun.glass.ui.View arg0, int arg1, int arg2, int arg3, int arg4, int arg5, com.sun.glass.ui.ClipboardAssistance arg6) {
        // Байткод инструкций: 37
        // Строковые константы: "DRAG_START"
        // Вызовы методов: com.sun.javafx.logging.PulseLogger.newInput, com.sun.javafx.tk.quantum.QuantumToolkit.runWithoutRenderLock
        // Доступ к полям: com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED, com.sun.javafx.tk.quantum.GlassViewEventHandler.dropSourceAssistant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleDragEnd(com.sun.glass.ui.View arg0, int arg1) {
        // Байткод инструкций: 27
        // Строковые константы: "DRAG_END"
        // Вызовы методов: com.sun.javafx.logging.PulseLogger.newInput, com.sun.javafx.tk.quantum.QuantumToolkit.runWithoutRenderLock
        // Доступ к полям: com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleViewEvent(com.sun.glass.ui.View arg0, long arg1, int arg2) {
        // Байткод инструкций: 42
        // Вызовы методов: com.sun.glass.events.ViewEvent.getTypeString, com.sun.javafx.logging.PulseLogger.newInput, com.sun.javafx.tk.quantum.QuantumToolkit.runWithoutRenderLock
        // Доступ к полям: com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED, com.sun.javafx.tk.quantum.GlassViewEventHandler.viewNotification, com.sun.javafx.tk.quantum.GlassViewEventHandler$ViewEventNotification.view, com.sun.javafx.tk.quantum.GlassViewEventHandler$ViewEventNotification.time, com.sun.javafx.tk.quantum.GlassViewEventHandler$ViewEventNotification.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleScrollGestureEvent(com.sun.glass.ui.View arg0, long arg1, int arg2, int arg3, boolean arg4, boolean arg5, int arg6, int arg7, int arg8, int arg9, int arg10, double arg11, double arg12, double arg13, double arg14, double arg15, double arg16) {
        // Байткод инструкций: 66
        // Строковые константы: "SCROLL_GESTURE_EVENT"
        // Вызовы методов: com.sun.javafx.logging.PulseLogger.newInput, com.sun.javafx.tk.quantum.ViewScene.getWindowStage, com.sun.javafx.tk.quantum.WindowStage.setInAllowedEventHandler, com.sun.javafx.tk.quantum.QuantumToolkit.runWithoutRenderLock и другие...
        // Доступ к полям: com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED, com.sun.javafx.tk.quantum.GlassViewEventHandler.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleZoomGestureEvent(com.sun.glass.ui.View arg0, long arg1, int arg2, int arg3, boolean arg4, boolean arg5, int arg6, int arg7, int arg8, int arg9, double arg10, double arg11, double arg12, double arg13) {
        // Байткод инструкций: 61
        // Строковые константы: "ZOOM_GESTURE_EVENT"
        // Вызовы методов: com.sun.javafx.logging.PulseLogger.newInput, com.sun.javafx.tk.quantum.ViewScene.getWindowStage, com.sun.javafx.tk.quantum.WindowStage.setInAllowedEventHandler, com.sun.javafx.tk.quantum.QuantumToolkit.runWithoutRenderLock и другие...
        // Доступ к полям: com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED, com.sun.javafx.tk.quantum.GlassViewEventHandler.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleRotateGestureEvent(com.sun.glass.ui.View arg0, long arg1, int arg2, int arg3, boolean arg4, boolean arg5, int arg6, int arg7, int arg8, int arg9, double arg10, double arg11) {
        // Байткод инструкций: 61
        // Строковые константы: "ROTATE_GESTURE_EVENT"
        // Вызовы методов: com.sun.javafx.logging.PulseLogger.newInput, com.sun.javafx.tk.quantum.ViewScene.getWindowStage, com.sun.javafx.tk.quantum.WindowStage.setInAllowedEventHandler, com.sun.javafx.tk.quantum.QuantumToolkit.runWithoutRenderLock и другие...
        // Доступ к полям: com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED, com.sun.javafx.tk.quantum.GlassViewEventHandler.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleSwipeGestureEvent(com.sun.glass.ui.View arg0, long arg1, int arg2, int arg3, boolean arg4, boolean arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11) {
        // Байткод инструкций: 59
        // Строковые константы: "SWIPE_EVENT"
        // Вызовы методов: com.sun.javafx.logging.PulseLogger.newInput, com.sun.javafx.tk.quantum.ViewScene.getWindowStage, com.sun.javafx.tk.quantum.WindowStage.setInAllowedEventHandler, com.sun.javafx.tk.quantum.QuantumToolkit.runWithoutRenderLock и другие...
        // Доступ к полям: com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED, com.sun.javafx.tk.quantum.GlassViewEventHandler.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleBeginTouchEvent(com.sun.glass.ui.View arg0, long arg1, int arg2, boolean arg3, int arg4) {
        // Байткод инструкций: 61
        // Строковые константы: "BEGIN_TOUCH_EVENT"
        // Вызовы методов: com.sun.javafx.logging.PulseLogger.newInput, com.sun.javafx.tk.quantum.ViewScene.getWindowStage, com.sun.javafx.tk.quantum.WindowStage.setInAllowedEventHandler, com.sun.javafx.tk.quantum.QuantumToolkit.runWithoutRenderLock, com.sun.javafx.tk.quantum.GestureRecognizers.notifyBeginTouchEvent и другие...
        // Доступ к полям: com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED, com.sun.javafx.tk.quantum.GlassViewEventHandler.scene, com.sun.javafx.tk.quantum.GlassViewEventHandler.gestures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleNextTouchEvent(com.sun.glass.ui.View arg0, long arg1, int arg2, long arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 67
        // Строковые константы: "NEXT_TOUCH_EVENT"
        // Вызовы методов: com.sun.javafx.logging.PulseLogger.newInput, com.sun.javafx.tk.quantum.ViewScene.getWindowStage, com.sun.javafx.tk.quantum.WindowStage.setInAllowedEventHandler, com.sun.javafx.tk.quantum.QuantumToolkit.runWithoutRenderLock, com.sun.javafx.tk.quantum.GestureRecognizers.notifyNextTouchEvent и другие...
        // Доступ к полям: com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED, com.sun.javafx.tk.quantum.GlassViewEventHandler.scene, com.sun.javafx.tk.quantum.GlassViewEventHandler.gestures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleEndTouchEvent(com.sun.glass.ui.View arg0, long arg1) {
        // Байткод инструкций: 54
        // Строковые константы: "END_TOUCH_EVENT"
        // Вызовы методов: com.sun.javafx.logging.PulseLogger.newInput, com.sun.javafx.tk.quantum.ViewScene.getWindowStage, com.sun.javafx.tk.quantum.WindowStage.setInAllowedEventHandler, com.sun.javafx.tk.quantum.QuantumToolkit.runWithoutRenderLock, com.sun.javafx.tk.quantum.GestureRecognizers.notifyEndTouchEvent и другие...
        // Доступ к полям: com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED, com.sun.javafx.tk.quantum.GlassViewEventHandler.scene, com.sun.javafx.tk.quantum.GlassViewEventHandler.gestures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.glass.ui.Accessible getSceneAccessible() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.tk.TKSceneListener.getSceneAccessible
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.scene, com.sun.javafx.tk.quantum.ViewScene.sceneListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$handleEndTouchEvent$29() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$handleEndTouchEvent$28() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.TKSceneListener.touchEventEnd
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.scene, com.sun.javafx.tk.quantum.ViewScene.sceneListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$handleNextTouchEvent$27(int arg0, com.sun.glass.ui.View arg1, long arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$handleNextTouchEvent$26(int arg0, com.sun.glass.ui.View arg1, long arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 123
        // Вызовы методов: java.lang.RuntimeException.<init>, com.sun.glass.ui.View.getWindow, com.sun.glass.ui.Window.getPlatformScaleX, com.sun.glass.ui.Window.getPlatformScaleY, com.sun.glass.ui.Window.getScreen и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.scene, com.sun.javafx.tk.quantum.ViewScene.sceneListener, javafx.scene.input.TouchPoint$State.PRESSED, javafx.scene.input.TouchPoint$State.MOVED, javafx.scene.input.TouchPoint$State.STATIONARY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$handleBeginTouchEvent$25(long arg0, int arg1, boolean arg2, int arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$handleBeginTouchEvent$24(long arg0, int arg1, boolean arg2, int arg3) {
        // Байткод инструкций: 50
        // Вызовы методов: com.sun.javafx.tk.TKSceneListener.touchEventBegin
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.scene, com.sun.javafx.tk.quantum.ViewScene.sceneListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$handleSwipeGestureEvent$23(int arg0, com.sun.glass.ui.View arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, boolean arg8) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$handleSwipeGestureEvent$22(int arg0, com.sun.glass.ui.View arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, boolean arg8) {
        // Байткод инструкций: 188
        // Числовые константы: 2147483647, NaN, 2147483647, NaN, 2147483647 и еще 3
        // Вызовы методов: java.lang.RuntimeException.<init>, com.sun.glass.ui.View.getWindow, com.sun.glass.ui.Window.getPlatformScaleX, com.sun.glass.ui.Window.getPlatformScaleY, com.sun.glass.ui.Window.getScreen и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.scene, com.sun.javafx.tk.quantum.ViewScene.sceneListener, javafx.scene.input.SwipeEvent.SWIPE_UP, javafx.scene.input.SwipeEvent.SWIPE_DOWN, javafx.scene.input.SwipeEvent.SWIPE_LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$handleRotateGestureEvent$21(int arg0, com.sun.glass.ui.View arg1, double arg2, double arg3, int arg4, int arg5, int arg6, int arg7, int arg8, boolean arg9, boolean arg10) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$handleRotateGestureEvent$20(int arg0, com.sun.glass.ui.View arg1, double arg2, double arg3, int arg4, int arg5, int arg6, int arg7, int arg8, boolean arg9, boolean arg10) {
        // Байткод инструкций: 186
        // Числовые константы: 2147483647, NaN, 2147483647, NaN, 2147483647 и еще 3
        // Вызовы методов: java.lang.RuntimeException.<init>, com.sun.glass.ui.View.getWindow, com.sun.glass.ui.Window.getPlatformScaleX, com.sun.glass.ui.Window.getPlatformScaleY, com.sun.glass.ui.Window.getScreen и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.scene, com.sun.javafx.tk.quantum.ViewScene.sceneListener, javafx.scene.input.RotateEvent.ROTATION_STARTED, javafx.scene.input.RotateEvent.ROTATE, javafx.scene.input.RotateEvent.ROTATION_FINISHED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$handleZoomGestureEvent$19(int arg0, com.sun.glass.ui.View arg1, double arg2, double arg3, int arg4, int arg5, int arg6, int arg7, int arg8, boolean arg9, boolean arg10) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$handleZoomGestureEvent$18(int arg0, com.sun.glass.ui.View arg1, double arg2, double arg3, int arg4, int arg5, int arg6, int arg7, int arg8, boolean arg9, boolean arg10) {
        // Байткод инструкций: 186
        // Числовые константы: 2147483647, NaN, 2147483647, NaN, 2147483647 и еще 3
        // Вызовы методов: java.lang.RuntimeException.<init>, com.sun.glass.ui.View.getWindow, com.sun.glass.ui.Window.getPlatformScaleX, com.sun.glass.ui.Window.getPlatformScaleY, com.sun.glass.ui.Window.getScreen и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.scene, com.sun.javafx.tk.quantum.ViewScene.sceneListener, javafx.scene.input.ZoomEvent.ZOOM_STARTED, javafx.scene.input.ZoomEvent.ZOOM, javafx.scene.input.ZoomEvent.ZOOM_FINISHED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$handleScrollGestureEvent$17(int arg0, com.sun.glass.ui.View arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, boolean arg14, boolean arg15) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$handleScrollGestureEvent$16(int arg0, com.sun.glass.ui.View arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, boolean arg14, boolean arg15) {
        // Байткод инструкций: 203
        // Числовые константы: 2147483647, NaN, 2147483647, NaN, 2147483647 и еще 3
        // Вызовы методов: java.lang.RuntimeException.<init>, com.sun.glass.ui.View.getWindow, com.sun.glass.ui.Window.getPlatformScaleX, com.sun.glass.ui.Window.getPlatformScaleY, com.sun.glass.ui.Window.getScreen и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.scene, com.sun.javafx.tk.quantum.ViewScene.sceneListener, javafx.scene.input.ScrollEvent.SCROLL_STARTED, javafx.scene.input.ScrollEvent.SCROLL, javafx.scene.input.ScrollEvent.SCROLL_FINISHED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$handleViewEvent$15() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.viewNotification, com.sun.javafx.tk.quantum.GlassViewEventHandler.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object lambda$handleDragEnd$14(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassViewEventHandler.actionToTransferMode, com.sun.javafx.tk.quantum.GlassSceneDnDEventHandler.handleDragEnd
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.dndHandler, com.sun.javafx.tk.quantum.GlassViewEventHandler.dropSourceAssistant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object lambda$handleDragStart$13(int arg0, int arg1, int arg2, int arg3, int arg4, com.sun.glass.ui.ClipboardAssistance arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassSceneDnDEventHandler.handleDragStart
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.dndHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.input.TransferMode lambda$handleDragOver$12(int arg0, int arg1, int arg2, int arg3, int arg4, com.sun.glass.ui.ClipboardAssistance arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassViewEventHandler.actionToTransferMode, com.sun.javafx.tk.quantum.GlassSceneDnDEventHandler.handleDragOver
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.dndHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.input.TransferMode lambda$handleDragDrop$11(int arg0, int arg1, int arg2, int arg3, int arg4, com.sun.glass.ui.ClipboardAssistance arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassViewEventHandler.actionToTransferMode, com.sun.javafx.tk.quantum.GlassSceneDnDEventHandler.handleDragDrop
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.dndHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object lambda$handleDragLeave$10(com.sun.glass.ui.ClipboardAssistance arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassSceneDnDEventHandler.handleDragLeave
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.dndHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.input.TransferMode lambda$handleDragEnter$9(int arg0, int arg1, int arg2, int arg3, int arg4, com.sun.glass.ui.ClipboardAssistance arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassViewEventHandler.actionToTransferMode, com.sun.javafx.tk.quantum.GlassSceneDnDEventHandler.handleDragEnter
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.dndHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$handleInputMethodEvent$8(java.lang.String arg0, int arg1, int[] arg2, int[] arg3, byte[] arg4, int arg5) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$handleInputMethodEvent$7(java.lang.String arg0, int arg1, int[] arg2, int[] arg3, byte[] arg4, int arg5) {
        // Байткод инструкций: 37
        // Строковые константы: ""
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassViewEventHandler.inputMethodEventComposed, java.lang.String.substring, com.sun.javafx.tk.TKSceneListener.inputMethodEvent
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.scene, com.sun.javafx.tk.quantum.ViewScene.sceneListener, javafx.scene.input.InputMethodEvent.INPUT_METHOD_TEXT_CHANGED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$handleScrollEvent$6(com.sun.glass.ui.View arg0, double arg1, double arg2, double arg3, double arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$handleScrollEvent$5(com.sun.glass.ui.View arg0, double arg1, double arg2, double arg3, double arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13) {
        // Байткод инструкций: 149
        // Вызовы методов: com.sun.glass.ui.View.getWindow, com.sun.glass.ui.Window.getPlatformScaleX, com.sun.glass.ui.Window.getPlatformScaleY, com.sun.glass.ui.Window.getScreen, com.sun.glass.ui.Screen.getPlatformX и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.scene, com.sun.javafx.tk.quantum.ViewScene.sceneListener, javafx.scene.input.ScrollEvent.SCROLL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$handleMenuEvent$4(com.sun.glass.ui.View arg0, int arg1, int arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$handleMenuEvent$3(com.sun.glass.ui.View arg0, int arg1, int arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 96
        // Вызовы методов: com.sun.glass.ui.View.getWindow, com.sun.glass.ui.Window.getPlatformScaleX, com.sun.glass.ui.Window.getPlatformScaleY, com.sun.glass.ui.Window.getScreen, com.sun.glass.ui.Screen.getPlatformX и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.scene, com.sun.javafx.tk.quantum.ViewScene.sceneListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$handleMouseEvent$2() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.mouseNotification, com.sun.javafx.tk.quantum.GlassViewEventHandler.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$handleKeyEvent$1() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.keyNotification, com.sun.javafx.tk.quantum.GlassViewEventHandler.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Void lambda$static$0() {
        // Байткод инструкций: 20
        // Строковые константы: "com.sun.javafx.gestures.zoom", "false", "com.sun.javafx.gestures.rotate" и еще 3
        // Вызовы методов: java.lang.System.getProperty, java.lang.Boolean.valueOf, java.lang.Boolean.booleanValue
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassViewEventHandler.zoomGestureEnabled, com.sun.javafx.tk.quantum.GlassViewEventHandler.rotateGestureEnabled, com.sun.javafx.tk.quantum.GlassViewEventHandler.scrollGestureEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
