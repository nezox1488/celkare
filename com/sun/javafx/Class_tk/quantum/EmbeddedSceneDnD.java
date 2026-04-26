package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/EmbeddedSceneDnD.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class EmbeddedSceneDnD {

    // ========== ПОЛЯ ==========
    private final com.sun.javafx.tk.quantum.GlassSceneDnDEventHandler dndHandler;
    private com.sun.javafx.embed.HostDragStartListener dragStartListener;
    private com.sun.javafx.embed.EmbeddedSceneDSInterface fxDragSource;
    private com.sun.javafx.embed.EmbeddedSceneDTInterface fxDropTarget;
    private java.lang.Thread hostThread;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public EmbeddedSceneDnD(com.sun.javafx.tk.quantum.GlassScene arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.tk.quantum.GlassSceneDnDEventHandler.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedSceneDnD.dndHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void startDrag() {
        // Байткод инструкций: 26
        // Вызовы методов: javafx.application.Platform.isFxApplicationThread, java.lang.AssertionError.<init>, com.sun.javafx.embed.HostDragStartListener.dragStarted
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedSceneDnD.$assertionsDisabled, com.sun.javafx.tk.quantum.EmbeddedSceneDnD.fxDragSource, com.sun.javafx.tk.quantum.EmbeddedSceneDnD.dragStartListener, javafx.scene.input.TransferMode.COPY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setHostThread() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Thread.currentThread
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedSceneDnD.hostThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isHostThread() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Thread.currentThread
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedSceneDnD.hostThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void onDragSourceReleased(com.sun.javafx.embed.EmbeddedSceneDSInterface arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.AssertionError.<init>, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.exitNestedEventLoop
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedSceneDnD.$assertionsDisabled, com.sun.javafx.tk.quantum.EmbeddedSceneDnD.fxDragSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onDropTargetReleased(com.sun.javafx.embed.EmbeddedSceneDTInterface arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedSceneDnD.fxDropTarget
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Object executeOnFXThread(java.util.concurrent.Callable arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: javafx.application.Platform.isFxApplicationThread, java.util.concurrent.Callable.call, java.util.concurrent.atomic.AtomicReference.<init>, java.util.concurrent.CountDownLatch.<init>, javafx.application.Platform.runLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.tk.TKClipboard createDragboard(boolean arg0) {
        // Байткод инструкций: 47
        // Строковые константы: "DND-Embedded"
        // Вызовы методов: javafx.application.Platform.isFxApplicationThread, java.lang.AssertionError.<init>, com.sun.javafx.tk.quantum.EmbeddedSceneDnD$1.<init>, com.sun.javafx.tk.quantum.EmbeddedSceneDS.<init>, com.sun.javafx.tk.quantum.QuantumClipboard.getDragboardInstance
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedSceneDnD.$assertionsDisabled, com.sun.javafx.tk.quantum.EmbeddedSceneDnD.fxDragSource, com.sun.javafx.tk.quantum.EmbeddedSceneDnD.dndHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDragStartListener(com.sun.javafx.embed.HostDragStartListener arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.tk.quantum.EmbeddedSceneDnD.setHostThread
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedSceneDnD.dragStartListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.embed.EmbeddedSceneDTInterface createDropTarget() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.tk.quantum.EmbeddedSceneDnD.setHostThread, com.sun.javafx.tk.quantum.EmbeddedSceneDnD.executeOnFXThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.embed.EmbeddedSceneDTInterface lambda$createDropTarget$1() throws java.lang.Exception {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.AssertionError.<init>, com.sun.javafx.tk.quantum.EmbeddedSceneDT.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedSceneDnD.$assertionsDisabled, com.sun.javafx.tk.quantum.EmbeddedSceneDnD.fxDropTarget, com.sun.javafx.tk.quantum.EmbeddedSceneDnD.dndHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$executeOnFXThread$0(java.util.concurrent.atomic.AtomicReference arg0, java.util.concurrent.Callable arg1, java.util.concurrent.CountDownLatch arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.concurrent.Callable.call, java.util.concurrent.atomic.AtomicReference.set, java.util.concurrent.CountDownLatch.countDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
