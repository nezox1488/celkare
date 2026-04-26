package com.sun.glass.ui;

// Декомпилировано с демаппингом из: com/sun/glass/ui/Cursor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Cursor {

    // ========== ПОЛЯ ==========
    public static final int CURSOR_NONE = -1;
    public static final int CURSOR_CUSTOM = 0;
    public static final int CURSOR_DEFAULT = 1;
    public static final int CURSOR_TEXT = 2;
    public static final int CURSOR_CROSSHAIR = 3;
    public static final int CURSOR_CLOSED_HAND = 4;
    public static final int CURSOR_OPEN_HAND = 5;
    public static final int CURSOR_POINTING_HAND = 6;
    public static final int CURSOR_RESIZE_LEFT = 7;
    public static final int CURSOR_RESIZE_RIGHT = 8;
    public static final int CURSOR_RESIZE_UP = 9;
    public static final int CURSOR_RESIZE_DOWN = 10;
    public static final int CURSOR_RESIZE_LEFTRIGHT = 11;
    public static final int CURSOR_RESIZE_UPDOWN = 12;
    public static final int CURSOR_DISAPPEAR = 13;
    public static final int CURSOR_WAIT = 14;
    public static final int CURSOR_RESIZE_SOUTHWEST = 15;
    public static final int CURSOR_RESIZE_SOUTHEAST = 16;
    public static final int CURSOR_RESIZE_NORTHWEST = 17;
    public static final int CURSOR_RESIZE_NORTHEAST = 18;
    public static final int CURSOR_MOVE = 19;
    private static final int CURSOR_MAX = 19;
    private final int type;
    private long ptr;

    // ========== МЕТОДЫ ==========

    protected Cursor(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.<init>, com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Cursor.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Cursor(int arg0, int arg1, com.sun.glass.ui.Pixels arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Cursor.<init>, com.sun.glass.ui.Cursor._createCursor
        // Доступ к полям: com.sun.glass.ui.Cursor.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getType() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Cursor.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final long getNativeCursor() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Cursor.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void setVisible(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application.staticCursor_setVisible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.glass.ui.Size getBestSize(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application.staticCursor_getBestSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract long _createCursor(int arg0, int arg1, com.sun.glass.ui.Pixels arg2);

}
