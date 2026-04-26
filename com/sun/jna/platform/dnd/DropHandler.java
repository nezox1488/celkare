package com.sun.jna.platform.dnd;

// Декомпилировано с демаппингом из: com/sun/jna/platform/dnd/DropHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class DropHandler implements java.awt.dnd.DropTargetListener {

    // ========== ПОЛЯ ==========
    private int acceptedActions;
    private java.util.List acceptedFlavors;
    private java.awt.dnd.DropTarget dropTarget;
    private boolean active;
    private com.sun.jna.platform.dnd.DropTargetPainter painter;
    private java.lang.String lastAction;

    // ========== МЕТОДЫ ==========

    public DropHandler(java.awt.Component arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.platform.dnd.DropHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DropHandler(java.awt.Component arg0, int arg1, java.awt.datatransfer.DataFlavor[] arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.platform.dnd.DropHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DropHandler(java.awt.Component arg0, int arg1, java.awt.datatransfer.DataFlavor[] arg2, com.sun.jna.platform.dnd.DropTargetPainter arg3) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Object.<init>, java.util.Arrays.asList, java.awt.dnd.DropTarget.<init>
        // Доступ к полям: com.sun.jna.platform.dnd.DropHandler.active, com.sun.jna.platform.dnd.DropHandler.acceptedActions, com.sun.jna.platform.dnd.DropHandler.acceptedFlavors, com.sun.jna.platform.dnd.DropHandler.painter, com.sun.jna.platform.dnd.DropHandler.dropTarget
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.awt.dnd.DropTarget getDropTarget() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.platform.dnd.DropHandler.dropTarget
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isActive() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.platform.dnd.DropHandler.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setActive(boolean arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.awt.dnd.DropTarget.setActive
        // Доступ к полям: com.sun.jna.platform.dnd.DropHandler.active, com.sun.jna.platform.dnd.DropHandler.dropTarget
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int getDropActionsForFlavors(java.awt.datatransfer.DataFlavor[] arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.platform.dnd.DropHandler.acceptedActions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int getDropAction(java.awt.dnd.DropTargetEvent arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: java.awt.dnd.DropTargetDragEvent.getDropAction, java.awt.dnd.DropTargetDragEvent.getSourceActions, java.awt.dnd.DropTargetDragEvent.getCurrentDataFlavors, java.awt.dnd.DropTargetDragEvent.getLocation, java.awt.dnd.DropTargetDropEvent.getDropAction и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int getDropAction(java.awt.dnd.DropTargetEvent arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 34
        // Вызовы методов: com.sun.jna.platform.dnd.DropHandler.modifiersActive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean modifiersActive(int arg0) {
        // Байткод инструкций: 26
        // Числовые константы: 1073741824
        // Вызовы методов: com.sun.jna.platform.dnd.DragHandler.getModifiers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void describe(java.lang.String arg0, java.awt.dnd.DropTargetEvent arg1) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int acceptOrReject(java.awt.dnd.DropTargetDragEvent arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.jna.platform.dnd.DropHandler.getDropAction, java.awt.dnd.DropTargetDragEvent.acceptDrag, java.awt.dnd.DropTargetDragEvent.rejectDrag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void dragEnter(java.awt.dnd.DropTargetDragEvent arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "enter(tgt)"
        // Вызовы методов: com.sun.jna.platform.dnd.DropHandler.describe, com.sun.jna.platform.dnd.DropHandler.acceptOrReject, java.awt.dnd.DropTargetDragEvent.getLocation, com.sun.jna.platform.dnd.DropHandler.paintDropTarget
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dragOver(java.awt.dnd.DropTargetDragEvent arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "over(tgt)"
        // Вызовы методов: com.sun.jna.platform.dnd.DropHandler.describe, com.sun.jna.platform.dnd.DropHandler.acceptOrReject, java.awt.dnd.DropTargetDragEvent.getLocation, com.sun.jna.platform.dnd.DropHandler.paintDropTarget
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dragExit(java.awt.dnd.DropTargetEvent arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "exit(tgt)"
        // Вызовы методов: com.sun.jna.platform.dnd.DropHandler.describe, com.sun.jna.platform.dnd.DropHandler.paintDropTarget
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dropActionChanged(java.awt.dnd.DropTargetDragEvent arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "change(tgt)"
        // Вызовы методов: com.sun.jna.platform.dnd.DropHandler.describe, com.sun.jna.platform.dnd.DropHandler.acceptOrReject, java.awt.dnd.DropTargetDragEvent.getLocation, com.sun.jna.platform.dnd.DropHandler.paintDropTarget
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drop(java.awt.dnd.DropTargetDropEvent arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "drop(tgt)"
        // Вызовы методов: com.sun.jna.platform.dnd.DropHandler.describe, com.sun.jna.platform.dnd.DropHandler.getDropAction, java.awt.dnd.DropTargetDropEvent.acceptDrop, com.sun.jna.platform.dnd.DropHandler.drop, java.awt.dnd.DropTargetDropEvent.dropComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isSupported(java.awt.datatransfer.DataFlavor[] arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.Arrays.asList, java.util.HashSet.<init>, java.util.Set.retainAll, java.util.Set.isEmpty
        // Доступ к полям: com.sun.jna.platform.dnd.DropHandler.acceptedFlavors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void paintDropTarget(java.awt.dnd.DropTargetEvent arg0, int arg1, java.awt.Point arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.jna.platform.dnd.DropTargetPainter.paintDropTarget
        // Доступ к полям: com.sun.jna.platform.dnd.DropHandler.painter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean canDrop(java.awt.dnd.DropTargetEvent arg0, int arg1, java.awt.Point arg2) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract void drop(java.awt.dnd.DropTargetDropEvent arg0, int arg1) throws java.awt.datatransfer.UnsupportedFlavorException, java.io.IOException;

}
