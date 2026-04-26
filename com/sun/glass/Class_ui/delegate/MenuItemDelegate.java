package com.sun.glass.ui.delegate;

// Декомпилировано с демаппингом из: com/sun/glass/ui/delegate/MenuItemDelegate.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface MenuItemDelegate {

    // ========== МЕТОДЫ ==========

    public abstract boolean createMenuItem(java.lang.String arg0, com.sun.glass.ui.MenuItem$Callback arg1, int arg2, int arg3, com.sun.glass.ui.Pixels arg4, boolean arg5, boolean arg6);

    public abstract boolean setTitle(java.lang.String arg0);

    public abstract boolean setCallback(com.sun.glass.ui.MenuItem$Callback arg0);

    public abstract boolean setShortcut(int arg0, int arg1);

    public abstract boolean setPixels(com.sun.glass.ui.Pixels arg0);

    public abstract boolean setEnabled(boolean arg0);

    public abstract boolean setChecked(boolean arg0);

}
