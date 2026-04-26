package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/EmbeddedStage.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class EmbeddedStage extends com.sun.javafx.tk.quantum.GlassStage implements com.sun.javafx.embed.EmbeddedStageInterface {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.embed.HostInterface host;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public EmbeddedStage(com.sun.javafx.embed.HostInterface arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassStage.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedStage.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.tk.TKScene createTKScene(boolean arg0, boolean arg1, java.security.AccessControlContext arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.tk.quantum.EmbeddedScene.<init>, com.sun.javafx.tk.quantum.EmbeddedScene.setSecurityContext
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedStage.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setScene(com.sun.javafx.tk.TKScene arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.AssertionError.<init>, com.sun.javafx.tk.quantum.GlassStage.setScene
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedStage.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setBounds(float arg0, float arg1, boolean arg2, boolean arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11) {
        // Байткод инструкций: 91
        // Вызовы методов: java.io.PrintStream.println, com.sun.javafx.embed.HostInterface.setPreferredSize, com.sun.javafx.tk.quantum.EmbeddedStage.getScene, com.sun.javafx.tk.quantum.EmbeddedScene.getRenderScaleX, com.sun.javafx.tk.quantum.EmbeddedScene.getRenderScaleY и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.verbose, java.lang.System.err, com.sun.javafx.tk.quantum.EmbeddedStage.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getPlatformScaleX() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getPlatformScaleY() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getOutputScaleX() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.tk.quantum.EmbeddedStage.getScene, com.sun.javafx.tk.quantum.EmbeddedScene.getRenderScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getOutputScaleY() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.tk.quantum.EmbeddedStage.getScene, com.sun.javafx.tk.quantum.EmbeddedScene.getRenderScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setMinimumSize(int arg0, int arg1) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMaximumSize(int arg0, int arg1) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setPlatformEnabled(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassStage.setPlatformEnabled, com.sun.javafx.embed.HostInterface.setEnabled
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedStage.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setIcons(java.util.List arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "EmbeddedStage.setIcons"
        // Вызовы методов: java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.verbose, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTitle(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.verbose, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setVisible(boolean arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.embed.HostInterface.setEmbeddedStage, com.sun.javafx.tk.quantum.GlassStage.setVisible
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedStage.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setOpacity(float arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setIconified(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.verbose, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMaximized(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.verbose, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAlwaysOnTop(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.verbose, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setResizable(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.verbose, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFullScreen(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.verbose, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void requestFocus() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.embed.HostInterface.requestFocus, com.sun.javafx.tk.quantum.GlassStage.requestFocus
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedStage.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void toBack() {
        // Байткод инструкций: 7
        // Строковые константы: "EmbeddedStage.toBack"
        // Вызовы методов: java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.verbose, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void toFront() {
        // Байткод инструкций: 7
        // Строковые константы: "EmbeddedStage.toFront"
        // Вызовы методов: java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.verbose, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean grabFocus() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.embed.HostInterface.grabFocus
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedStage.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void ungrabFocus() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.embed.HostInterface.ungrabFocus
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedStage.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void notifyStageListener(java.lang.Runnable arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.tk.quantum.EmbeddedStage.getAccessControlContext, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void notifyStageListenerLater(java.lang.Runnable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.application.Platform.runLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLocation(int arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.isFxUserThread, com.sun.javafx.tk.quantum.EmbeddedStage.notifyStageListener, com.sun.javafx.tk.quantum.EmbeddedStage.notifyStageListenerLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSize(int arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.isFxUserThread, com.sun.javafx.tk.quantum.EmbeddedStage.notifyStageListener, com.sun.javafx.tk.quantum.EmbeddedStage.notifyStageListenerLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFocused(boolean arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.isFxUserThread, com.sun.javafx.tk.quantum.EmbeddedStage.notifyStageListener, com.sun.javafx.tk.quantum.EmbeddedStage.notifyStageListenerLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void focusUngrab() {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.isFxUserThread, com.sun.javafx.tk.quantum.EmbeddedStage.notifyStageListener, com.sun.javafx.tk.quantum.EmbeddedStage.notifyStageListenerLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void requestInput(java.lang.String arg0, int arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11, double arg12, double arg13, double arg14, double arg15) {
        // Байткод инструкций: 5
        // Строковые константы: "Not supported yet."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void releaseInput() {
        // Байткод инструкций: 5
        // Строковые константы: "Not supported yet."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRTL(boolean arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setEnabled(boolean arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getRawHandle() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void lambda$focusUngrab$5() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.tk.TKStageListener.focusUngrab
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedStage.stageListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$setFocused$4(boolean arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.embed.AbstractEvents.focusCauseToPeerFocusCause, com.sun.javafx.tk.TKStageListener.changedFocused
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedStage.stageListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$setSize$3(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.tk.TKStageListener.changedSize
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedStage.stageListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$setLocation$2(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.tk.TKStageListener.changedLocation
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedStage.stageListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$notifyStageListenerLater$1(java.lang.Runnable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.quantum.EmbeddedStage.notifyStageListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Void lambda$notifyStageListener$0(java.lang.Runnable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Runnable.run
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
