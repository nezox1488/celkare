package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/SetupApi.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface SetupApi implements com.sun.jna.win32.StdCallLibrary {

    // ========== ПОЛЯ ==========
    public static final com.sun.jna.platform.win32.SetupApi INSTANCE;
    public static final com.sun.jna.platform.win32.Guid$GUID GUID_DEVINTERFACE_DISK;
    public static final int DIGCF_DEFAULT = 1;
    public static final int DIGCF_PRESENT = 2;
    public static final int DIGCF_ALLCLASSES = 4;
    public static final int DIGCF_PROFILE = 8;
    public static final int DIGCF_DEVICEINTERFACE = 16;
    public static final int SPDRP_REMOVAL_POLICY = 31;
    public static final int CM_DEVCAP_REMOVABLE = 4;

    // ========== МЕТОДЫ ==========

    public abstract com.sun.jna.platform.win32.WinNT$HANDLE SetupDiGetClassDevs(com.sun.jna.platform.win32.Guid$GUID$ByReference arg0, com.sun.jna.Pointer arg1, com.sun.jna.Pointer arg2, int arg3);

    public abstract boolean SetupDiDestroyDeviceInfoList(com.sun.jna.platform.win32.WinNT$HANDLE arg0);

    public abstract boolean SetupDiEnumDeviceInterfaces(com.sun.jna.platform.win32.WinNT$HANDLE arg0, com.sun.jna.Pointer arg1, com.sun.jna.platform.win32.Guid$GUID$ByReference arg2, int arg3, com.sun.jna.platform.win32.SetupApi$SP_DEVICE_INTERFACE_DATA$ByReference arg4);

    public abstract boolean SetupDiGetDeviceInterfaceDetail(com.sun.jna.platform.win32.WinNT$HANDLE arg0, com.sun.jna.platform.win32.SetupApi$SP_DEVICE_INTERFACE_DATA$ByReference arg1, com.sun.jna.Pointer arg2, int arg3, com.sun.jna.ptr.IntByReference arg4, com.sun.jna.platform.win32.SetupApi$SP_DEVINFO_DATA$ByReference arg5);

    public abstract boolean SetupDiGetDeviceRegistryProperty(com.sun.jna.platform.win32.WinNT$HANDLE arg0, com.sun.jna.platform.win32.SetupApi$SP_DEVINFO_DATA$ByReference arg1, int arg2, com.sun.jna.ptr.IntByReference arg3, com.sun.jna.Pointer arg4, int arg5, com.sun.jna.ptr.IntByReference arg6);

}
