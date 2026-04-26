package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/Advapi32.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface Advapi32 implements com.sun.jna.win32.StdCallLibrary {

    // ========== ПОЛЯ ==========
    public static final com.sun.jna.platform.win32.Advapi32 INSTANCE;

    // ========== МЕТОДЫ ==========

    public abstract boolean GetUserNameW(char[] arg0, com.sun.jna.ptr.IntByReference arg1);

    public abstract boolean LookupAccountName(java.lang.String arg0, java.lang.String arg1, com.sun.jna.platform.win32.WinNT$PSID arg2, com.sun.jna.ptr.IntByReference arg3, char[] arg4, com.sun.jna.ptr.IntByReference arg5, com.sun.jna.ptr.PointerByReference arg6);

    public abstract boolean LookupAccountSid(java.lang.String arg0, com.sun.jna.platform.win32.WinNT$PSID arg1, char[] arg2, com.sun.jna.ptr.IntByReference arg3, char[] arg4, com.sun.jna.ptr.IntByReference arg5, com.sun.jna.ptr.PointerByReference arg6);

    public abstract boolean ConvertSidToStringSid(com.sun.jna.platform.win32.WinNT$PSID arg0, com.sun.jna.ptr.PointerByReference arg1);

    public abstract boolean ConvertStringSidToSid(java.lang.String arg0, com.sun.jna.platform.win32.WinNT$PSIDByReference arg1);

    public abstract int GetLengthSid(com.sun.jna.platform.win32.WinNT$PSID arg0);

    public abstract boolean IsValidSid(com.sun.jna.platform.win32.WinNT$PSID arg0);

    public abstract boolean IsWellKnownSid(com.sun.jna.platform.win32.WinNT$PSID arg0, int arg1);

    public abstract boolean CreateWellKnownSid(int arg0, com.sun.jna.platform.win32.WinNT$PSID arg1, com.sun.jna.platform.win32.WinNT$PSID arg2, com.sun.jna.ptr.IntByReference arg3);

    public abstract boolean LogonUser(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, int arg3, int arg4, com.sun.jna.platform.win32.WinNT$HANDLEByReference arg5);

    public abstract boolean OpenThreadToken(com.sun.jna.platform.win32.WinNT$HANDLE arg0, int arg1, boolean arg2, com.sun.jna.platform.win32.WinNT$HANDLEByReference arg3);

    public abstract boolean OpenProcessToken(com.sun.jna.platform.win32.WinNT$HANDLE arg0, int arg1, com.sun.jna.platform.win32.WinNT$HANDLEByReference arg2);

    public abstract boolean DuplicateToken(com.sun.jna.platform.win32.WinNT$HANDLE arg0, int arg1, com.sun.jna.platform.win32.WinNT$HANDLEByReference arg2);

    public abstract boolean DuplicateTokenEx(com.sun.jna.platform.win32.WinNT$HANDLE arg0, int arg1, com.sun.jna.platform.win32.WinBase$SECURITY_ATTRIBUTES arg2, int arg3, int arg4, com.sun.jna.platform.win32.WinNT$HANDLEByReference arg5);

    public abstract boolean GetTokenInformation(com.sun.jna.platform.win32.WinNT$HANDLE arg0, int arg1, com.sun.jna.Structure arg2, int arg3, com.sun.jna.ptr.IntByReference arg4);

    public abstract boolean ImpersonateLoggedOnUser(com.sun.jna.platform.win32.WinNT$HANDLE arg0);

    public abstract boolean ImpersonateSelf(int arg0);

    public abstract boolean RevertToSelf();

    public abstract int RegOpenKeyEx(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, int arg2, int arg3, com.sun.jna.platform.win32.WinReg$HKEYByReference arg4);

    public abstract int RegQueryValueEx(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, int arg2, com.sun.jna.ptr.IntByReference arg3, char[] arg4, com.sun.jna.ptr.IntByReference arg5);

    public abstract int RegQueryValueEx(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, int arg2, com.sun.jna.ptr.IntByReference arg3, byte[] arg4, com.sun.jna.ptr.IntByReference arg5);

    public abstract int RegQueryValueEx(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, int arg2, com.sun.jna.ptr.IntByReference arg3, com.sun.jna.ptr.IntByReference arg4, com.sun.jna.ptr.IntByReference arg5);

    public abstract int RegQueryValueEx(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, int arg2, com.sun.jna.ptr.IntByReference arg3, com.sun.jna.ptr.LongByReference arg4, com.sun.jna.ptr.IntByReference arg5);

    public abstract int RegQueryValueEx(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, int arg2, com.sun.jna.ptr.IntByReference arg3, com.sun.jna.Pointer arg4, com.sun.jna.ptr.IntByReference arg5);

    public abstract int RegCloseKey(com.sun.jna.platform.win32.WinReg$HKEY arg0);

    public abstract int RegDeleteValue(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1);

    public abstract int RegSetValueEx(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, int arg2, int arg3, char[] arg4, int arg5);

    public abstract int RegSetValueEx(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, int arg2, int arg3, byte[] arg4, int arg5);

    public abstract int RegCreateKeyEx(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, int arg2, java.lang.String arg3, int arg4, int arg5, com.sun.jna.platform.win32.WinBase$SECURITY_ATTRIBUTES arg6, com.sun.jna.platform.win32.WinReg$HKEYByReference arg7, com.sun.jna.ptr.IntByReference arg8);

    public abstract int RegDeleteKey(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1);

    public abstract int RegEnumKeyEx(com.sun.jna.platform.win32.WinReg$HKEY arg0, int arg1, char[] arg2, com.sun.jna.ptr.IntByReference arg3, com.sun.jna.ptr.IntByReference arg4, char[] arg5, com.sun.jna.ptr.IntByReference arg6, com.sun.jna.platform.win32.WinBase$FILETIME arg7);

    public abstract int RegEnumValue(com.sun.jna.platform.win32.WinReg$HKEY arg0, int arg1, char[] arg2, com.sun.jna.ptr.IntByReference arg3, com.sun.jna.ptr.IntByReference arg4, com.sun.jna.ptr.IntByReference arg5, byte[] arg6, com.sun.jna.ptr.IntByReference arg7);

    public abstract int RegQueryInfoKey(com.sun.jna.platform.win32.WinReg$HKEY arg0, char[] arg1, com.sun.jna.ptr.IntByReference arg2, com.sun.jna.ptr.IntByReference arg3, com.sun.jna.ptr.IntByReference arg4, com.sun.jna.ptr.IntByReference arg5, com.sun.jna.ptr.IntByReference arg6, com.sun.jna.ptr.IntByReference arg7, com.sun.jna.ptr.IntByReference arg8, com.sun.jna.ptr.IntByReference arg9, com.sun.jna.ptr.IntByReference arg10, com.sun.jna.platform.win32.WinBase$FILETIME arg11);

    public abstract com.sun.jna.platform.win32.WinNT$HANDLE RegisterEventSource(java.lang.String arg0, java.lang.String arg1);

    public abstract boolean DeregisterEventSource(com.sun.jna.platform.win32.WinNT$HANDLE arg0);

    public abstract com.sun.jna.platform.win32.WinNT$HANDLE OpenEventLog(java.lang.String arg0, java.lang.String arg1);

    public abstract boolean CloseEventLog(com.sun.jna.platform.win32.WinNT$HANDLE arg0);

    public abstract boolean GetNumberOfEventLogRecords(com.sun.jna.platform.win32.WinNT$HANDLE arg0, com.sun.jna.ptr.IntByReference arg1);

    public abstract boolean ReportEvent(com.sun.jna.platform.win32.WinNT$HANDLE arg0, int arg1, int arg2, int arg3, com.sun.jna.platform.win32.WinNT$PSID arg4, int arg5, int arg6, java.lang.String[] arg7, com.sun.jna.Pointer arg8);

    public abstract boolean ClearEventLog(com.sun.jna.platform.win32.WinNT$HANDLE arg0, java.lang.String arg1);

    public abstract boolean BackupEventLog(com.sun.jna.platform.win32.WinNT$HANDLE arg0, java.lang.String arg1);

    public abstract com.sun.jna.platform.win32.WinNT$HANDLE OpenBackupEventLog(java.lang.String arg0, java.lang.String arg1);

    public abstract boolean ReadEventLog(com.sun.jna.platform.win32.WinNT$HANDLE arg0, int arg1, int arg2, com.sun.jna.Pointer arg3, int arg4, com.sun.jna.ptr.IntByReference arg5, com.sun.jna.ptr.IntByReference arg6);

    public abstract boolean GetOldestEventLogRecord(com.sun.jna.platform.win32.WinNT$HANDLE arg0, com.sun.jna.ptr.IntByReference arg1);

    public abstract boolean QueryServiceStatusEx(com.sun.jna.platform.win32.Winsvc$SC_HANDLE arg0, int arg1, com.sun.jna.platform.win32.Winsvc$SERVICE_STATUS_PROCESS arg2, int arg3, com.sun.jna.ptr.IntByReference arg4);

    public abstract boolean ControlService(com.sun.jna.platform.win32.Winsvc$SC_HANDLE arg0, int arg1, com.sun.jna.platform.win32.Winsvc$SERVICE_STATUS arg2);

    public abstract boolean StartService(com.sun.jna.platform.win32.Winsvc$SC_HANDLE arg0, int arg1, java.lang.String[] arg2);

    public abstract boolean CloseServiceHandle(com.sun.jna.platform.win32.Winsvc$SC_HANDLE arg0);

    public abstract com.sun.jna.platform.win32.Winsvc$SC_HANDLE OpenService(com.sun.jna.platform.win32.Winsvc$SC_HANDLE arg0, java.lang.String arg1, int arg2);

    public abstract com.sun.jna.platform.win32.Winsvc$SC_HANDLE OpenSCManager(java.lang.String arg0, java.lang.String arg1, int arg2);

    public abstract boolean CreateProcessAsUser(com.sun.jna.platform.win32.WinNT$HANDLE arg0, java.lang.String arg1, java.lang.String arg2, com.sun.jna.platform.win32.WinBase$SECURITY_ATTRIBUTES arg3, com.sun.jna.platform.win32.WinBase$SECURITY_ATTRIBUTES arg4, boolean arg5, int arg6, java.lang.String arg7, java.lang.String arg8, com.sun.jna.platform.win32.WinBase$STARTUPINFO arg9, com.sun.jna.platform.win32.WinBase$PROCESS_INFORMATION arg10);

    public abstract boolean AdjustTokenPrivileges(com.sun.jna.platform.win32.WinNT$HANDLE arg0, boolean arg1, com.sun.jna.platform.win32.WinNT$TOKEN_PRIVILEGES arg2, int arg3, com.sun.jna.platform.win32.WinNT$TOKEN_PRIVILEGES arg4, com.sun.jna.ptr.IntByReference arg5);

    public abstract boolean LookupPrivilegeName(java.lang.String arg0, com.sun.jna.platform.win32.WinNT$LUID arg1, char[] arg2, com.sun.jna.ptr.IntByReference arg3);

    public abstract boolean LookupPrivilegeValue(java.lang.String arg0, java.lang.String arg1, com.sun.jna.platform.win32.WinNT$LUID arg2);

    public abstract boolean GetFileSecurity(com.sun.jna.WString arg0, int arg1, com.sun.jna.Pointer arg2, int arg3, com.sun.jna.ptr.IntByReference arg4);

}
