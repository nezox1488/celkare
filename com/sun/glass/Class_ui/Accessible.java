package com.sun.glass.ui;

// Декомпилировано с демаппингом из: com/sun/glass/ui/Accessible.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Accessible {

    // ========== ПОЛЯ ==========
    private com.sun.glass.ui.Accessible$EventHandler eventHandler;
    private com.sun.glass.ui.View view;
    private com.sun.glass.ui.Accessible$GetAttribute getAttribute;
    private com.sun.glass.ui.Accessible$ExecuteAction executeAction;

    // ========== МЕТОДЫ ==========

    public Accessible() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, com.sun.glass.ui.Accessible$GetAttribute.<init>, com.sun.glass.ui.Accessible$ExecuteAction.<init>
        // Доступ к полям: com.sun.glass.ui.Accessible.getAttribute, com.sun.glass.ui.Accessible.executeAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.glass.ui.Accessible$EventHandler getEventHandler() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Accessible.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setEventHandler(com.sun.glass.ui.Accessible$EventHandler arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.glass.ui.Accessible.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setView(com.sun.glass.ui.View arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.glass.ui.Accessible.view
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.glass.ui.View getView() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Accessible.view
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void dispose() {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.glass.ui.Accessible.eventHandler, com.sun.glass.ui.Accessible.view
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDisposed() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Accessible.getNativeAccessible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getSimpleName
        // Доступ к полям: com.sun.glass.ui.Accessible.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isIgnored() {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.glass.ui.Accessible.getAttribute
        // Доступ к полям: javafx.scene.AccessibleAttribute.ROLE, javafx.scene.AccessibleRole.NODE, javafx.scene.AccessibleRole.PARENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract long getNativeAccessible();

    protected com.sun.glass.ui.Accessible getAccessible(javafx.scene.Scene arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.scene.SceneHelper.getAccessible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.sun.glass.ui.Accessible getAccessible(javafx.scene.Node arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.getAccessible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected long getNativeAccessible(javafx.scene.Node arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.glass.ui.Accessible.getAccessible, com.sun.glass.ui.Accessible.getNativeAccessible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected com.sun.glass.ui.Accessible getContainerAccessible(javafx.scene.AccessibleRole arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.glass.ui.Accessible.getAttribute, com.sun.glass.ui.Accessible.getAccessible
        // Доступ к полям: javafx.scene.AccessibleAttribute.PARENT, javafx.scene.AccessibleAttribute.ROLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final java.security.AccessControlContext getAccessControlContext() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.glass.ui.Accessible$EventHandler.getAccessControlContext
        // Доступ к полям: com.sun.glass.ui.Accessible.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getAttribute(javafx.scene.AccessibleAttribute arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.glass.ui.Accessible.getAccessControlContext, com.sun.javafx.tk.quantum.QuantumToolkit.runWithoutRenderLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void executeAction(javafx.scene.AccessibleAction arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.glass.ui.Accessible.getAccessControlContext, com.sun.javafx.tk.quantum.QuantumToolkit.runWithoutRenderLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void sendNotification(javafx.scene.AccessibleAttribute arg0);

    private java.lang.Void lambda$executeAction$1(javafx.scene.AccessibleAction arg0, java.lang.Object[] arg1, java.security.AccessControlContext arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.glass.ui.Accessible.executeAction, com.sun.glass.ui.Accessible$ExecuteAction.action, com.sun.glass.ui.Accessible$ExecuteAction.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object lambda$getAttribute$0(javafx.scene.AccessibleAttribute arg0, java.lang.Object[] arg1, java.security.AccessControlContext arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.glass.ui.Accessible.getAttribute, com.sun.glass.ui.Accessible$GetAttribute.attribute, com.sun.glass.ui.Accessible$GetAttribute.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
