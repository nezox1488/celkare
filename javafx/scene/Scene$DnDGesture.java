package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/Scene$DnDGesture.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class Scene$DnDGesture {

    // ========== ПОЛЯ ==========
    private final double hysteresisSizeX;
    private final double hysteresisSizeY;
    private javafx.event.EventTarget source;
    private java.util.Set sourceTransferModes;
    private javafx.scene.input.TransferMode acceptedTransferMode;
    private javafx.scene.input.Dragboard dragboard;
    private javafx.event.EventTarget potentialTarget;
    private javafx.event.EventTarget target;
    private javafx.scene.Scene$DragDetectedState dragDetected;
    private double pressedX;
    private double pressedY;
    private java.util.List currentTargets;
    private java.util.List newTargets;
    private javafx.event.EventTarget fullPDRSource;
    final javafx.scene.Scene this$0;

    // ========== МЕТОДЫ ==========

    Scene$DnDGesture(javafx.scene.Scene arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getMultiClickMaxX, com.sun.javafx.tk.Toolkit.getMultiClickMaxY, java.util.ArrayList.<init>
        // Доступ к полям: javafx.scene.Scene$DnDGesture.this$0, javafx.scene.Scene$DnDGesture.hysteresisSizeX, javafx.scene.Scene$DnDGesture.hysteresisSizeY, javafx.scene.Scene$DnDGesture.source, javafx.scene.Scene$DnDGesture.sourceTransferModes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fireEvent(javafx.event.EventTarget arg0, javafx.event.Event arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.event.Event.fireEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processingDragDetected() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.Scene$DragDetectedState.PROCESSING, javafx.scene.Scene$DnDGesture.dragDetected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void dragDetectedProcessed() {
        // Байткод инструкций: 48
        // Вызовы методов: com.sun.javafx.scene.input.ClipboardHelper.contentPut, com.sun.javafx.tk.Toolkit.getToolkit, javafx.scene.Scene$DragSourceListener.<init>, com.sun.javafx.tk.Toolkit.startDrag, javafx.scene.Scene$MouseHandler.enterFullPDR
        // Доступ к полям: javafx.scene.Scene$DragDetectedState.DONE, javafx.scene.Scene$DnDGesture.dragDetected, javafx.scene.Scene$DnDGesture.dragboard, javafx.scene.Scene$DnDGesture.this$0, javafx.scene.Scene.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processDragDetection(javafx.scene.input.MouseEvent arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: javafx.scene.input.MouseEvent.setDragDetect, javafx.scene.input.MouseEvent.getEventType, javafx.scene.input.MouseEvent.getSceneX, javafx.scene.input.MouseEvent.getSceneY, java.lang.Math.abs и другие...
        // Доступ к полям: javafx.scene.Scene$DnDGesture.dragDetected, javafx.scene.Scene$DragDetectedState.NOT_YET, javafx.scene.input.MouseEvent.MOUSE_PRESSED, javafx.scene.Scene$DnDGesture.pressedX, javafx.scene.Scene$DnDGesture.pressedY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean process(javafx.scene.input.MouseEvent arg0, javafx.event.EventTarget arg1) {
        // Байткод инструкций: 69
        // Вызовы методов: javafx.scene.input.MouseEvent.getEventType, javafx.scene.input.MouseEvent.isDragDetect, javafx.scene.Scene$DnDGesture.processingDragDetected, javafx.scene.input.MouseEvent.getSource, javafx.scene.input.MouseEvent.copyFor и другие...
        // Доступ к полям: javafx.scene.Scene$DnDGesture.dragDetected, javafx.scene.Scene$DragDetectedState.DONE, javafx.scene.input.MouseEvent.MOUSE_PRESSED, javafx.scene.input.MouseEvent.MOUSE_DRAGGED, javafx.scene.input.MouseEvent.DRAG_DETECTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean processRecognized(javafx.scene.input.DragEvent arg0) {
        // Байткод инструкций: 86
        // Вызовы методов: javafx.scene.input.DragEvent.getX, javafx.scene.input.DragEvent.getY, javafx.scene.input.DragEvent.getSceneX, javafx.scene.input.DragEvent.getScreenY, javafx.scene.input.DragEvent.getPickResult и другие...
        // Доступ к полям: javafx.scene.input.MouseEvent.DRAG_DETECTED, javafx.scene.input.MouseButton.PRIMARY, javafx.scene.Scene$DnDGesture.this$0, javafx.scene.Scene$DnDGesture.dragboard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void processDropEnd(javafx.scene.input.DragEvent arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "Scene.DnDGesture.processDropEn..."
        // Вызовы методов: java.io.PrintStream.println, javafx.scene.input.DragEvent.getSource, javafx.scene.input.DragEvent.getDragboard, javafx.scene.input.DragEvent.getSceneX, javafx.scene.input.DragEvent.getSceneY и другие...
        // Доступ к полям: javafx.scene.Scene$DnDGesture.source, java.lang.System.out, javafx.scene.input.DragEvent.DRAG_DONE, javafx.scene.Scene$DnDGesture.target, javafx.scene.Scene$DnDGesture.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.input.TransferMode processTargetEnterOver(javafx.scene.input.DragEvent arg0) {
        // Байткод инструкций: 109
        // Вызовы методов: javafx.scene.input.DragEvent.getSceneX, javafx.scene.input.DragEvent.getSceneY, javafx.scene.Scene.pick, javafx.scene.Scene$TargetWrapper.getEventTarget, javafx.scene.Scene$DnDGesture.createDragboard и другие...
        // Доступ к полям: javafx.scene.Scene$DnDGesture.this$0, javafx.scene.Scene.tmpTargetWrapper, javafx.scene.Scene$DnDGesture.dragboard, javafx.scene.Scene$DnDGesture.source, javafx.scene.Scene$DnDGesture.potentialTarget
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void processTargetActionChanged(javafx.scene.input.DragEvent arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processTargetExit(javafx.scene.input.DragEvent arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "dragboard is null in processTa..."
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.List.size, javafx.scene.Scene$TargetWrapper.clear, javafx.scene.Scene$DnDGesture.handleExitEnter
        // Доступ к полям: javafx.scene.Scene$DnDGesture.dragboard, javafx.scene.Scene$DnDGesture.currentTargets, javafx.scene.Scene$DnDGesture.potentialTarget, javafx.scene.Scene$DnDGesture.this$0, javafx.scene.Scene.tmpTargetWrapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.input.TransferMode processTargetDrop(javafx.scene.input.DragEvent arg0) {
        // Байткод инструкций: 100
        // Строковые константы: "dragboard is null in processTa..."
        // Вызовы методов: javafx.scene.input.DragEvent.getSceneX, javafx.scene.input.DragEvent.getSceneY, javafx.scene.Scene.pick, javafx.scene.Scene$TargetWrapper.getEventTarget, javafx.scene.input.DragEvent.getSource и другие...
        // Доступ к полям: javafx.scene.Scene$DnDGesture.this$0, javafx.scene.Scene.tmpTargetWrapper, javafx.scene.input.DragEvent.DRAG_DROPPED, javafx.scene.Scene$DnDGesture.acceptedTransferMode, javafx.scene.Scene$DnDGesture.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void handleExitEnter(javafx.scene.input.DragEvent arg0, javafx.scene.Scene$TargetWrapper arg1) {
        // Байткод инструкций: 139
        // Вызовы методов: java.util.List.size, java.util.List.get, javafx.scene.Scene$TargetWrapper.getEventTarget, javafx.scene.Scene$TargetWrapper.fillHierarchy, javafx.scene.input.DragEvent.getSource и другие...
        // Доступ к полям: javafx.scene.Scene$DnDGesture.currentTargets, javafx.scene.Scene$DnDGesture.newTargets, javafx.scene.Scene$DnDGesture.potentialTarget, javafx.scene.Scene$DnDGesture.source, javafx.scene.input.DragEvent.DRAG_EXITED_TARGET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean processKey(javafx.scene.input.KeyEvent arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: javafx.scene.input.KeyEvent.getEventType, javafx.scene.input.KeyEvent.getCode, javafx.scene.input.DragEvent.<init>, javafx.event.Event.fireEvent, javafx.scene.Scene$TargetWrapper.clear и другие...
        // Доступ к полям: javafx.scene.input.KeyEvent.KEY_PRESSED, javafx.scene.input.KeyCode.ESCAPE, javafx.scene.Scene$DnDGesture.source, javafx.scene.input.DragEvent.DRAG_DONE, javafx.scene.Scene$DnDGesture.dragboard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private javafx.scene.input.Dragboard startDrag(javafx.event.EventTarget arg0, java.util.Set arg1) {
        // Байткод инструкций: 44
        // Строковые константы: "Cannot start drag and drop out..."
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.util.Set.isEmpty, javafx.scene.Scene$DnDGesture.createDragboard, com.sun.javafx.scene.input.DragboardHelper.setDataAccessRestriction
        // Доступ к полям: javafx.scene.Scene$DnDGesture.dragDetected, javafx.scene.Scene$DragDetectedState.PROCESSING, javafx.scene.Scene$DnDGesture.dragboard, javafx.scene.Scene$DnDGesture.source, javafx.scene.Scene$DnDGesture.potentialTarget
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void startFullPDR(javafx.event.EventTarget arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.Scene$DnDGesture.fullPDRSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.input.Dragboard createDragboard(javafx.scene.input.DragEvent arg0, boolean arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.input.DragEvent.getDragboard, com.sun.javafx.tk.TKScene.createDragboard, com.sun.javafx.scene.input.DragboardHelper.createDragboard
        // Доступ к полям: javafx.scene.Scene$DnDGesture.this$0, javafx.scene.Scene.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
