package com.mojang.authlib;

// Декомпилировано с демаппингом из: com/mojang/authlib/BaseUserAuthentication.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class BaseUserAuthentication implements com.mojang.authlib.UserAuthentication {

    // ========== ПОЛЯ ==========
    protected static final java.lang.String STORAGE_KEY_PROFILE_NAME = "displayName";
    protected static final java.lang.String STORAGE_KEY_PROFILE_ID = "uuid";
    protected static final java.lang.String STORAGE_KEY_PROFILE_PROPERTIES = "profileProperties";
    protected static final java.lang.String STORAGE_KEY_USER_NAME = "username";
    protected static final java.lang.String STORAGE_KEY_USER_ID = "userid";
    protected static final java.lang.String STORAGE_KEY_USER_PROPERTIES = "userProperties";
    private static final org.apache.logging.log4j.Logger LOGGER;
    private final com.mojang.authlib.AuthenticationService authenticationService;
    private final com.mojang.authlib.properties.PropertyMap userProperties;
    private java.lang.String userid;
    private java.lang.String username;
    private java.lang.String password;
    private com.mojang.authlib.GameProfile selectedProfile;
    private com.mojang.authlib.UserType userType;

    // ========== МЕТОДЫ ==========

    protected BaseUserAuthentication(com.mojang.authlib.AuthenticationService arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, com.mojang.authlib.properties.PropertyMap.<init>, org.apache.commons.lang3.Validate.notNull
        // Доступ к полям: com.mojang.authlib.BaseUserAuthentication.userProperties, com.mojang.authlib.BaseUserAuthentication.authenticationService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean canLogIn() {
        // Байткод инструкций: 17
        // Вызовы методов: com.mojang.authlib.BaseUserAuthentication.canPlayOnline, com.mojang.authlib.BaseUserAuthentication.getUsername, org.apache.commons.lang3.StringUtils.isNotBlank, com.mojang.authlib.BaseUserAuthentication.getPassword
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void logOut() {
        // Байткод инструкций: 18
        // Вызовы методов: com.mojang.authlib.BaseUserAuthentication.setSelectedProfile, com.mojang.authlib.BaseUserAuthentication.getModifiableUserProperties, com.mojang.authlib.properties.PropertyMap.clear, com.mojang.authlib.BaseUserAuthentication.setUserType
        // Доступ к полям: com.mojang.authlib.BaseUserAuthentication.password, com.mojang.authlib.BaseUserAuthentication.userid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isLoggedIn() {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.authlib.BaseUserAuthentication.getSelectedProfile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.lang.String getUsername() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.authlib.BaseUserAuthentication.username
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setUsername(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Cannot change username whilst ..."
        // Вызовы методов: com.mojang.authlib.BaseUserAuthentication.isLoggedIn, com.mojang.authlib.BaseUserAuthentication.canPlayOnline, java.lang.IllegalStateException.<init>
        // Доступ к полям: com.mojang.authlib.BaseUserAuthentication.username
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String getPassword() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.authlib.BaseUserAuthentication.password
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPassword(java.lang.String arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "Cannot set password whilst log..."
        // Вызовы методов: com.mojang.authlib.BaseUserAuthentication.isLoggedIn, com.mojang.authlib.BaseUserAuthentication.canPlayOnline, org.apache.commons.lang3.StringUtils.isNotBlank, java.lang.IllegalStateException.<init>
        // Доступ к полям: com.mojang.authlib.BaseUserAuthentication.password
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void loadFromStorage(java.util.Map arg0) {
        // Байткод инструкций: 195
        // Строковые константы: "username", "userid", "userid" и еще 16
        // Вызовы методов: com.mojang.authlib.BaseUserAuthentication.logOut, java.util.Map.get, java.lang.String.valueOf, com.mojang.authlib.BaseUserAuthentication.setUsername, java.util.Map.containsKey и другие...
        // Доступ к полям: com.mojang.authlib.BaseUserAuthentication.userid, com.mojang.authlib.BaseUserAuthentication.username, com.mojang.authlib.BaseUserAuthentication.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map saveForStorage() {
        // Байткод инструкций: 163
        // Строковые константы: "username", "userid", "username" и еще 10
        // Вызовы методов: java.util.HashMap.<init>, com.mojang.authlib.BaseUserAuthentication.getUsername, java.util.HashMap.put, com.mojang.authlib.BaseUserAuthentication.getUserID, com.mojang.authlib.BaseUserAuthentication.getUserProperties и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.GameProfile getSelectedProfile() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.authlib.BaseUserAuthentication.selectedProfile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void setSelectedProfile(com.mojang.authlib.GameProfile arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.mojang.authlib.BaseUserAuthentication.selectedProfile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 69
        // Строковые константы: "{", "Logged in as ", " / " и еще 5
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.StringBuilder.append, com.mojang.authlib.BaseUserAuthentication.isLoggedIn и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.AuthenticationService getAuthenticationService() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.authlib.BaseUserAuthentication.authenticationService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getUserID() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.authlib.BaseUserAuthentication.userid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.properties.PropertyMap getUserProperties() {
        // Байткод инструкций: 19
        // Вызовы методов: com.mojang.authlib.BaseUserAuthentication.isLoggedIn, com.mojang.authlib.properties.PropertyMap.<init>, com.mojang.authlib.BaseUserAuthentication.getModifiableUserProperties, com.mojang.authlib.properties.PropertyMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.mojang.authlib.properties.PropertyMap getModifiableUserProperties() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.authlib.BaseUserAuthentication.userProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.UserType getUserType() {
        // Байткод инструкций: 16
        // Вызовы методов: com.mojang.authlib.BaseUserAuthentication.isLoggedIn
        // Доступ к полям: com.mojang.authlib.BaseUserAuthentication.userType, com.mojang.authlib.UserType.LEGACY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void setUserType(com.mojang.authlib.UserType arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.mojang.authlib.BaseUserAuthentication.userType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setUserid(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.mojang.authlib.BaseUserAuthentication.userid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
