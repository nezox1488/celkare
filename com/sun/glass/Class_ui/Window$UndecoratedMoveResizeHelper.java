package com.sun.glass.ui;

// Декомпилировано с демаппингом из: com/sun/glass/ui/Window$UndecoratedMoveResizeHelper.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class Window$UndecoratedMoveResizeHelper {

    // ========== ПОЛЯ ==========
    com.sun.glass.ui.Window$TrackingRectangle moveRect;
    com.sun.glass.ui.Window$TrackingRectangle resizeRect;
    boolean inMove;
    boolean inResize;
    int startMouseX;
    int startMouseY;
    int startX;
    int startY;
    int startWidth;
    int startHeight;
    final com.sun.glass.ui.Window this$0;

    // ========== МЕТОДЫ ==========

    Window$UndecoratedMoveResizeHelper(com.sun.glass.ui.Window arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Object.<init>, com.sun.glass.ui.Window$TrackingRectangle.<init>
        // Доступ к полям: com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.this$0, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.moveRect, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.resizeRect, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.inMove, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.inResize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setMoveRectangle(int arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.glass.ui.Window.getWidth
        // Доступ к полям: com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.moveRect, com.sun.glass.ui.Window$TrackingRectangle.size, com.sun.glass.ui.Window$TrackingRectangle.x, com.sun.glass.ui.Window$TrackingRectangle.y, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean shouldStartMove(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Window$TrackingRectangle.contains
        // Доступ к полям: com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.moveRect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean inMove() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.inMove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void startMove(int arg0, int arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.glass.ui.Window.getX, com.sun.glass.ui.Window.getY
        // Доступ к полям: com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.inMove, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.startMouseX, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.startMouseY, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.this$0, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.startX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void deltaMove(int arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.glass.ui.Window.setPosition
        // Доступ к полям: com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.startMouseX, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.startMouseY, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.this$0, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.startX, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.startY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void stopMove() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.inMove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setResizeRectangle(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.sun.glass.ui.Window.getWidth, com.sun.glass.ui.Window.getHeight
        // Доступ к полям: com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.resizeRect, com.sun.glass.ui.Window$TrackingRectangle.size, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.this$0, com.sun.glass.ui.Window$TrackingRectangle.x, com.sun.glass.ui.Window$TrackingRectangle.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean shouldStartResize(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Window$TrackingRectangle.contains
        // Доступ к полям: com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.resizeRect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean inResize() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.inResize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void startResize(int arg0, int arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.glass.ui.Window.getWidth, com.sun.glass.ui.Window.getHeight
        // Доступ к полям: com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.inResize, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.startMouseX, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.startMouseY, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.this$0, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.startWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void deltaResize(int arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.glass.ui.Window.setSize
        // Доступ к полям: com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.startMouseX, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.startMouseY, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.this$0, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.startWidth, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.startHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void stopResize() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.inResize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void updateRectangles() {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.setMoveRectangle, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.setResizeRectangle
        // Доступ к полям: com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.moveRect, com.sun.glass.ui.Window$TrackingRectangle.size, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.resizeRect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean handleMouseEvent(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 78
        // Вызовы методов: com.sun.glass.ui.Window.shouldStartUndecoratedMove, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.startMove, com.sun.glass.ui.Window.shouldStartUndecoratedResize, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.startResize, com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.inMove и другие...
        // Доступ к полям: com.sun.glass.ui.Window$UndecoratedMoveResizeHelper.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
