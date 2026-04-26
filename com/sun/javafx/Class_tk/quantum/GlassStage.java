package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/GlassStage.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

abstract class GlassStage implements com.sun.javafx.tk.TKStage {

    // ========== ПОЛЯ ==========
    private static final java.util.List windows;
    private static java.util.List importantWindows;
    private com.sun.javafx.tk.quantum.GlassScene scene;
    protected com.sun.javafx.tk.TKStageListener stageListener;
    private boolean visible;
    private boolean important;
    private java.security.AccessControlContext accessCtrlCtx;
    protected static final java.util.concurrent.atomic.AtomicReference activeFSWindow;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected GlassStage() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.util.List.add
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassStage.important, com.sun.javafx.tk.quantum.GlassStage.accessCtrlCtx, com.sun.javafx.tk.quantum.GlassStage.windows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.AssertionError.<init>, java.util.List.remove, com.sun.javafx.tk.quantum.GlassStage.notifyWindowListeners
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassStage.$assertionsDisabled, com.sun.javafx.tk.quantum.GlassStage.scene, com.sun.javafx.tk.quantum.GlassStage.windows, com.sun.javafx.tk.quantum.GlassStage.importantWindows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTKStageListener(com.sun.javafx.tk.TKStageListener arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassStage.stageListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final com.sun.javafx.tk.quantum.GlassScene getScene() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassStage.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setScene(com.sun.javafx.tk.TKScene arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassScene.setStage
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassStage.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final java.security.AccessControlContext getAccessControlContext() {
        // Байткод инструкций: 12
        // Строковые константы: "Stage security context has not..."
        // Вызовы методов: java.lang.RuntimeException.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassStage.accessCtrlCtx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.security.AccessControlContext doIntersectionPrivilege(java.security.PrivilegedAction arg0, java.security.AccessControlContext arg1, java.security.AccessControlContext arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setSecurityContext(java.security.AccessControlContext arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "Stage security context has bee..."
        // Вызовы методов: java.lang.RuntimeException.<init>, java.security.AccessController.getContext, com.sun.javafx.tk.quantum.GlassStage.doIntersectionPrivilege
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassStage.accessCtrlCtx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void requestFocus() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void requestFocus(com.sun.javafx.tk.FocusCause arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setVisible(boolean arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.List.add, com.sun.javafx.tk.quantum.GlassStage.notifyWindowListeners, java.util.List.remove, com.sun.javafx.tk.quantum.GlassScene.stageVisible
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassStage.visible, com.sun.javafx.tk.quantum.GlassStage.important, com.sun.javafx.tk.quantum.GlassStage.importantWindows, com.sun.javafx.tk.quantum.GlassStage.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isVisible() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassStage.visible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void setPlatformEnabled(boolean arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void windowsSetEnabled(boolean arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.util.List.size, java.util.List.toArray, java.util.List.contains, com.sun.javafx.tk.quantum.GlassStage.setPlatformEnabled
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassStage.windows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setImportant(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassStage.important
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void notifyWindowListeners() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.notifyWindowListeners
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassStage.importantWindows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void requestClosingAllWindows() {
        // Байткод инструкций: 51
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.get, com.sun.javafx.tk.quantum.GlassStage.setFullScreen, java.util.List.size, java.util.List.toArray, java.util.List.contains и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassStage.activeFSWindow, com.sun.javafx.tk.quantum.GlassStage.windows, com.sun.javafx.tk.quantum.GlassStage.stageListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Void lambda$requestClosingAllWindows$3(com.sun.javafx.tk.quantum.GlassStage arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.tk.TKStageListener.closing
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassStage.stageListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.security.AccessControlContext lambda$setSecurityContext$2() {
        // Байткод инструкций: 2
        // Вызовы методов: java.security.AccessController.getContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.security.AccessControlContext lambda$doIntersectionPrivilege$1(java.security.AccessControlContext arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.security.AccessController.doPrivilegedWithCombiner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.security.AccessControlContext lambda$doIntersectionPrivilege$0() {
        // Байткод инструкций: 2
        // Вызовы методов: java.security.AccessController.getContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
