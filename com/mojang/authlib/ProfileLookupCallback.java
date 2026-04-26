package com.mojang.authlib;

// Декомпилировано с демаппингом из: com/mojang/authlib/ProfileLookupCallback.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ProfileLookupCallback {

    // ========== МЕТОДЫ ==========

    public abstract void onProfileLookupSucceeded(com.mojang.authlib.GameProfile arg0);

    public abstract void onProfileLookupFailed(com.mojang.authlib.GameProfile arg0, java.lang.Exception arg1);

}
