package com.sun.glass.ui.delegate;

// Декомпилировано с демаппингом из: com/sun/glass/ui/delegate/MenuDelegate.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface MenuDelegate {

    // ========== МЕТОДЫ ==========

    public abstract boolean createMenu(java.lang.String arg0, boolean arg1);

    public abstract boolean setTitle(java.lang.String arg0);

    public abstract boolean setEnabled(boolean arg0);

    public abstract boolean setPixels(com.sun.glass.ui.Pixels arg0);

    public abstract boolean insert(com.sun.glass.ui.delegate.MenuDelegate arg0, int arg1);

    public abstract boolean insert(com.sun.glass.ui.delegate.MenuItemDelegate arg0, int arg1);

    public abstract boolean remove(com.sun.glass.ui.delegate.MenuDelegate arg0, int arg1);

    public abstract boolean remove(com.sun.glass.ui.delegate.MenuItemDelegate arg0, int arg1);

}
