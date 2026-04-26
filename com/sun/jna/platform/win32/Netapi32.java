package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/Netapi32.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface Netapi32 implements com.sun.jna.win32.StdCallLibrary {

    // ========== ПОЛЯ ==========
    public static final com.sun.jna.platform.win32.Netapi32 INSTANCE;

    // ========== МЕТОДЫ ==========

    public abstract int NetGetJoinInformation(java.lang.String arg0, com.sun.jna.ptr.PointerByReference arg1, com.sun.jna.ptr.IntByReference arg2);

    public abstract int NetApiBufferFree(com.sun.jna.Pointer arg0);

    public abstract int NetLocalGroupEnum(java.lang.String arg0, int arg1, com.sun.jna.ptr.PointerByReference arg2, int arg3, com.sun.jna.ptr.IntByReference arg4, com.sun.jna.ptr.IntByReference arg5, com.sun.jna.ptr.IntByReference arg6);

    public abstract int NetGetDCName(java.lang.String arg0, java.lang.String arg1, com.sun.jna.ptr.PointerByReference arg2);

    public abstract int NetGroupEnum(java.lang.String arg0, int arg1, com.sun.jna.ptr.PointerByReference arg2, int arg3, com.sun.jna.ptr.IntByReference arg4, com.sun.jna.ptr.IntByReference arg5, com.sun.jna.ptr.IntByReference arg6);

    public abstract int NetUserEnum(java.lang.String arg0, int arg1, int arg2, com.sun.jna.ptr.PointerByReference arg3, int arg4, com.sun.jna.ptr.IntByReference arg5, com.sun.jna.ptr.IntByReference arg6, com.sun.jna.ptr.IntByReference arg7);

    public abstract int NetUserGetGroups(java.lang.String arg0, java.lang.String arg1, int arg2, com.sun.jna.ptr.PointerByReference arg3, int arg4, com.sun.jna.ptr.IntByReference arg5, com.sun.jna.ptr.IntByReference arg6);

    public abstract int NetUserGetLocalGroups(java.lang.String arg0, java.lang.String arg1, int arg2, int arg3, com.sun.jna.ptr.PointerByReference arg4, int arg5, com.sun.jna.ptr.IntByReference arg6, com.sun.jna.ptr.IntByReference arg7);

    public abstract int NetUserAdd(java.lang.String arg0, int arg1, com.sun.jna.Structure arg2, com.sun.jna.ptr.IntByReference arg3);

    public abstract int NetUserDel(java.lang.String arg0, java.lang.String arg1);

    public abstract int NetUserChangePassword(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3);

    public abstract int DsGetDcName(java.lang.String arg0, java.lang.String arg1, com.sun.jna.platform.win32.Guid$GUID arg2, java.lang.String arg3, int arg4, com.sun.jna.platform.win32.DsGetDC$PDOMAIN_CONTROLLER_INFO$ByReference arg5);

    public abstract int DsGetForestTrustInformation(java.lang.String arg0, java.lang.String arg1, int arg2, com.sun.jna.platform.win32.NTSecApi$PLSA_FOREST_TRUST_INFORMATION$ByReference arg3);

    public abstract int DsEnumerateDomainTrusts(java.lang.String arg0, com.sun.jna.NativeLong arg1, com.sun.jna.platform.win32.DsGetDC$PDS_DOMAIN_TRUSTS$ByReference arg2, com.sun.jna.ptr.NativeLongByReference arg3);

    public abstract int NetUserGetInfo(java.lang.String arg0, java.lang.String arg1, int arg2, com.sun.jna.ptr.PointerByReference arg3);

}
