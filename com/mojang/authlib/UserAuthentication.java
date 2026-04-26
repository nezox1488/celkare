package com.mojang.authlib;

// Декомпилировано с демаппингом из: com/mojang/authlib/UserAuthentication.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface UserAuthentication {

    // ========== МЕТОДЫ ==========

    public abstract boolean canLogIn();

    public abstract void logIn() throws com.mojang.authlib.exceptions.AuthenticationException;

    public abstract void logOut();

    public abstract boolean isLoggedIn();

    public abstract boolean canPlayOnline();

    public abstract com.mojang.authlib.GameProfile[] getAvailableProfiles();

    public abstract com.mojang.authlib.GameProfile getSelectedProfile();

    public abstract void selectGameProfile(com.mojang.authlib.GameProfile arg0) throws com.mojang.authlib.exceptions.AuthenticationException;

    public abstract void loadFromStorage(java.util.Map arg0);

    public abstract java.util.Map saveForStorage();

    public abstract void setUsername(java.lang.String arg0);

    public abstract void setPassword(java.lang.String arg0);

    public abstract java.lang.String getAuthenticatedToken();

    public abstract java.lang.String getUserID();

    public abstract com.mojang.authlib.properties.PropertyMap getUserProperties();

    public abstract com.mojang.authlib.UserType getUserType();

}
