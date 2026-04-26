package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/GlassAppletWindow.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class GlassAppletWindow implements com.sun.javafx.tk.AppletWindow {

    // ========== ПОЛЯ ==========
    private final com.sun.glass.ui.Window glassWindow;
    private java.lang.ref.WeakReference topStage;
    private java.lang.String serverName;

    // ========== МЕТОДЫ ==========

    GlassAppletWindow(long arg0, java.lang.String arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "GlassAppletWindow constructor ..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.RuntimeException.<init>, com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application.createWindow, com.sun.glass.ui.Window.setAppletMode
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassAppletWindow.glassWindow, com.sun.javafx.tk.quantum.GlassAppletWindow.serverName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.glass.ui.Window getGlassWindow() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassAppletWindow.glassWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setBackgroundColor(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.invokeLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setForegroundColor(int arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setVisible(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.invokeLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSize(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Application.invokeLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getWidth() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.<init>, com.sun.glass.ui.Application.invokeAndWait, java.util.concurrent.atomic.AtomicInteger.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getHeight() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.<init>, com.sun.glass.ui.Application.invokeAndWait, java.util.concurrent.atomic.AtomicInteger.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setPosition(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Application.invokeLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getPositionX() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.<init>, com.sun.glass.ui.Application.invokeAndWait, java.util.concurrent.atomic.AtomicInteger.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPositionY() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.<init>, com.sun.glass.ui.Application.invokeAndWait, java.util.concurrent.atomic.AtomicInteger.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public float getPlatformScaleX() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Float.valueOf, java.util.concurrent.atomic.AtomicReference.<init>, com.sun.glass.ui.Application.invokeAndWait, java.util.concurrent.atomic.AtomicReference.get, java.lang.Float.floatValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getPlatformScaleY() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Float.valueOf, java.util.concurrent.atomic.AtomicReference.<init>, com.sun.glass.ui.Application.invokeAndWait, java.util.concurrent.atomic.AtomicReference.get, java.lang.Float.floatValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    void dispose() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.runWithRenderLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setStageOnTop(javafx.stage.Stage arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.ref.WeakReference.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassAppletWindow.topStage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getRemoteLayerId() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.<init>, com.sun.glass.ui.Application.invokeAndWait, java.util.concurrent.atomic.AtomicInteger.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void dispatchEvent(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.invokeAndWait
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void assertStageOrder() {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.ref.WeakReference.get, com.sun.javafx.stage.WindowHelper.getPeer, com.sun.javafx.tk.quantum.WindowStage.isVisible, com.sun.javafx.tk.quantum.WindowStage.getPlatformWindow, com.sun.glass.ui.Window.toFront
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassAppletWindow.topStage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$dispatchEvent$12(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Window.dispatchNpapiEvent
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassAppletWindow.glassWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$getRemoteLayerId$11(java.util.concurrent.atomic.AtomicInteger arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.glass.ui.Window.getView, com.sun.glass.ui.View.getNativeRemoteLayerId, java.util.concurrent.atomic.AtomicInteger.set
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassAppletWindow.glassWindow, com.sun.javafx.tk.quantum.GlassAppletWindow.serverName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object lambda$dispose$10() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Window.close
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassAppletWindow.glassWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$getPlatformScaleY$9(java.util.concurrent.atomic.AtomicReference arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.glass.ui.Window.getPlatformScaleY, java.lang.Float.valueOf, java.util.concurrent.atomic.AtomicReference.set
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassAppletWindow.glassWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$getPlatformScaleX$8(java.util.concurrent.atomic.AtomicReference arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.glass.ui.Window.getPlatformScaleX, java.lang.Float.valueOf, java.util.concurrent.atomic.AtomicReference.set
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassAppletWindow.glassWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$getPositionY$7(java.util.concurrent.atomic.AtomicInteger arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Window.getY, java.util.concurrent.atomic.AtomicInteger.set
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassAppletWindow.glassWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$getPositionX$6(java.util.concurrent.atomic.AtomicInteger arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Window.getX, java.util.concurrent.atomic.AtomicInteger.set
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassAppletWindow.glassWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$setPosition$5(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Window.setPosition
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassAppletWindow.glassWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$getHeight$4(java.util.concurrent.atomic.AtomicInteger arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Window.getHeight, java.util.concurrent.atomic.AtomicInteger.set
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassAppletWindow.glassWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$getWidth$3(java.util.concurrent.atomic.AtomicInteger arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Window.getWidth, java.util.concurrent.atomic.AtomicInteger.set
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassAppletWindow.glassWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$setSize$2(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Window.setSize
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassAppletWindow.glassWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$setVisible$1(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Window.setVisible
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassAppletWindow.glassWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$setBackgroundColor$0(int arg0) {
        // Байткод инструкций: 33
        // Числовые константы: 255.0, 255.0, 255.0
        // Вызовы методов: com.sun.glass.ui.Window.setBackground
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassAppletWindow.glassWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
