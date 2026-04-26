package com.sun.glass.ui.win;

// Декомпилировано с демаппингом из: com/sun/glass/ui/win/WinMenuImpl.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class WinMenuImpl {

    // ========== ПОЛЯ ==========
    private long ptr;

    // ========== МЕТОДЫ ==========

    private static native void _initIDs();

    WinMenuImpl() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.glass.ui.win.WinMenuImpl.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long getHMENU() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.win.WinMenuImpl.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    boolean create() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.glass.ui.win.WinMenuImpl._create
        // Доступ к полям: com.sun.glass.ui.win.WinMenuImpl.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void destroy() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.glass.ui.win.WinMenuImpl._destroy
        // Доступ к полям: com.sun.glass.ui.win.WinMenuImpl.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean insertSubmenu(com.sun.glass.ui.win.WinMenuDelegate arg0, int arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.glass.ui.win.WinMenuDelegate.setParent, com.sun.glass.ui.win.WinMenuDelegate.getHMENU, com.sun.glass.ui.win.WinMenuDelegate.getOwner, com.sun.glass.ui.Menu.getTitle, com.sun.glass.ui.Menu.isEnabled
        // Доступ к полям: com.sun.glass.ui.win.WinMenuImpl.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean insertItem(com.sun.glass.ui.win.WinMenuItemDelegate arg0, int arg1) {
        // Байткод инструкций: 46
        // Вызовы методов: com.sun.glass.ui.win.WinMenuImpl._insertSeparator, com.sun.glass.ui.win.WinMenuItemDelegate.setParent, com.sun.glass.ui.win.WinMenuItemDelegate.getCmdID, com.sun.glass.ui.win.WinMenuItemDelegate.getOwner, com.sun.glass.ui.MenuItem.getTitle
        // Доступ к полям: com.sun.glass.ui.win.WinMenuImpl.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean removeMenu(com.sun.glass.ui.win.WinMenuDelegate arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.glass.ui.win.WinMenuImpl._removeAtPos, com.sun.glass.ui.win.WinMenuDelegate.setParent
        // Доступ к полям: com.sun.glass.ui.win.WinMenuImpl.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean removeItem(com.sun.glass.ui.win.WinMenuItemDelegate arg0, int arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.glass.ui.win.WinMenuImpl._removeAtPos, com.sun.glass.ui.win.WinMenuItemDelegate.setParent
        // Доступ к полям: com.sun.glass.ui.win.WinMenuImpl.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean setSubmenuTitle(com.sun.glass.ui.win.WinMenuDelegate arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.win.WinMenuDelegate.getHMENU, com.sun.glass.ui.win.WinMenuImpl._setSubmenuTitle
        // Доступ к полям: com.sun.glass.ui.win.WinMenuImpl.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean setItemTitle(com.sun.glass.ui.win.WinMenuItemDelegate arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.win.WinMenuItemDelegate.getCmdID, com.sun.glass.ui.win.WinMenuImpl._setItemTitle
        // Доступ к полям: com.sun.glass.ui.win.WinMenuImpl.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean enableSubmenu(com.sun.glass.ui.win.WinMenuDelegate arg0, boolean arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.win.WinMenuDelegate.getHMENU, com.sun.glass.ui.win.WinMenuImpl._enableSubmenu
        // Доступ к полям: com.sun.glass.ui.win.WinMenuImpl.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean enableItem(com.sun.glass.ui.win.WinMenuItemDelegate arg0, boolean arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.win.WinMenuItemDelegate.getCmdID, com.sun.glass.ui.win.WinMenuImpl._enableItem
        // Доступ к полям: com.sun.glass.ui.win.WinMenuImpl.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean checkItem(com.sun.glass.ui.win.WinMenuItemDelegate arg0, boolean arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.win.WinMenuItemDelegate.getCmdID, com.sun.glass.ui.win.WinMenuImpl._checkItem
        // Доступ к полям: com.sun.glass.ui.win.WinMenuImpl.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean notifyCommand(com.sun.glass.ui.Window arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.glass.ui.win.WinMenuItemDelegate$CommandIDManager.getHandler, com.sun.glass.ui.win.WinMenuItemDelegate.getOwner, com.sun.glass.ui.MenuItem.getCallback, com.sun.glass.ui.MenuItem$Callback.action
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private native long _create();

    private native void _destroy(long arg0);

    private native boolean _insertItem(long arg0, int arg1, int arg2, java.lang.String arg3, boolean arg4, boolean arg5, com.sun.glass.ui.MenuItem$Callback arg6, int arg7, int arg8);

    private native boolean _insertSubmenu(long arg0, int arg1, long arg2, java.lang.String arg3, boolean arg4);

    private native boolean _insertSeparator(long arg0, int arg1);

    private native boolean _removeAtPos(long arg0, int arg1);

    private native boolean _setItemTitle(long arg0, int arg1, java.lang.String arg2);

    private native boolean _setSubmenuTitle(long arg0, long arg1, java.lang.String arg2);

    private native boolean _enableItem(long arg0, int arg1, boolean arg2);

    private native boolean _enableSubmenu(long arg0, long arg1, boolean arg2);

    private native boolean _checkItem(long arg0, int arg1, boolean arg2);

}
