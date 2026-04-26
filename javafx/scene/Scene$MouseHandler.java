package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/Scene$MouseHandler.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class Scene$MouseHandler {

    // ========== ПОЛЯ ==========
    private javafx.scene.Scene$TargetWrapper pdrEventTarget;
    private boolean pdrInProgress;
    private boolean fullPDREntered;
    private javafx.event.EventTarget currentEventTarget;
    private javafx.scene.input.MouseEvent lastEvent;
    private boolean hover;
    private boolean primaryButtonDown;
    private boolean secondaryButtonDown;
    private boolean middleButtonDown;
    private boolean backButtonDown;
    private boolean forwardButtonDown;
    private javafx.event.EventTarget fullPDRSource;
    private javafx.scene.Scene$TargetWrapper fullPDRTmpTargetWrapper;
    private final java.util.List pdrEventTargets;
    private final java.util.List currentEventTargets;
    private final java.util.List newEventTargets;
    private final java.util.List fullPDRCurrentEventTargets;
    private final java.util.List fullPDRNewEventTargets;
    private javafx.event.EventTarget fullPDRCurrentTarget;
    private javafx.scene.Cursor currCursor;
    private com.sun.javafx.cursor.CursorFrame currCursorFrame;
    private com.sun.javafx.event.EventQueue queue;
    private java.lang.Runnable pickProcess;
    final javafx.scene.Scene this$0;

    // ========== МЕТОДЫ ==========

    Scene$MouseHandler(javafx.scene.Scene arg0) {
        // Байткод инструкций: 85
        // Вызовы методов: java.lang.Object.<init>, javafx.scene.Scene$TargetWrapper.<init>, java.util.ArrayList.<init>, com.sun.javafx.event.EventQueue.<init>, javafx.scene.Scene$MouseHandler$1.<init> и другие...
        // Доступ к полям: javafx.scene.Scene$MouseHandler.this$0, javafx.scene.Scene$MouseHandler.pdrEventTarget, javafx.scene.Scene$MouseHandler.pdrInProgress, javafx.scene.Scene$MouseHandler.fullPDREntered, javafx.scene.Scene$MouseHandler.currentEventTarget
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void pulse() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.application.Platform.runLater
        // Доступ к полям: javafx.scene.Scene$MouseHandler.hover, javafx.scene.Scene$MouseHandler.lastEvent, javafx.scene.Scene$MouseHandler.pickProcess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void clearPDREventTargets() {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.List.size, java.util.List.get, javafx.scene.Scene$TargetWrapper.clear, java.util.List.clear
        // Доступ к полям: javafx.scene.Scene$MouseHandler.pdrInProgress, javafx.scene.Scene$MouseHandler.currentEventTargets, javafx.scene.Scene$MouseHandler.currentEventTarget, javafx.scene.Scene$MouseHandler.pdrEventTarget, javafx.scene.Scene$MouseHandler.pdrEventTargets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enterFullPDR(javafx.event.EventTarget arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.List.clear
        // Доступ к полям: javafx.scene.Scene$MouseHandler.fullPDREntered, javafx.scene.Scene$MouseHandler.fullPDRSource, javafx.scene.Scene$MouseHandler.fullPDRCurrentTarget, javafx.scene.Scene$MouseHandler.fullPDRCurrentEventTargets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exitFullPDR(javafx.scene.input.MouseEvent arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: java.util.List.size, java.util.List.get, javafx.scene.input.MouseEvent.getPickResult, javafx.scene.input.MouseEvent.copyForMouseDragEvent, javafx.event.Event.fireEvent
        // Доступ к полям: javafx.scene.Scene$MouseHandler.fullPDREntered, javafx.scene.Scene$MouseHandler.fullPDRCurrentEventTargets, javafx.scene.input.MouseDragEvent.MOUSE_DRAG_EXITED_TARGET, javafx.scene.Scene$MouseHandler.fullPDRSource, javafx.scene.Scene$MouseHandler.fullPDRCurrentTarget
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleNodeRemoval(javafx.scene.Node arg0) {
        // Байткод инструкций: 169
        // Вызовы методов: java.util.List.contains, java.util.List.get, javafx.scene.input.MouseEvent.copyFor, com.sun.javafx.event.EventQueue.postEvent, java.util.List.subList и другие...
        // Доступ к полям: javafx.scene.Scene$MouseHandler.lastEvent, javafx.scene.Scene$MouseHandler.currentEventTargets, javafx.scene.Scene$MouseHandler.queue, javafx.scene.input.MouseEvent.MOUSE_EXITED_TARGET, javafx.scene.Scene$MouseHandler.fullPDREntered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleEnterExit(javafx.scene.input.MouseEvent arg0, javafx.scene.Scene$TargetWrapper arg1) {
        // Байткод инструкций: 163
        // Вызовы методов: javafx.scene.Scene$TargetWrapper.getEventTarget, javafx.scene.input.MouseEvent.getEventType, java.util.List.clear, javafx.scene.Scene$TargetWrapper.fillHierarchy, java.util.List.size и другие...
        // Доступ к полям: javafx.scene.Scene$MouseHandler.currentEventTarget, javafx.scene.input.MouseEvent.MOUSE_EXITED, javafx.scene.Scene$MouseHandler.newEventTargets, javafx.scene.Scene$MouseHandler.currentEventTargets, javafx.scene.Scene$MouseHandler.pdrEventTargets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void process(javafx.scene.input.MouseEvent arg0, boolean arg1) {
        // Байткод инструкций: 387
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.checkFxUserThread, javafx.scene.input.MouseEvent.getScreenX, javafx.scene.input.MouseEvent.getScreenY, javafx.geometry.Point2D.<init> и другие...
        // Доступ к полям: javafx.scene.Scene.inMousePick, javafx.scene.Scene$MouseHandler.this$0, javafx.scene.Scene.cursorScreenPos, javafx.scene.Scene.cursorScenePos, javafx.scene.input.MouseEvent.MOUSE_PRESSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processFullPDR(javafx.scene.input.MouseEvent arg0, boolean arg1) {
        // Байткод инструкций: 151
        // Вызовы методов: javafx.scene.input.MouseEvent.getSceneX, javafx.scene.input.MouseEvent.getSceneY, javafx.scene.Scene.pick, javafx.scene.Scene$TargetWrapper.getResult, javafx.scene.Scene$TargetWrapper.getEventTarget и другие...
        // Доступ к полям: javafx.scene.Scene$MouseHandler.this$0, javafx.scene.Scene$MouseHandler.fullPDRTmpTargetWrapper, javafx.scene.Scene$MouseHandler.fullPDRCurrentTarget, javafx.scene.Scene$MouseHandler.fullPDRNewEventTargets, javafx.scene.Scene$MouseHandler.fullPDRCurrentEventTargets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateCursor(javafx.scene.Cursor arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.Cursor.deactivate, javafx.scene.Cursor.activate
        // Доступ к полям: javafx.scene.Scene$MouseHandler.currCursor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateCursorFrame() {
        // Байткод инструкций: 31
        // Вызовы методов: javafx.scene.Cursor.getCurrentFrame, com.sun.javafx.tk.TKScene.setCursor
        // Доступ к полям: javafx.scene.Scene$MouseHandler.currCursor, javafx.scene.Cursor.DEFAULT, javafx.scene.Scene$MouseHandler.currCursorFrame, javafx.scene.Scene$MouseHandler.this$0, javafx.scene.Scene.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.input.PickResult pickNode(com.sun.javafx.geom.PickRay arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.scene.input.PickResultChooser.<init>, javafx.scene.Scene.getRoot, javafx.scene.Parent.pickNode, com.sun.javafx.scene.input.PickResultChooser.toPickResult
        // Доступ к полям: javafx.scene.Scene$MouseHandler.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
