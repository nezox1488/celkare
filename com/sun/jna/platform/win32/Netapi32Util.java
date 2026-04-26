package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/Netapi32Util.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class Netapi32Util {

    // ========== МЕТОДЫ ==========

    public Netapi32Util() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String getDCName() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.platform.win32.Netapi32Util.getDCName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDCName(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 60
        // Вызовы методов: com.sun.jna.ptr.PointerByReference.<init>, com.sun.jna.platform.win32.Netapi32.NetGetDCName, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.ptr.PointerByReference.getValue, com.sun.jna.Pointer.getString и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Netapi32.INSTANCE, com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getJoinStatus() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.platform.win32.Netapi32Util.getJoinStatus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getJoinStatus(java.lang.String arg0) {
        // Байткод инструкций: 69
        // Вызовы методов: com.sun.jna.ptr.PointerByReference.<init>, com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.platform.win32.Netapi32.NetGetJoinInformation, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.ptr.IntByReference.getValue и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Netapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String getDomainName(java.lang.String arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: com.sun.jna.ptr.PointerByReference.<init>, com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.platform.win32.Netapi32.NetGetJoinInformation, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.ptr.PointerByReference.getValue и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Netapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.Netapi32Util$LocalGroup[] getLocalGroups() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.platform.win32.Netapi32Util.getLocalGroups
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.Netapi32Util$LocalGroup[] getLocalGroups(java.lang.String arg0) {
        // Байткод инструкций: 140
        // Вызовы методов: com.sun.jna.ptr.PointerByReference.<init>, com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.platform.win32.Netapi32.NetLocalGroupEnum, com.sun.jna.ptr.PointerByReference.getValue, com.sun.jna.platform.win32.Win32Exception.<init> и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Netapi32.INSTANCE, com.sun.jna.Pointer.NULL, com.sun.jna.platform.win32.LMAccess$LOCALGROUP_INFO_1.lgrui1_name, com.sun.jna.platform.win32.Netapi32Util$LocalGroup.name, com.sun.jna.platform.win32.LMAccess$LOCALGROUP_INFO_1.lgrui1_comment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.Netapi32Util$Group[] getGlobalGroups() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.platform.win32.Netapi32Util.getGlobalGroups
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.Netapi32Util$Group[] getGlobalGroups(java.lang.String arg0) {
        // Байткод инструкций: 140
        // Вызовы методов: com.sun.jna.ptr.PointerByReference.<init>, com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.platform.win32.Netapi32.NetGroupEnum, com.sun.jna.ptr.PointerByReference.getValue, com.sun.jna.platform.win32.Win32Exception.<init> и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Netapi32.INSTANCE, com.sun.jna.Pointer.NULL, com.sun.jna.platform.win32.LMAccess$GROUP_INFO_1.grpi1_name, com.sun.jna.platform.win32.Netapi32Util$LocalGroup.name, com.sun.jna.platform.win32.LMAccess$GROUP_INFO_1.grpi1_comment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.Netapi32Util$User[] getUsers() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.platform.win32.Netapi32Util.getUsers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.Netapi32Util$User[] getUsers(java.lang.String arg0) {
        // Байткод инструкций: 136
        // Вызовы методов: com.sun.jna.ptr.PointerByReference.<init>, com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.platform.win32.Netapi32.NetUserEnum, com.sun.jna.ptr.PointerByReference.getValue, com.sun.jna.platform.win32.Win32Exception.<init> и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Netapi32.INSTANCE, com.sun.jna.Pointer.NULL, com.sun.jna.platform.win32.LMAccess$USER_INFO_1.usri1_name, com.sun.jna.platform.win32.Netapi32Util$User.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.Netapi32Util$Group[] getCurrentUserLocalGroups() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.platform.win32.Secur32Util.getUserNameEx, com.sun.jna.platform.win32.Netapi32Util.getUserLocalGroups
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.Netapi32Util$Group[] getUserLocalGroups(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.platform.win32.Netapi32Util.getUserLocalGroups
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.Netapi32Util$Group[] getUserLocalGroups(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 130
        // Вызовы методов: com.sun.jna.ptr.PointerByReference.<init>, com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.platform.win32.Netapi32.NetUserGetLocalGroups, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.ptr.PointerByReference.getValue и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Netapi32.INSTANCE, com.sun.jna.platform.win32.LMAccess$LOCALGROUP_USERS_INFO_0.lgrui0_name, com.sun.jna.platform.win32.Netapi32Util$LocalGroup.name, com.sun.jna.Pointer.NULL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.Netapi32Util$Group[] getUserGroups(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.platform.win32.Netapi32Util.getUserGroups
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.Netapi32Util$Group[] getUserGroups(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 129
        // Вызовы методов: com.sun.jna.ptr.PointerByReference.<init>, com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.platform.win32.Netapi32.NetUserGetGroups, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.ptr.PointerByReference.getValue и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Netapi32.INSTANCE, com.sun.jna.platform.win32.LMAccess$GROUP_USERS_INFO_0.grui0_name, com.sun.jna.platform.win32.Netapi32Util$Group.name, com.sun.jna.Pointer.NULL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.Netapi32Util$DomainController getDC() {
        // Байткод инструкций: 88
        // Вызовы методов: com.sun.jna.platform.win32.DsGetDC$PDOMAIN_CONTROLLER_INFO$ByReference.<init>, com.sun.jna.platform.win32.Netapi32.DsGetDcName, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.platform.win32.Netapi32Util$DomainController.<init>, com.sun.jna.WString.toString и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Netapi32.INSTANCE, com.sun.jna.platform.win32.DsGetDC$PDOMAIN_CONTROLLER_INFO$ByReference.dci, com.sun.jna.platform.win32.DsGetDC$DOMAIN_CONTROLLER_INFO$ByReference.DomainControllerAddress, com.sun.jna.platform.win32.Netapi32Util$DomainController.address, com.sun.jna.platform.win32.DsGetDC$DOMAIN_CONTROLLER_INFO$ByReference.DomainControllerAddressType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.Netapi32Util$DomainTrust[] getDomainTrusts() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.platform.win32.Netapi32Util.getDomainTrusts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.Netapi32Util$DomainTrust[] getDomainTrusts(java.lang.String arg0) {
        // Байткод инструкций: 140
        // Числовые константы: 63
        // Вызовы методов: com.sun.jna.ptr.NativeLongByReference.<init>, com.sun.jna.platform.win32.DsGetDC$PDS_DOMAIN_TRUSTS$ByReference.<init>, com.sun.jna.NativeLong.<init>, com.sun.jna.platform.win32.Netapi32.DsEnumerateDomainTrusts, com.sun.jna.platform.win32.Win32Exception.<init> и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Netapi32.INSTANCE, com.sun.jna.platform.win32.DsGetDC$DS_DOMAIN_TRUSTS.DnsDomainName, com.sun.jna.platform.win32.Netapi32Util$DomainTrust.DnsDomainName, com.sun.jna.platform.win32.DsGetDC$DS_DOMAIN_TRUSTS.NetbiosDomainName, com.sun.jna.platform.win32.Netapi32Util$DomainTrust.NetbiosDomainName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.Netapi32Util$UserInfo getUserInfo(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.platform.win32.Netapi32Util.getDCName, com.sun.jna.platform.win32.Netapi32Util.getUserInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.jna.platform.win32.Netapi32Util$UserInfo getUserInfo(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 90
        // Вызовы методов: com.sun.jna.ptr.PointerByReference.<init>, com.sun.jna.platform.win32.Netapi32Util.getDCName, com.sun.jna.platform.win32.Netapi32.NetUserGetInfo, com.sun.jna.ptr.PointerByReference.getValue, com.sun.jna.platform.win32.LMAccess$USER_INFO_23.<init> и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Netapi32.INSTANCE, com.sun.jna.platform.win32.LMAccess$USER_INFO_23.usri23_comment, com.sun.jna.platform.win32.Netapi32Util$UserInfo.comment, com.sun.jna.platform.win32.LMAccess$USER_INFO_23.usri23_flags, com.sun.jna.platform.win32.Netapi32Util$UserInfo.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
