package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/LMAccess.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface LMAccess implements com.sun.jna.win32.StdCallLibrary {

    // ========== ПОЛЯ ==========
    public static final int FILTER_TEMP_DUPLICATE_ACCOUNT = 1;
    public static final int FILTER_NORMAL_ACCOUNT = 2;
    public static final int FILTER_INTERDOMAIN_TRUST_ACCOUNT = 8;
    public static final int FILTER_WORKSTATION_TRUST_ACCOUNT = 16;
    public static final int FILTER_SERVER_TRUST_ACCOUNT = 32;
    public static final int USER_PRIV_MASK = 3;
    public static final int USER_PRIV_GUEST = 0;
    public static final int USER_PRIV_USER = 1;
    public static final int USER_PRIV_ADMIN = 2;

}
