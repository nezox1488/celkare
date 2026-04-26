package com.sun.glass.ui;

// Декомпилировано с демаппингом из: com/sun/glass/ui/View.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class View {

    // ========== ПОЛЯ ==========
    public static final int GESTURE_NO_VALUE = 2147483647;
    public static final double GESTURE_NO_DOUBLE_VALUE = NaN;
    public static final byte IME_ATTR_INPUT = 0;
    public static final byte IME_ATTR_TARGET_CONVERTED = 1;
    public static final byte IME_ATTR_CONVERTED = 2;
    public static final byte IME_ATTR_TARGET_NOTCONVERTED = 3;
    public static final byte IME_ATTR_INPUT_ERROR = 4;
    static final boolean accessible;
    private volatile long ptr;
    private com.sun.glass.ui.Window window;
    private com.sun.glass.ui.View$EventHandler eventHandler;
    private int width;
    private int height;
    private boolean isValid;
    private boolean isVisible;
    private boolean inFullscreen;
    private static java.lang.ref.WeakReference lastClickedView;
    private static int lastClickedButton;
    private static long lastClickedTime;
    private static int lastClickedX;
    private static int lastClickedY;
    private static int clickCount;
    private static boolean dragProcessed;
    private com.sun.glass.ui.ClipboardAssistance dropSourceAssistant;
    com.sun.glass.ui.ClipboardAssistance dropTargetAssistant;

    // ========== МЕТОДЫ ==========

    public static long getMultiClickTime() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application.staticView_getMultiClickTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int getMultiClickMaxX() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application.staticView_getMultiClickMaxX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getMultiClickMaxY() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application.staticView_getMultiClickMaxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract void _enableInputMethodEvents(long arg0, boolean arg1);

    protected void _finishInputMethodComposition(long arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract long _create(java.util.Map arg0);

    protected View() {
        // Байткод инструкций: 37
        // Строковые константы: "could not create platform view"
        // Вызовы методов: java.lang.Object.<init>, com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application.getDeviceDetails, com.sun.glass.ui.View._create
        // Доступ к полям: com.sun.glass.ui.View.width, com.sun.glass.ui.View.height, com.sun.glass.ui.View.isValid, com.sun.glass.ui.View.isVisible, com.sun.glass.ui.View.inFullscreen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkNotClosed() {
        // Байткод инструкций: 12
        // Строковые константы: "The view has already been clos..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.sun.glass.ui.View.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isClosed() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.View.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract long _getNativeView(long arg0);

    public long getNativeView() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.View.checkNotClosed, com.sun.glass.ui.View._getNativeView
        // Доступ к полям: com.sun.glass.ui.View.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int getNativeRemoteLayerId(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "This operation is not supporte..."
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.glass.ui.Window getWindow() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.View.window
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract int _getX(long arg0);

    public int getX() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.View.checkNotClosed, com.sun.glass.ui.View._getX
        // Доступ к полям: com.sun.glass.ui.View.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract int _getY(long arg0);

    public int getY() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.View.checkNotClosed, com.sun.glass.ui.View._getY
        // Доступ к полям: com.sun.glass.ui.View.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getWidth() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.View.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getHeight() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.View.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract void _setParent(long arg0, long arg1);

    void setWindow(com.sun.glass.ui.Window arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.View.checkNotClosed, com.sun.glass.ui.Window.getNativeHandle, com.sun.glass.ui.View._setParent
        // Доступ к полям: com.sun.glass.ui.View.window, com.sun.glass.ui.View.ptr, com.sun.glass.ui.View.isValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setVisible(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.glass.ui.View.isVisible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract boolean _close(long arg0);

    public void close() {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.View.isInFullscreen, com.sun.glass.ui.View._exitFullscreen, com.sun.glass.ui.View.getWindow, com.sun.glass.ui.Window.setView
        // Доступ к полям: com.sun.glass.ui.View.ptr, com.sun.glass.ui.View.isValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.glass.ui.View$EventHandler getEventHandler() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.View.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setEventHandler(com.sun.glass.ui.View$EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.View.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleViewEvent(long arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.View$EventHandler.handleViewEvent
        // Доступ к полям: com.sun.glass.ui.View.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleKeyEvent(long arg0, int arg1, int arg2, char[] arg3, int arg4) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.glass.ui.View$EventHandler.handleKeyEvent
        // Доступ к полям: com.sun.glass.ui.View.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleMouseEvent(long arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, boolean arg8, boolean arg9) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.glass.ui.View$EventHandler.handleMouseEvent
        // Доступ к полям: com.sun.glass.ui.View.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleMenuEvent(int arg0, int arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.glass.ui.View$EventHandler.handleMenuEvent
        // Доступ к полям: com.sun.glass.ui.View.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleBeginTouchEvent(com.sun.glass.ui.View arg0, long arg1, int arg2, boolean arg3, int arg4) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.glass.ui.View$EventHandler.handleBeginTouchEvent
        // Доступ к полям: com.sun.glass.ui.View.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleNextTouchEvent(com.sun.glass.ui.View arg0, long arg1, int arg2, long arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.glass.ui.View$EventHandler.handleNextTouchEvent
        // Доступ к полям: com.sun.glass.ui.View.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleEndTouchEvent(com.sun.glass.ui.View arg0, long arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.glass.ui.View$EventHandler.handleEndTouchEvent
        // Доступ к полям: com.sun.glass.ui.View.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleScrollGestureEvent(com.sun.glass.ui.View arg0, long arg1, int arg2, int arg3, boolean arg4, boolean arg5, int arg6, int arg7, int arg8, int arg9, int arg10, double arg11, double arg12, double arg13, double arg14, double arg15, double arg16) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.glass.ui.View$EventHandler.handleScrollGestureEvent
        // Доступ к полям: com.sun.glass.ui.View.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleZoomGestureEvent(com.sun.glass.ui.View arg0, long arg1, int arg2, int arg3, boolean arg4, boolean arg5, int arg6, int arg7, int arg8, int arg9, double arg10, double arg11, double arg12, double arg13) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.glass.ui.View$EventHandler.handleZoomGestureEvent
        // Доступ к полям: com.sun.glass.ui.View.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleRotateGestureEvent(com.sun.glass.ui.View arg0, long arg1, int arg2, int arg3, boolean arg4, boolean arg5, int arg6, int arg7, int arg8, int arg9, double arg10, double arg11) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.glass.ui.View$EventHandler.handleRotateGestureEvent
        // Доступ к полям: com.sun.glass.ui.View.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleSwipeGestureEvent(com.sun.glass.ui.View arg0, long arg1, int arg2, int arg3, boolean arg4, boolean arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.glass.ui.View$EventHandler.handleSwipeGestureEvent
        // Доступ к полям: com.sun.glass.ui.View.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleInputMethodEvent(long arg0, java.lang.String arg1, int[] arg2, int[] arg3, byte[] arg4, int arg5, int arg6) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.glass.ui.View$EventHandler.handleInputMethodEvent
        // Доступ к полям: com.sun.glass.ui.View.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enableInputMethodEvents(boolean arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.View.checkNotClosed, com.sun.glass.ui.View._enableInputMethodEvents
        // Доступ к полям: com.sun.glass.ui.View.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void finishInputMethodComposition() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.View.checkNotClosed, com.sun.glass.ui.View._finishInputMethodComposition
        // Доступ к полям: com.sun.glass.ui.View.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private double[] getInputMethodCandidatePos(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.View$EventHandler.getInputMethodCandidatePos
        // Доступ к полям: com.sun.glass.ui.View.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void handleDragStart(int arg0, int arg1, int arg2, int arg3, int arg4, com.sun.glass.ui.ClipboardAssistance arg5) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.glass.ui.View$EventHandler.handleDragStart
        // Доступ к полям: com.sun.glass.ui.View.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleDragEnd(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.glass.ui.View$EventHandler.handleDragEnd
        // Доступ к полям: com.sun.glass.ui.View.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int handleDragEnter(int arg0, int arg1, int arg2, int arg3, int arg4, com.sun.glass.ui.ClipboardAssistance arg5) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.glass.ui.View$EventHandler.handleDragEnter
        // Доступ к полям: com.sun.glass.ui.View.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int handleDragOver(int arg0, int arg1, int arg2, int arg3, int arg4, com.sun.glass.ui.ClipboardAssistance arg5) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.glass.ui.View$EventHandler.handleDragOver
        // Доступ к полям: com.sun.glass.ui.View.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void handleDragLeave(com.sun.glass.ui.ClipboardAssistance arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.glass.ui.View$EventHandler.handleDragLeave
        // Доступ к полям: com.sun.glass.ui.View.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int handleDragDrop(int arg0, int arg1, int arg2, int arg3, int arg4, com.sun.glass.ui.ClipboardAssistance arg5) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.glass.ui.View$EventHandler.handleDragDrop
        // Доступ к полям: com.sun.glass.ui.View.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract void _scheduleRepaint(long arg0);

    public void scheduleRepaint() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.View.checkNotClosed, com.sun.glass.ui.View._scheduleRepaint
        // Доступ к полям: com.sun.glass.ui.View.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void _begin(long arg0);

    public void lock() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.glass.ui.View.checkNotClosed, com.sun.glass.ui.View._begin
        // Доступ к полям: com.sun.glass.ui.View.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void _end(long arg0);

    public void unlock() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.glass.ui.View.checkNotClosed, com.sun.glass.ui.View._end
        // Доступ к полям: com.sun.glass.ui.View.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract int _getNativeFrameBuffer(long arg0);

    public int getNativeFrameBuffer() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.View._getNativeFrameBuffer
        // Доступ к полям: com.sun.glass.ui.View.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract void _uploadPixels(long arg0, com.sun.glass.ui.Pixels arg1);

    public void uploadPixels(com.sun.glass.ui.Pixels arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.View.checkNotClosed, com.sun.glass.ui.View.lock, com.sun.glass.ui.View._uploadPixels, com.sun.glass.ui.View.unlock
        // Доступ к полям: com.sun.glass.ui.View.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract boolean _enterFullscreen(long arg0, boolean arg1, boolean arg2, boolean arg3);

    public boolean enterFullscreen(boolean arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.View.checkNotClosed, com.sun.glass.ui.View._enterFullscreen
        // Доступ к полям: com.sun.glass.ui.View.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract void _exitFullscreen(long arg0, boolean arg1);

    public void exitFullscreen(boolean arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.View.checkNotClosed, com.sun.glass.ui.View._exitFullscreen
        // Доступ к полям: com.sun.glass.ui.View.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isInFullscreen() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.View.inFullscreen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean toggleFullscreen(boolean arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.View.checkNotClosed, com.sun.glass.ui.View.enterFullscreen, com.sun.glass.ui.View.exitFullscreen, com.sun.glass.ui.View._scheduleRepaint
        // Доступ к полям: com.sun.glass.ui.View.inFullscreen, com.sun.glass.ui.View.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void updateLocation() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.View.notifyView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyView(int arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: java.lang.System.nanoTime, com.sun.glass.ui.View.handleViewEvent, com.sun.glass.ui.View.getWindow, com.sun.glass.ui.Window.notifyFullscreen, java.io.PrintStream.println и другие...
        // Доступ к полям: com.sun.glass.ui.View.isValid, com.sun.glass.ui.View.inFullscreen, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyResize(int arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.System.nanoTime, com.sun.glass.ui.View.handleViewEvent
        // Доступ к полям: com.sun.glass.ui.View.width, com.sun.glass.ui.View.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyRepaint(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.View.notifyView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyMenu(int arg0, int arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.View.handleMenuEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyMouse(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, boolean arg7, boolean arg8) {
        // Байткод инструкций: 111
        // Числовые константы: 1000000
        // Вызовы методов: com.sun.glass.ui.Window.handleMouseEvent, java.lang.System.nanoTime, java.lang.ref.WeakReference.get, com.sun.glass.ui.View.getMultiClickTime, java.lang.Math.abs и другие...
        // Доступ к полям: com.sun.glass.ui.View.window, com.sun.glass.ui.View.lastClickedView, com.sun.glass.ui.View.lastClickedButton, com.sun.glass.ui.View.lastClickedTime, com.sun.glass.ui.View.lastClickedX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyScroll(int arg0, int arg1, int arg2, int arg3, double arg4, double arg5, int arg6, int arg7, int arg8, int arg9, int arg10, double arg11, double arg12) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.System.nanoTime, com.sun.glass.ui.View$EventHandler.handleScrollEvent
        // Доступ к полям: com.sun.glass.ui.View.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyKey(int arg0, int arg1, char[] arg2, int arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.System.nanoTime, com.sun.glass.ui.View.handleKeyEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyInputMethod(java.lang.String arg0, int[] arg1, int[] arg2, byte[] arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.System.nanoTime, com.sun.glass.ui.View.handleInputMethodEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected double[] notifyInputMethodCandidatePosRequest(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.glass.ui.View.getInputMethodCandidatePos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void notifyDragStart(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 27
        // Строковые константы: "DND"
        // Вызовы методов: com.sun.glass.ui.View$1.<init>, com.sun.glass.ui.View.handleDragStart, com.sun.glass.ui.ClipboardAssistance.close
        // Доступ к полям: com.sun.glass.ui.View.dropSourceAssistant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyDragEnd(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.glass.ui.View.handleDragEnd, com.sun.glass.ui.ClipboardAssistance.close
        // Доступ к полям: com.sun.glass.ui.View.dropSourceAssistant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int notifyDragEnter(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 17
        // Строковые константы: "DND"
        // Вызовы методов: com.sun.glass.ui.View$2.<init>, com.sun.glass.ui.View.handleDragEnter
        // Доступ к полям: com.sun.glass.ui.View.dropTargetAssistant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int notifyDragOver(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.glass.ui.View.handleDragOver
        // Доступ к полям: com.sun.glass.ui.View.dropTargetAssistant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void notifyDragLeave() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.View.handleDragLeave, com.sun.glass.ui.ClipboardAssistance.close
        // Доступ к полям: com.sun.glass.ui.View.dropTargetAssistant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int notifyDragDrop(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.glass.ui.View.handleDragDrop, com.sun.glass.ui.ClipboardAssistance.close
        // Доступ к полям: com.sun.glass.ui.View.dropTargetAssistant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void notifyBeginTouchEvent(int arg0, boolean arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.System.nanoTime, com.sun.glass.ui.View.handleBeginTouchEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyNextTouchEvent(int arg0, long arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.System.nanoTime, com.sun.glass.ui.View.handleNextTouchEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyEndTouchEvent() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.System.nanoTime, com.sun.glass.ui.View.handleEndTouchEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyScrollGestureEvent(int arg0, int arg1, boolean arg2, boolean arg3, int arg4, int arg5, int arg6, int arg7, int arg8, double arg9, double arg10, double arg11, double arg12, double arg13, double arg14) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.System.nanoTime, com.sun.glass.ui.View.handleScrollGestureEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyZoomGestureEvent(int arg0, int arg1, boolean arg2, boolean arg3, int arg4, int arg5, int arg6, int arg7, double arg8, double arg9, double arg10, double arg11) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.System.nanoTime, com.sun.glass.ui.View.handleZoomGestureEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyRotateGestureEvent(int arg0, int arg1, boolean arg2, boolean arg3, int arg4, int arg5, int arg6, int arg7, double arg8, double arg9) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.System.nanoTime, com.sun.glass.ui.View.handleRotateGestureEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifySwipeGestureEvent(int arg0, int arg1, boolean arg2, boolean arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.System.nanoTime, com.sun.glass.ui.View.handleSwipeGestureEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long getAccessible() {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.View.checkNotClosed, com.sun.glass.ui.View$EventHandler.getSceneAccessible, com.sun.glass.ui.Accessible.setView, com.sun.glass.ui.Accessible.getNativeAccessible
        // Доступ к полям: com.sun.glass.ui.View.accessible, com.sun.glass.ui.View.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static java.lang.Boolean lambda$static$0() {
        // Байткод инструкций: 61
        // Строковые константы: "glass.accessible.force", "os.version", "(\d+)\.\d+.*" и еще 6
        // Вызовы методов: java.lang.System.getProperty, java.lang.Boolean.parseBoolean, java.lang.Boolean.valueOf, com.sun.glass.ui.Platform.determinePlatform, java.lang.String.replaceFirst и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
