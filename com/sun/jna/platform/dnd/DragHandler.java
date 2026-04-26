package com.sun.jna.platform.dnd;

// Декомпилировано с демаппингом из: com/sun/jna/platform/dnd/DragHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class DragHandler implements java.awt.dnd.DragSourceListener, java.awt.dnd.DragSourceMotionListener, java.awt.dnd.DragGestureListener {

    // ========== ПОЛЯ ==========
    public static final java.awt.Dimension MAX_GHOST_SIZE;
    public static final float DEFAULT_GHOST_ALPHA = 0.5;
    public static final int UNKNOWN_MODIFIERS = -1;
    public static final java.awt.datatransfer.Transferable UNKNOWN_TRANSFERABLE;
    protected static final int MOVE = 2;
    protected static final int COPY = 1;
    protected static final int LINK = 1073741824;
    protected static final int NONE = 0;
    static final int MOVE_MASK = 64;
    static final boolean OSX;
    static final int COPY_MASK;
    static final int LINK_MASK;
    static final int KEY_MASK = 9152;
    private static int modifiers;
    private static java.awt.datatransfer.Transferable transferable;
    private int supportedActions;
    private boolean fixCursor;
    private java.awt.Component dragSource;
    private com.sun.jna.platform.dnd.GhostedDragImage ghost;
    private java.awt.Point imageOffset;
    private java.awt.Dimension maxGhostSize;
    private float ghostAlpha;
    private java.lang.String lastAction;
    private boolean moved;

    // ========== МЕТОДЫ ==========

    static int getModifiers() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.jna.platform.dnd.DragHandler.modifiers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.awt.datatransfer.Transferable getTransferable(java.awt.dnd.DropTargetEvent arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "getTransferable"
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getMethod, java.lang.reflect.Method.invoke, java.awt.dnd.DropTargetDropEvent.getTransferable
        // Доступ к полям: com.sun.jna.platform.dnd.DragHandler.transferable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected DragHandler(java.awt.Component arg0, int arg1) {
        // Байткод инструкций: 82
        // Строковые константы: "DragHandler.alpha", "DragHandler.maxDragImageSize", "x"
        // Числовые константы: 0.5
        // Вызовы методов: java.lang.Object.<init>, java.lang.System.getProperty, java.lang.Float.parseFloat, java.lang.String.split, java.lang.Integer.parseInt и другие...
        // Доступ к полям: com.sun.jna.platform.dnd.DragHandler.fixCursor, com.sun.jna.platform.dnd.DragHandler.MAX_GHOST_SIZE, com.sun.jna.platform.dnd.DragHandler.maxGhostSize, com.sun.jna.platform.dnd.DragHandler.ghostAlpha, com.sun.jna.platform.dnd.DragHandler.dragSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void disableSwingDragSupport(java.awt.Component arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: javax.swing.JTree.setDragEnabled, javax.swing.JList.setDragEnabled, javax.swing.JTable.setDragEnabled, javax.swing.text.JTextComponent.setDragEnabled, javax.swing.JColorChooser.setDragEnabled и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean canDrag(java.awt.dnd.DragGestureEvent arg0) {
        // Байткод инструкций: 53
        // Числовые константы: 1073741824
        // Вызовы методов: java.awt.dnd.DragGestureEvent.getTriggerEvent, java.awt.event.InputEvent.getModifiersEx и другие...
        // Доступ к полям: com.sun.jna.platform.dnd.DragHandler.supportedActions, com.sun.jna.platform.dnd.DragHandler.COPY_MASK, com.sun.jna.platform.dnd.DragHandler.LINK_MASK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void setModifiers(int arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.platform.dnd.DragHandler.modifiers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.awt.datatransfer.Transferable getTransferable(java.awt.dnd.DragGestureEvent arg0);

    protected javax.swing.Icon getDragIcon(java.awt.dnd.DragGestureEvent arg0, java.awt.Point arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void dragStarted(java.awt.dnd.DragGestureEvent arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dragGestureRecognized(java.awt.dnd.DragGestureEvent arg0) {
        // Байткод инструкций: 158
        // Вызовы методов: java.awt.dnd.DragGestureEvent.getDragAction, com.sun.jna.platform.dnd.DragHandler.canDrag, java.awt.dnd.DragGestureEvent.getTriggerEvent, java.awt.event.InputEvent.getModifiersEx, com.sun.jna.platform.dnd.DragHandler.setModifiers и другие...
        // Доступ к полям: com.sun.jna.platform.dnd.DragHandler.supportedActions, java.awt.Point.x, java.awt.Point.y, com.sun.jna.platform.dnd.DragHandler.imageOffset, com.sun.jna.platform.dnd.DragHandler.dragSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected javax.swing.Icon scaleDragIcon(javax.swing.Icon arg0, java.awt.Point arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.awt.Image createDragImage(java.awt.GraphicsConfiguration arg0, javax.swing.Icon arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: javax.swing.Icon.getIconWidth, javax.swing.Icon.getIconHeight, java.awt.GraphicsConfiguration.createCompatibleImage, java.awt.image.BufferedImage.getGraphics, java.awt.Graphics2D.setComposite
        // Доступ к полям: java.awt.AlphaComposite.Clear, com.sun.jna.platform.dnd.DragHandler.ghostAlpha, com.sun.jna.platform.dnd.DragHandler.dragSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int reduce(int arg0) {
        // Байткод инструкций: 22
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.awt.Cursor getCursorForAction(int arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: java.awt.dnd.DragSource.DefaultMoveDrop, java.awt.dnd.DragSource.DefaultCopyDrop, java.awt.dnd.DragSource.DefaultLinkDrop, java.awt.dnd.DragSource.DefaultMoveNoDrop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int getAcceptableDropAction(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.platform.dnd.DragHandler.reduce
        // Доступ к полям: com.sun.jna.platform.dnd.DragHandler.supportedActions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int getDropAction(java.awt.dnd.DragSourceEvent arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.awt.dnd.DragSourceDragEvent.getDropAction, java.awt.dnd.DragSourceDropEvent.getDropAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int adjustDropAction(java.awt.dnd.DragSourceEvent arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.jna.platform.dnd.DragHandler.getDropAction, java.awt.dnd.DragSourceDragEvent.getGestureModifiersEx, java.awt.dnd.DragSourceDragEvent.getTargetActions, com.sun.jna.platform.dnd.DragHandler.getAcceptableDropAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void updateCursor(java.awt.dnd.DragSourceEvent arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.jna.platform.dnd.DragHandler.adjustDropAction, com.sun.jna.platform.dnd.DragHandler.getCursorForAction, java.awt.dnd.DragSourceEvent.getDragSourceContext, java.awt.dnd.DragSourceContext.setCursor
        // Доступ к полям: com.sun.jna.platform.dnd.DragHandler.fixCursor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String actionString(int arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "MOVE", "MOVE|COPY", "MOVE|LINK" и еще 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void describe(java.lang.String arg0, java.awt.dnd.DragSourceEvent arg1) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dragDropEnd(java.awt.dnd.DragSourceDropEvent arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "end"
        // Вызовы методов: com.sun.jna.platform.dnd.DragHandler.describe, com.sun.jna.platform.dnd.DragHandler.setModifiers, java.awt.dnd.DragSourceDropEvent.getDropSuccess, com.sun.jna.platform.dnd.GhostedDragImage.dispose, com.sun.jna.platform.dnd.GhostedDragImage.returnToOrigin
        // Доступ к полям: com.sun.jna.platform.dnd.DragHandler.UNKNOWN_TRANSFERABLE, com.sun.jna.platform.dnd.DragHandler.transferable, com.sun.jna.platform.dnd.DragHandler.ghost, com.sun.jna.platform.dnd.DragHandler.moved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.awt.Point getImageLocation(java.awt.Point arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.awt.Point.translate
        // Доступ к полям: com.sun.jna.platform.dnd.DragHandler.imageOffset, java.awt.Point.x, java.awt.Point.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void dragEnter(java.awt.dnd.DragSourceDragEvent arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "enter"
        // Вызовы методов: com.sun.jna.platform.dnd.DragHandler.describe, java.awt.dnd.DragSourceDragEvent.getLocation, com.sun.jna.platform.dnd.DragHandler.getImageLocation, com.sun.jna.platform.dnd.GhostedDragImage.move, com.sun.jna.platform.dnd.DragHandler.updateCursor
        // Доступ к полям: com.sun.jna.platform.dnd.DragHandler.ghost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dragMouseMoved(java.awt.dnd.DragSourceDragEvent arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "move"
        // Вызовы методов: com.sun.jna.platform.dnd.DragHandler.describe, java.awt.dnd.DragSourceDragEvent.getLocation, com.sun.jna.platform.dnd.DragHandler.getImageLocation, com.sun.jna.platform.dnd.GhostedDragImage.move, com.sun.jna.platform.dnd.DragHandler.updateCursor
        // Доступ к полям: com.sun.jna.platform.dnd.DragHandler.ghost, com.sun.jna.platform.dnd.DragHandler.moved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dragOver(java.awt.dnd.DragSourceDragEvent arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "over"
        // Вызовы методов: com.sun.jna.platform.dnd.DragHandler.describe, java.awt.dnd.DragSourceDragEvent.getLocation, com.sun.jna.platform.dnd.DragHandler.getImageLocation, com.sun.jna.platform.dnd.GhostedDragImage.move, com.sun.jna.platform.dnd.DragHandler.updateCursor
        // Доступ к полям: com.sun.jna.platform.dnd.DragHandler.ghost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dragExit(java.awt.dnd.DragSourceEvent arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "exit"
        // Вызовы методов: com.sun.jna.platform.dnd.DragHandler.describe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dropActionChanged(java.awt.dnd.DragSourceDragEvent arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "change"
        // Вызовы методов: com.sun.jna.platform.dnd.DragHandler.describe, java.awt.dnd.DragSourceDragEvent.getGestureModifiersEx, com.sun.jna.platform.dnd.DragHandler.setModifiers, java.awt.dnd.DragSourceDragEvent.getLocation, com.sun.jna.platform.dnd.DragHandler.getImageLocation
        // Доступ к полям: com.sun.jna.platform.dnd.DragHandler.ghost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
