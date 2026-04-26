package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/Advapi32Util.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class Advapi32Util {

    // ========== МЕТОДЫ ==========

    public Advapi32Util() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String getUserName() {
        // Байткод инструкций: 49
        // Вызовы методов: com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.platform.win32.Advapi32.GetUserNameW, com.sun.jna.platform.win32.Kernel32.GetLastError, com.sun.jna.ptr.IntByReference.getValue, com.sun.jna.Native.getLastError
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.Advapi32Util$Account getAccountByName(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.platform.win32.Advapi32Util.getAccountByName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.Advapi32Util$Account getAccountByName(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 172
        // Строковые константы: "LookupAccountNameW was expecte...", "\\", "@" и еще 1
        // Вызовы методов: com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.ptr.PointerByReference.<init>, com.sun.jna.platform.win32.Advapi32.LookupAccountName, java.lang.RuntimeException.<init>, com.sun.jna.platform.win32.Kernel32.GetLastError и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.platform.win32.Kernel32.INSTANCE, com.sun.jna.platform.win32.Advapi32Util$Account.accountType, com.sun.jna.platform.win32.Advapi32Util$Account.name, com.sun.jna.platform.win32.Advapi32Util$Account.domain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.Advapi32Util$Account getAccountBySid(com.sun.jna.platform.win32.WinNT$PSID arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.platform.win32.Advapi32Util.getAccountBySid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.Advapi32Util$Account getAccountBySid(java.lang.String arg0, com.sun.jna.platform.win32.WinNT$PSID arg1) {
        // Байткод инструкций: 121
        // Строковые константы: "LookupAccountSidW was expected...", "\"
        // Вызовы методов: com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.ptr.PointerByReference.<init>, com.sun.jna.platform.win32.Advapi32.LookupAccountSid, java.lang.RuntimeException.<init>, com.sun.jna.platform.win32.Kernel32.GetLastError и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.platform.win32.Kernel32.INSTANCE, com.sun.jna.platform.win32.Advapi32Util$Account.accountType, com.sun.jna.platform.win32.Advapi32Util$Account.name, com.sun.jna.platform.win32.Advapi32Util$Account.domain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String convertSidToStringSid(com.sun.jna.platform.win32.WinNT$PSID arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.sun.jna.ptr.PointerByReference.<init>, com.sun.jna.platform.win32.Advapi32.ConvertSidToStringSid, com.sun.jna.platform.win32.Kernel32.GetLastError, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.ptr.PointerByReference.getValue
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] convertStringSidToSid(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.jna.platform.win32.WinNT$PSIDByReference.<init>, com.sun.jna.platform.win32.Advapi32.ConvertStringSidToSid, com.sun.jna.platform.win32.Kernel32.GetLastError, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.platform.win32.WinNT$PSIDByReference.getValue
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isWellKnownSid(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.jna.platform.win32.WinNT$PSIDByReference.<init>, com.sun.jna.platform.win32.Advapi32.ConvertStringSidToSid, com.sun.jna.platform.win32.Kernel32.GetLastError, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.platform.win32.WinNT$PSIDByReference.getValue
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isWellKnownSid(byte[] arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.jna.platform.win32.WinNT$PSID.<init>, com.sun.jna.platform.win32.Advapi32.IsWellKnownSid
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.sun.jna.platform.win32.Advapi32Util$Account getAccountBySid(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.platform.win32.Advapi32Util.getAccountBySid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.Advapi32Util$Account getAccountBySid(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.jna.platform.win32.Advapi32Util.convertStringSidToSid, com.sun.jna.platform.win32.WinNT$PSID.<init>, com.sun.jna.platform.win32.Advapi32Util.getAccountBySid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.Advapi32Util$Account[] getTokenGroups(com.sun.jna.platform.win32.WinNT$HANDLE arg0) {
        // Байткод инструкций: 122
        // Строковые константы: "Expected GetTokenInformation t..."
        // Вызовы методов: com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.platform.win32.Advapi32.GetTokenInformation, java.lang.RuntimeException.<init>, com.sun.jna.platform.win32.Kernel32.GetLastError, com.sun.jna.platform.win32.Win32Exception.<init> и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.platform.win32.Kernel32.INSTANCE, com.sun.jna.platform.win32.WinNT$SID_AND_ATTRIBUTES.Sid, com.sun.jna.platform.win32.Advapi32Util$Account.sid, com.sun.jna.platform.win32.Advapi32Util$Account.sidString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.Advapi32Util$Account getTokenAccount(com.sun.jna.platform.win32.WinNT$HANDLE arg0) {
        // Байткод инструкций: 57
        // Строковые константы: "Expected GetTokenInformation t..."
        // Вызовы методов: com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.platform.win32.Advapi32.GetTokenInformation, java.lang.RuntimeException.<init>, com.sun.jna.platform.win32.Kernel32.GetLastError, com.sun.jna.platform.win32.Win32Exception.<init> и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.platform.win32.Kernel32.INSTANCE, com.sun.jna.platform.win32.WinNT$TOKEN_USER.User, com.sun.jna.platform.win32.WinNT$SID_AND_ATTRIBUTES.Sid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.Advapi32Util$Account[] getCurrentUserGroups() {
        // Байткод инструкций: 86
        // Вызовы методов: com.sun.jna.platform.win32.WinNT$HANDLEByReference.<init>, com.sun.jna.platform.win32.Kernel32.GetCurrentThread, com.sun.jna.platform.win32.Advapi32.OpenThreadToken, com.sun.jna.platform.win32.Kernel32.GetLastError, com.sun.jna.platform.win32.Win32Exception.<init> и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Kernel32.INSTANCE, com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.platform.win32.WinBase.INVALID_HANDLE_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean registryKeyExists(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1) {
        // Байткод инструкций: 31
        // Числовые константы: 131097
        // Вызовы методов: com.sun.jna.platform.win32.WinReg$HKEYByReference.<init>, com.sun.jna.platform.win32.Advapi32.RegOpenKeyEx, com.sun.jna.platform.win32.WinReg$HKEYByReference.getValue, com.sun.jna.platform.win32.Advapi32.RegCloseKey, com.sun.jna.platform.win32.Win32Exception.<init>
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean registryValueExists(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 142
        // Числовые константы: 131097
        // Вызовы методов: com.sun.jna.platform.win32.WinReg$HKEYByReference.<init>, com.sun.jna.platform.win32.Advapi32.RegOpenKeyEx, com.sun.jna.platform.win32.WinReg$HKEYByReference.getValue, com.sun.jna.platform.win32.Advapi32.RegCloseKey, com.sun.jna.platform.win32.Win32Exception.<init> и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.platform.win32.WinBase.INVALID_HANDLE_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String registryGetStringValue(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 136
        // Строковые константы: "Unexpected registry type ", ", expected REG_SZ or REG_EXPAN..."
        // Числовые константы: 131097
        // Вызовы методов: com.sun.jna.platform.win32.WinReg$HKEYByReference.<init>, com.sun.jna.platform.win32.Advapi32.RegOpenKeyEx, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.platform.win32.WinReg$HKEYByReference.getValue и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String registryGetExpandableStringValue(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 132
        // Строковые константы: "Unexpected registry type ", ", expected REG_SZ"
        // Числовые константы: 131097
        // Вызовы методов: com.sun.jna.platform.win32.WinReg$HKEYByReference.<init>, com.sun.jna.platform.win32.Advapi32.RegOpenKeyEx, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.platform.win32.WinReg$HKEYByReference.getValue и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String[] registryGetStringArray(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 174
        // Строковые константы: "Unexpected registry type ", ", expected REG_SZ"
        // Числовые константы: 131097
        // Вызовы методов: com.sun.jna.platform.win32.WinReg$HKEYByReference.<init>, com.sun.jna.platform.win32.Advapi32.RegOpenKeyEx, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.platform.win32.WinReg$HKEYByReference.getValue и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.Native.WCHAR_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] registryGetBinaryValue(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 131
        // Строковые константы: "Unexpected registry type ", ", expected REG_BINARY"
        // Числовые константы: 131097
        // Вызовы методов: com.sun.jna.platform.win32.WinReg$HKEYByReference.<init>, com.sun.jna.platform.win32.Advapi32.RegOpenKeyEx, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.platform.win32.WinReg$HKEYByReference.getValue и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int registryGetIntValue(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 132
        // Строковые константы: "Unexpected registry type ", ", expected REG_DWORD"
        // Числовые константы: 131097
        // Вызовы методов: com.sun.jna.platform.win32.WinReg$HKEYByReference.<init>, com.sun.jna.platform.win32.Advapi32.RegOpenKeyEx, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.platform.win32.WinReg$HKEYByReference.getValue и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long registryGetLongValue(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 132
        // Строковые константы: "Unexpected registry type ", ", expected REG_QWORD"
        // Числовые константы: 131097
        // Вызовы методов: com.sun.jna.platform.win32.WinReg$HKEYByReference.<init>, com.sun.jna.platform.win32.Advapi32.RegOpenKeyEx, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.platform.win32.WinReg$HKEYByReference.getValue и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean registryCreateKey(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1) {
        // Байткод инструкций: 51
        // Числовые константы: 131097
        // Вызовы методов: com.sun.jna.platform.win32.WinReg$HKEYByReference.<init>, com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.platform.win32.Advapi32.RegCreateKeyEx, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.platform.win32.WinReg$HKEYByReference.getValue и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean registryCreateKey(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 59
        // Вызовы методов: com.sun.jna.platform.win32.WinReg$HKEYByReference.<init>, com.sun.jna.platform.win32.Advapi32.RegOpenKeyEx, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.platform.win32.WinReg$HKEYByReference.getValue, com.sun.jna.platform.win32.Advapi32Util.registryCreateKey и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void registrySetIntValue(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 55
        // Вызовы методов: com.sun.jna.platform.win32.Advapi32.RegSetValueEx, com.sun.jna.platform.win32.Win32Exception.<init> и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void registrySetIntValue(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 58
        // Числовые константы: 131103
        // Вызовы методов: com.sun.jna.platform.win32.WinReg$HKEYByReference.<init>, com.sun.jna.platform.win32.Advapi32.RegOpenKeyEx, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.platform.win32.WinReg$HKEYByReference.getValue, com.sun.jna.platform.win32.Advapi32Util.registrySetIntValue и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void registrySetLongValue(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, long arg2) {
        // Байткод инструкций: 99
        // Числовые константы: 255, 255, 255, 255, 255 и еще 3
        // Вызовы методов: com.sun.jna.platform.win32.Advapi32.RegSetValueEx, com.sun.jna.platform.win32.Win32Exception.<init> и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void registrySetLongValue(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, java.lang.String arg2, long arg3) {
        // Байткод инструкций: 58
        // Числовые константы: 131103
        // Вызовы методов: com.sun.jna.platform.win32.WinReg$HKEYByReference.<init>, com.sun.jna.platform.win32.Advapi32.RegOpenKeyEx, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.platform.win32.WinReg$HKEYByReference.getValue, com.sun.jna.platform.win32.Advapi32Util.registrySetLongValue и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void registrySetStringValue(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.jna.Native.toCharArray, com.sun.jna.platform.win32.Advapi32.RegSetValueEx, com.sun.jna.platform.win32.Win32Exception.<init>
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.Native.WCHAR_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void registrySetStringValue(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 58
        // Числовые константы: 131103
        // Вызовы методов: com.sun.jna.platform.win32.WinReg$HKEYByReference.<init>, com.sun.jna.platform.win32.Advapi32.RegOpenKeyEx, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.platform.win32.WinReg$HKEYByReference.getValue, com.sun.jna.platform.win32.Advapi32Util.registrySetStringValue и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void registrySetExpandableStringValue(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.jna.Native.toCharArray, com.sun.jna.platform.win32.Advapi32.RegSetValueEx, com.sun.jna.platform.win32.Win32Exception.<init>
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.Native.WCHAR_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void registrySetExpandableStringValue(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 58
        // Числовые константы: 131103
        // Вызовы методов: com.sun.jna.platform.win32.WinReg$HKEYByReference.<init>, com.sun.jna.platform.win32.Advapi32.RegOpenKeyEx, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.platform.win32.WinReg$HKEYByReference.getValue, com.sun.jna.platform.win32.Advapi32Util.registrySetExpandableStringValue и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void registrySetStringArray(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, java.lang.String[] arg2) {
        // Байткод инструкций: 95
        // Вызовы методов: java.lang.String.length, com.sun.jna.Memory.<init>, com.sun.jna.Memory.setString, com.sun.jna.Memory.getByteArray, com.sun.jna.platform.win32.Advapi32.RegSetValueEx и другие...
        // Доступ к полям: com.sun.jna.Native.WCHAR_SIZE, com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void registrySetStringArray(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String[] arg3) {
        // Байткод инструкций: 58
        // Числовые константы: 131103
        // Вызовы методов: com.sun.jna.platform.win32.WinReg$HKEYByReference.<init>, com.sun.jna.platform.win32.Advapi32.RegOpenKeyEx, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.platform.win32.WinReg$HKEYByReference.getValue, com.sun.jna.platform.win32.Advapi32Util.registrySetStringArray и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void registrySetBinaryValue(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, byte[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.jna.platform.win32.Advapi32.RegSetValueEx, com.sun.jna.platform.win32.Win32Exception.<init>
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void registrySetBinaryValue(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, java.lang.String arg2, byte[] arg3) {
        // Байткод инструкций: 58
        // Числовые константы: 131103
        // Вызовы методов: com.sun.jna.platform.win32.WinReg$HKEYByReference.<init>, com.sun.jna.platform.win32.Advapi32.RegOpenKeyEx, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.platform.win32.WinReg$HKEYByReference.getValue, com.sun.jna.platform.win32.Advapi32Util.registrySetBinaryValue и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void registryDeleteKey(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.jna.platform.win32.Advapi32.RegDeleteKey, com.sun.jna.platform.win32.Win32Exception.<init>
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void registryDeleteKey(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 57
        // Числовые константы: 131103
        // Вызовы методов: com.sun.jna.platform.win32.WinReg$HKEYByReference.<init>, com.sun.jna.platform.win32.Advapi32.RegOpenKeyEx, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.platform.win32.WinReg$HKEYByReference.getValue, com.sun.jna.platform.win32.Advapi32Util.registryDeleteKey и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void registryDeleteValue(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.jna.platform.win32.Advapi32.RegDeleteValue, com.sun.jna.platform.win32.Win32Exception.<init>
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void registryDeleteValue(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 57
        // Числовые константы: 131103
        // Вызовы методов: com.sun.jna.platform.win32.WinReg$HKEYByReference.<init>, com.sun.jna.platform.win32.Advapi32.RegOpenKeyEx, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.platform.win32.WinReg$HKEYByReference.getValue, com.sun.jna.platform.win32.Advapi32Util.registryDeleteValue и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String[] registryGetKeys(com.sun.jna.platform.win32.WinReg$HKEY arg0) {
        // Байткод инструкций: 91
        // Вызовы методов: com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.platform.win32.Advapi32.RegQueryInfoKey, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.ptr.IntByReference.getValue, java.util.ArrayList.<init> и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String[] registryGetKeys(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1) {
        // Байткод инструкций: 58
        // Числовые константы: 131097
        // Вызовы методов: com.sun.jna.platform.win32.WinReg$HKEYByReference.<init>, com.sun.jna.platform.win32.Advapi32.RegOpenKeyEx, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.platform.win32.WinReg$HKEYByReference.getValue, com.sun.jna.platform.win32.Advapi32Util.registryGetKeys и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.TreeMap registryGetValues(com.sun.jna.platform.win32.WinReg$HKEY arg0) {
        // Байткод инструкций: 234
        // Строковые константы: "Unsupported type: "
        // Вызовы методов: com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.platform.win32.Advapi32.RegQueryInfoKey, com.sun.jna.platform.win32.Win32Exception.<init>, java.util.TreeMap.<init>, com.sun.jna.ptr.IntByReference.getValue и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.Native.WCHAR_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.TreeMap registryGetValues(com.sun.jna.platform.win32.WinReg$HKEY arg0, java.lang.String arg1) {
        // Байткод инструкций: 58
        // Числовые константы: 131097
        // Вызовы методов: com.sun.jna.platform.win32.WinReg$HKEYByReference.<init>, com.sun.jna.platform.win32.Advapi32.RegOpenKeyEx, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.platform.win32.WinReg$HKEYByReference.getValue, com.sun.jna.platform.win32.Advapi32Util.registryGetValues и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getEnvironmentBlock(java.util.Map arg0) {
        // Байткод инструкций: 51
        // Строковые константы: "=", " ", " "
        // Вызовы методов: java.lang.StringBuffer.<init>, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.WinNT$ACCESS_ACEStructure[] getFileSecurity(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 166
        // Строковые константы: "/", "/"
        // Вызовы методов: com.sun.jna.Memory.<init>, com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.WString.<init>, com.sun.jna.platform.win32.Advapi32.GetFileSecurity, com.sun.jna.platform.win32.Kernel32.GetLastError и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.platform.win32.Kernel32.INSTANCE, com.sun.jna.platform.win32.WinNT$ACCESS_ACEStructure.AceFlags, com.sun.jna.platform.win32.WinNT$ACCESS_ACEStructure.Mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
