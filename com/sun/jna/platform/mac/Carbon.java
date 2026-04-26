package com.sun.jna.platform.mac;

// Декомпилировано с демаппингом из: com/sun/jna/platform/mac/Carbon.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface Carbon {

    // ========== ПОЛЯ ==========
    public static final com.sun.jna.platform.mac.Carbon INSTANCE;
    public static final int cmdKey = 256;
    public static final int shiftKey = 512;
    public static final int optionKey = 2048;
    public static final int controlKey = 4096;

    // ========== МЕТОДЫ ==========

    public abstract com.sun.jna.Pointer GetEventDispatcherTarget();

    public abstract int InstallEventHandler(com.sun.jna.Pointer arg0, com.sun.jna.platform.mac.Carbon$EventHandlerProcPtr arg1, int arg2, com.sun.jna.platform.mac.Carbon$EventTypeSpec[] arg3, com.sun.jna.Pointer arg4, com.sun.jna.ptr.PointerByReference arg5);

    public abstract int RegisterEventHotKey(int arg0, int arg1, com.sun.jna.platform.mac.Carbon$EventHotKeyID$ByValue arg2, com.sun.jna.Pointer arg3, int arg4, com.sun.jna.ptr.PointerByReference arg5);

    public abstract int GetEventParameter(com.sun.jna.Pointer arg0, int arg1, int arg2, com.sun.jna.Pointer arg3, int arg4, java.nio.IntBuffer arg5, com.sun.jna.platform.mac.Carbon$EventHotKeyID arg6);

    public abstract int RemoveEventHandler(com.sun.jna.Pointer arg0);

    public abstract int UnregisterEventHotKey(com.sun.jna.Pointer arg0);

}
