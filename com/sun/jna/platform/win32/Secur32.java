package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/Secur32.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface Secur32 implements com.sun.jna.win32.StdCallLibrary {

    // ========== ПОЛЯ ==========
    public static final com.sun.jna.platform.win32.Secur32 INSTANCE;

    // ========== МЕТОДЫ ==========

    public abstract boolean GetUserNameEx(int arg0, char[] arg1, com.sun.jna.ptr.IntByReference arg2);

    public abstract int AcquireCredentialsHandle(java.lang.String arg0, java.lang.String arg1, com.sun.jna.NativeLong arg2, com.sun.jna.platform.win32.WinNT$LUID arg3, com.sun.jna.Pointer arg4, com.sun.jna.Pointer arg5, com.sun.jna.Pointer arg6, com.sun.jna.platform.win32.Sspi$CredHandle arg7, com.sun.jna.platform.win32.Sspi$TimeStamp arg8);

    public abstract int InitializeSecurityContext(com.sun.jna.platform.win32.Sspi$CredHandle arg0, com.sun.jna.platform.win32.Sspi$CtxtHandle arg1, java.lang.String arg2, com.sun.jna.NativeLong arg3, com.sun.jna.NativeLong arg4, com.sun.jna.NativeLong arg5, com.sun.jna.platform.win32.Sspi$SecBufferDesc arg6, com.sun.jna.NativeLong arg7, com.sun.jna.platform.win32.Sspi$CtxtHandle arg8, com.sun.jna.platform.win32.Sspi$SecBufferDesc arg9, com.sun.jna.ptr.NativeLongByReference arg10, com.sun.jna.platform.win32.Sspi$TimeStamp arg11);

    public abstract int DeleteSecurityContext(com.sun.jna.platform.win32.Sspi$CtxtHandle arg0);

    public abstract int FreeCredentialsHandle(com.sun.jna.platform.win32.Sspi$CredHandle arg0);

    public abstract int AcceptSecurityContext(com.sun.jna.platform.win32.Sspi$CredHandle arg0, com.sun.jna.platform.win32.Sspi$CtxtHandle arg1, com.sun.jna.platform.win32.Sspi$SecBufferDesc arg2, com.sun.jna.NativeLong arg3, com.sun.jna.NativeLong arg4, com.sun.jna.platform.win32.Sspi$CtxtHandle arg5, com.sun.jna.platform.win32.Sspi$SecBufferDesc arg6, com.sun.jna.ptr.NativeLongByReference arg7, com.sun.jna.platform.win32.Sspi$TimeStamp arg8);

    public abstract int EnumerateSecurityPackages(com.sun.jna.ptr.IntByReference arg0, com.sun.jna.platform.win32.Sspi$PSecPkgInfo$ByReference arg1);

    public abstract int FreeContextBuffer(com.sun.jna.Pointer arg0);

    public abstract int QuerySecurityContextToken(com.sun.jna.platform.win32.Sspi$CtxtHandle arg0, com.sun.jna.platform.win32.WinNT$HANDLEByReference arg1);

    public abstract int ImpersonateSecurityContext(com.sun.jna.platform.win32.Sspi$CtxtHandle arg0);

    public abstract int RevertSecurityContext(com.sun.jna.platform.win32.Sspi$CtxtHandle arg0);

}
