package com.sun.glass.ui;

// Декомпилировано с демаппингом из: com/sun/glass/ui/Window.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Window {

    // ========== ПОЛЯ ==========
    private long ptr;
    private volatile long delegatePtr;
    private static final java.util.LinkedList visibleWindows;
    public static final int UNTITLED = 0;
    public static final int TITLED = 1;
    public static final int TRANSPARENT = 2;
    public static final int NORMAL = 0;
    public static final int UTILITY = 4;
    public static final int POPUP = 8;
    public static final int CLOSABLE = 16;
    public static final int MINIMIZABLE = 32;
    public static final int MAXIMIZABLE = 64;
    public static final int RIGHT_TO_LEFT = 128;
    public static final int UNIFIED = 256;
    public static final int MODAL = 512;
    private final com.sun.glass.ui.Window owner;
    private final long parent;
    private final int styleMask;
    private final boolean isDecorated;
    private boolean shouldStartUndecoratedMove;
    protected com.sun.glass.ui.View view;
    protected com.sun.glass.ui.Screen screen;
    private com.sun.glass.ui.MenuBar menubar;
    private java.lang.String title;
    private com.sun.glass.ui.Window$UndecoratedMoveResizeHelper helper;
    private int state;
    private int level;
    protected int x;
    protected int y;
    protected int width;
    protected int height;
    private float alpha;
    protected float platformScaleX;
    protected float platformScaleY;
    private float outputScaleX;
    private float outputScaleY;
    private float renderScaleX;
    private float renderScaleY;
    private boolean appletMode;
    private com.sun.glass.ui.Timer embeddedLocationTimer;
    private int lastKnownEmbeddedX;
    private int lastKnownEmbeddedY;
    private volatile boolean isResizable;
    private volatile boolean isVisible;
    private volatile boolean isFocused;
    private volatile boolean isFocusable;
    private volatile boolean isModal;
    private volatile int disableCount;
    private int minimumWidth;
    private int minimumHeight;
    private int maximumWidth;
    private int maximumHeight;
    private com.sun.glass.ui.Window$EventHandler eventHandler;

    // ========== МЕТОДЫ ==========

    public static synchronized java.util.List getWindows() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.util.Collections.unmodifiableList
        // Доступ к полям: com.sun.glass.ui.Window.visibleWindows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List getWindowsClone() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.util.LinkedList.clone
        // Доступ к полям: com.sun.glass.ui.Window.visibleWindows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static void add(com.sun.glass.ui.Window arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.LinkedList.add
        // Доступ к полям: com.sun.glass.ui.Window.visibleWindows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static void addFirst(com.sun.glass.ui.Window arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.LinkedList.addFirst
        // Доступ к полям: com.sun.glass.ui.Window.visibleWindows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static void remove(com.sun.glass.ui.Window arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.LinkedList.remove
        // Доступ к полям: com.sun.glass.ui.Window.visibleWindows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract long _createWindow(long arg0, long arg1, int arg2);

    protected Window(com.sun.glass.ui.Window arg0, com.sun.glass.ui.Screen arg1, int arg2) {
        // Байткод инструкций: 237
        // Строковые константы: "", "The visual kind should be UNTI...", "The functional type should be ..." и еще 1
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: java.lang.Object.<init>, com.sun.glass.ui.Application.checkEventThread, java.lang.RuntimeException.<init>, com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application.supportsUnifiedWindows и другие...
        // Доступ к полям: com.sun.glass.ui.Window.delegatePtr, com.sun.glass.ui.Window.shouldStartUndecoratedMove, com.sun.glass.ui.Window.view, com.sun.glass.ui.Window.screen, com.sun.glass.ui.Window.menubar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract long _createChildWindow(long arg0);

    protected Window(long arg0) {
        // Байткод инструкций: 166
        // Строковые константы: "", "could not create platform wind..."
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: java.lang.Object.<init>, com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window._createChildWindow, java.lang.RuntimeException.<init>, com.sun.glass.ui.Screen.getMainScreen и другие...
        // Доступ к полям: com.sun.glass.ui.Window.delegatePtr, com.sun.glass.ui.Window.shouldStartUndecoratedMove, com.sun.glass.ui.Window.view, com.sun.glass.ui.Window.screen, com.sun.glass.ui.Window.menubar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isClosed() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void checkNotClosed() {
        // Байткод инструкций: 12
        // Строковые константы: "The window has already been cl..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract boolean _close(long arg0);

    public void close() {
        // Байткод инструкций: 39
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window._setView, com.sun.glass.ui.View.setWindow, com.sun.glass.ui.View.close, com.sun.glass.ui.Window._close
        // Доступ к полям: com.sun.glass.ui.Window.view, com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isChild() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getNativeWindow() {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.checkNotClosed
        // Доступ к полям: com.sun.glass.ui.Window.delegatePtr, com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getNativeHandle() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.delegatePtr, com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getRawHandle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.sun.glass.ui.Window getOwner() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.owner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.glass.ui.View getView() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.view
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract boolean _setView(long arg0, com.sun.glass.ui.View arg1);

    public void setView(com.sun.glass.ui.View arg0) {
        // Байткод инструкций: 65
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.checkNotClosed, com.sun.glass.ui.Window.getView, com.sun.glass.ui.View.setWindow, com.sun.glass.ui.View.getWindow и другие...
        // Доступ к полям: com.sun.glass.ui.Window.ptr, com.sun.glass.ui.Window.view, com.sun.glass.ui.Window.isDecorated, com.sun.glass.ui.Window.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.glass.ui.Screen getScreen() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.screen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void setScreen(com.sun.glass.ui.Screen arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Screen.equals, java.lang.System.nanoTime, com.sun.glass.ui.Window$EventHandler.handleScreenChangedEvent
        // Доступ к полям: com.sun.glass.ui.Window.screen, com.sun.glass.ui.Window.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getStyleMask() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.styleMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.glass.ui.MenuBar getMenuBar() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.menubar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract boolean _setMenubar(long arg0, long arg1);

    public void setMenuBar(com.sun.glass.ui.MenuBar arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.checkNotClosed, com.sun.glass.ui.MenuBar.getNativeMenu, com.sun.glass.ui.Window._setMenubar
        // Доступ к полям: com.sun.glass.ui.Window.ptr, com.sun.glass.ui.Window.menubar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDecorated() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.isDecorated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isMinimized() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract boolean _minimize(long arg0, boolean arg1);

    public boolean minimize(boolean arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.checkNotClosed, com.sun.glass.ui.Window._minimize, com.sun.glass.ui.Window.isMinimized
        // Доступ к полям: com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isMaximized() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract boolean _maximize(long arg0, boolean arg1, boolean arg2);

    public boolean maximize(boolean arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.checkNotClosed, com.sun.glass.ui.Window.isMaximized, com.sun.glass.ui.Window._maximize
        // Доступ к полям: com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void notifyScaleChanged(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.glass.ui.Window.notifyRescale
        // Доступ к полям: com.sun.prism.impl.PrismSettings.allowHiDPIScaling, com.sun.glass.ui.Window.platformScaleX, com.sun.glass.ui.Window.platformScaleY, com.sun.glass.ui.Window.outputScaleX, com.sun.glass.ui.Window.outputScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final float getPlatformScaleX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Window.platformScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public final float getPlatformScaleY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Window.platformScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setRenderScaleX(float arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.sun.prism.impl.PrismSettings.allowHiDPIScaling, com.sun.glass.ui.Window.renderScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRenderScaleY(float arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.sun.prism.impl.PrismSettings.allowHiDPIScaling, com.sun.glass.ui.Window.renderScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final float getRenderScaleX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Window.renderScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public final float getRenderScaleY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Window.renderScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getOutputScaleX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Window.outputScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getOutputScaleY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Window.outputScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    protected abstract int _getEmbeddedX(long arg0);

    protected abstract int _getEmbeddedY(long arg0);

    private void checkScreenLocation() {
        // Байткод инструкций: 37
        // Вызовы методов: com.sun.glass.ui.Window._getEmbeddedX, com.sun.glass.ui.Window._getEmbeddedY, java.lang.System.nanoTime, com.sun.glass.ui.Window.handleWindowEvent
        // Доступ к полям: com.sun.glass.ui.Window.ptr, com.sun.glass.ui.Window.x, com.sun.glass.ui.Window.y, com.sun.glass.ui.Window.lastKnownEmbeddedX, com.sun.glass.ui.Window.lastKnownEmbeddedY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getX() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getY() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getWidth() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getHeight() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract void _setBounds(long arg0, int arg1, int arg2, boolean arg3, boolean arg4, int arg5, int arg6, int arg7, int arg8, float arg9, float arg10);

    public void setBounds(float arg0, float arg1, boolean arg2, boolean arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9) {
        // Байткод инструкций: 116
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.checkNotClosed, com.sun.glass.ui.Screen.getPlatformX, com.sun.glass.ui.Screen.getX, java.lang.Math.round и другие...
        // Доступ к полям: com.sun.glass.ui.Window.platformScaleX, com.sun.glass.ui.Window.platformScaleY, com.sun.glass.ui.Window.screen, com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPosition(int arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.checkNotClosed, com.sun.glass.ui.Window._setBounds
        // Доступ к полям: com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSize(int arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.checkNotClosed, com.sun.glass.ui.Window._setBounds
        // Доступ к полям: com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContentSize(int arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.checkNotClosed, com.sun.glass.ui.Window._setBounds
        // Доступ к полям: com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isVisible() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.isVisible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void synthesizeViewMoveEvent() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.glass.ui.Window.getView, com.sun.glass.ui.View.notifyView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract boolean _setVisible(long arg0, boolean arg1);

    public void setVisible(boolean arg0) {
        // Байткод инструкций: 90
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.getView, com.sun.glass.ui.View.setVisible, com.sun.glass.ui.Window._setVisible, com.sun.glass.ui.Window.remove и другие...
        // Доступ к полям: com.sun.glass.ui.Window.isVisible, com.sun.glass.ui.Window.ptr, com.sun.glass.ui.Window.parent, com.sun.glass.ui.Window.embeddedLocationTimer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract boolean _setResizable(long arg0, boolean arg1);

    public boolean setResizable(boolean arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.checkNotClosed, com.sun.glass.ui.Window._setResizable, com.sun.glass.ui.Window.synthesizeViewMoveEvent
        // Доступ к полям: com.sun.glass.ui.Window.isResizable, com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isResizable() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.isResizable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isUnifiedWindow() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.glass.ui.Window.styleMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTransparentWindow() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.glass.ui.Window.styleMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isFocused() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.isFocused
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract boolean _requestFocus(long arg0, int arg1);

    public boolean requestFocus(int arg0) {
        // Байткод инструкций: 52
        // Строковые константы: "Invalid focus event ID for top...", "Invalid focus event ID for chi..."
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.checkNotClosed, com.sun.glass.ui.Window.isChild, java.lang.IllegalArgumentException.<init>, com.sun.glass.ui.Window.isFocused и другие...
        // Доступ к полям: com.sun.glass.ui.Window.isFocusable, com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean requestFocus() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.requestFocus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract void _setFocusable(long arg0, boolean arg1);

    public void setFocusable(boolean arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.checkNotClosed, com.sun.glass.ui.Window.isEnabled, com.sun.glass.ui.Window._setFocusable
        // Доступ к полям: com.sun.glass.ui.Window.isFocusable, com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract boolean _grabFocus(long arg0);

    protected abstract void _ungrabFocus(long arg0);

    public boolean grabFocus() {
        // Байткод инструкций: 17
        // Строковые константы: "The window must be focused whe..."
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.checkNotClosed, com.sun.glass.ui.Window.isFocused, java.lang.IllegalStateException.<init>, com.sun.glass.ui.Window._grabFocus
        // Доступ к полям: com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void ungrabFocus() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.checkNotClosed, com.sun.glass.ui.Window._ungrabFocus
        // Доступ к полям: com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getTitle() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.title
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract boolean _setTitle(long arg0, java.lang.String arg1);

    public void setTitle(java.lang.String arg0) {
        // Байткод инструкций: 24
        // Строковые константы: ""
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.checkNotClosed, java.lang.String.equals, com.sun.glass.ui.Window._setTitle
        // Доступ к полям: com.sun.glass.ui.Window.title, com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void _setLevel(long arg0, int arg1);

    public void setLevel(int arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Level should be in the range [..."
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.checkNotClosed, java.lang.IllegalArgumentException.<init>, com.sun.glass.ui.Window._setLevel
        // Доступ к полям: com.sun.glass.ui.Window.level, com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getLevel() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean isInFullscreen() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.glass.ui.Window.getView, com.sun.glass.ui.View.isInFullscreen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void notifyFullscreen(boolean arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.glass.ui.Window.getAlpha, com.sun.glass.ui.Window._setAlpha, com.sun.glass.ui.Window.setAlpha
        // Доступ к полям: com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void _setAlpha(long arg0, float arg1);

    public void setAlpha(float arg0) {
        // Байткод инструкций: 37
        // Строковые константы: "Alpha should be in the range [..."
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.checkNotClosed, java.lang.IllegalArgumentException.<init>, com.sun.glass.ui.Window.isInFullscreen, com.sun.glass.ui.Window._setAlpha
        // Доступ к полям: com.sun.glass.ui.Window.alpha, com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAlpha() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.alpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean getAppletMode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Window.appletMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setAppletMode(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.glass.ui.Window.appletMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract boolean _setBackground(long arg0, float arg1, float arg2, float arg3);

    public boolean setBackground(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.checkNotClosed, com.sun.glass.ui.Window._setBackground
        // Доступ к полям: com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.disableCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract void _setEnabled(long arg0, boolean arg1);

    public void setEnabled(boolean arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.checkNotClosed, com.sun.glass.ui.Window.isEnabled, com.sun.glass.ui.Window._setEnabled
        // Доступ к полям: com.sun.glass.ui.Window.disableCount, com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMinimumWidth() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.minimumWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMinimumHeight() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.minimumHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaximumWidth() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.maximumWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaximumHeight() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.maximumHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract boolean _setMinimumSize(long arg0, int arg1, int arg2);

    public void setMinimumSize(int arg0, int arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.lang.IllegalArgumentException.<init>, com.sun.glass.ui.Window.checkNotClosed, com.sun.glass.ui.Window._setMinimumSize
        // Доступ к полям: com.sun.glass.ui.Window.ptr, com.sun.glass.ui.Window.minimumWidth, com.sun.glass.ui.Window.minimumHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract boolean _setMaximumSize(long arg0, int arg1, int arg2);

    public void setMaximumSize(int arg0, int arg1) {
        // Байткод инструкций: 45
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.lang.IllegalArgumentException.<init>, com.sun.glass.ui.Window.checkNotClosed, com.sun.glass.ui.Window._setMaximumSize
        // Доступ к полям: com.sun.glass.ui.Window.ptr, com.sun.glass.ui.Window.maximumWidth, com.sun.glass.ui.Window.maximumHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void _setIcon(long arg0, com.sun.glass.ui.Pixels arg1);

    public void setIcon(com.sun.glass.ui.Pixels arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.checkNotClosed, com.sun.glass.ui.Window._setIcon
        // Доступ к полям: com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void _setCursor(long arg0, com.sun.glass.ui.Cursor arg1);

    public void setCursor(com.sun.glass.ui.Cursor arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window._setCursor
        // Доступ к полям: com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void _toFront(long arg0);

    public void toFront() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.checkNotClosed, com.sun.glass.ui.Window._toFront
        // Доступ к полям: com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void _toBack(long arg0);

    public void toBack() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.checkNotClosed, com.sun.glass.ui.Window._toBack
        // Доступ к полям: com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void _enterModal(long arg0);

    public void enterModal() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.glass.ui.Window.checkNotClosed, com.sun.glass.ui.Window._enterModal
        // Доступ к полям: com.sun.glass.ui.Window.isModal, com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void _enterModalWithWindow(long arg0, long arg1);

    public void enterModal(com.sun.glass.ui.Window arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.glass.ui.Window.checkNotClosed, com.sun.glass.ui.Window.getNativeHandle, com.sun.glass.ui.Window._enterModalWithWindow
        // Доступ к полям: com.sun.glass.ui.Window.isModal, com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void _exitModal(long arg0);

    public void exitModal() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.glass.ui.Window.checkNotClosed, com.sun.glass.ui.Window._exitModal
        // Доступ к полям: com.sun.glass.ui.Window.isModal, com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isModal() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Window.isModal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void dispatchNpapiEvent(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "This operation is not supporte..."
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.glass.ui.Window$EventHandler getEventHandler() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setEventHandler(com.sun.glass.ui.Window$EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setShouldStartUndecoratedMove(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Window.shouldStartUndecoratedMove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyClose() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.System.nanoTime, com.sun.glass.ui.Window.handleWindowEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyDestroy() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.System.nanoTime, com.sun.glass.ui.Window.handleWindowEvent, com.sun.glass.ui.Window.setVisible
        // Доступ к полям: com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyMove(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.System.nanoTime, com.sun.glass.ui.Window.handleWindowEvent
        // Доступ к полям: com.sun.glass.ui.Window.x, com.sun.glass.ui.Window.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyRescale() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.System.nanoTime, com.sun.glass.ui.Window.handleWindowEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyMoveToAnotherScreen(com.sun.glass.ui.Screen arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Window.setScreen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setState(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.glass.ui.Window.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyResize(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 50
        // Вызовы методов: com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.updateRectangles, java.lang.System.nanoTime, com.sun.glass.ui.Window.handleWindowEvent
        // Доступ к полям: com.sun.glass.ui.Window.state, com.sun.glass.ui.Window.width, com.sun.glass.ui.Window.height, com.sun.glass.ui.Window.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyFocus(int arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.System.nanoTime, com.sun.glass.ui.Window.handleWindowEvent
        // Доступ к полям: com.sun.glass.ui.Window.isFocused
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyFocusDisabled() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.System.nanoTime, com.sun.glass.ui.Window.handleWindowEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyFocusUngrab() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.System.nanoTime, com.sun.glass.ui.Window.handleWindowEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyDelegatePtr(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.glass.ui.Window.delegatePtr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleWindowEvent(long arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Window$EventHandler.handleWindowEvent
        // Доступ к полям: com.sun.glass.ui.Window.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setUndecoratedMoveRectangle(int arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "Glass Window.setUndecoratedMov..."
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.io.PrintStream.println, java.lang.Thread.dumpStack, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.setMoveRectangle
        // Доступ к полям: com.sun.glass.ui.Window.isDecorated, java.lang.System.err, com.sun.glass.ui.Window.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean shouldStartUndecoratedMove(int arg0, int arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.shouldStartMove
        // Доступ к полям: com.sun.glass.ui.Window.shouldStartUndecoratedMove, com.sun.glass.ui.Window.isDecorated, com.sun.glass.ui.Window.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setUndecoratedResizeRectangle(int arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "Glass Window.setUndecoratedRes..."
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.io.PrintStream.println, java.lang.Thread.dumpStack, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.setResizeRectangle
        // Доступ к полям: com.sun.glass.ui.Window.isDecorated, com.sun.glass.ui.Window.isResizable, java.lang.System.err, com.sun.glass.ui.Window.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean shouldStartUndecoratedResize(int arg0, int arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.shouldStartResize
        // Доступ к полям: com.sun.glass.ui.Window.isDecorated, com.sun.glass.ui.Window.isResizable, com.sun.glass.ui.Window.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean handleMouseEvent(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.handleMouseEvent
        // Доступ к полям: com.sun.glass.ui.Window.isDecorated, com.sun.glass.ui.Window.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 36
        // Строковые константы: "null"
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.getNativeWindow, com.sun.glass.ui.Screen.getNativeScreen, java.lang.Long.valueOf, com.sun.glass.ui.Window.isDecorated
        // Доступ к полям: com.sun.glass.ui.Window.screen, com.sun.glass.ui.Window.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void notifyLevelChanged(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.glass.ui.Window$EventHandler.handleLevelEvent
        // Доступ к полям: com.sun.glass.ui.Window.level, com.sun.glass.ui.Window.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void requestInput(java.lang.String arg0, int arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11, double arg12, double arg13, double arg14, double arg15) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window._requestInput
        // Доступ к полям: com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void releaseInput() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window._releaseInput
        // Доступ к полям: com.sun.glass.ui.Window.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void _requestInput(long arg0, java.lang.String arg1, int arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11, double arg12, double arg13, double arg14, double arg15, double arg16);

    protected abstract void _releaseInput(long arg0);

    private static void lambda$setVisible$1(java.lang.Runnable arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.glass.ui.Application.invokeLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$setVisible$0() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.glass.ui.Window.checkScreenLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
