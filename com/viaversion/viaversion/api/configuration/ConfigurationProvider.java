package com.viaversion.viaversion.api.configuration;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/configuration/ConfigurationProvider.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ConfigurationProvider {

    // ========== МЕТОДЫ ==========

    public abstract void set(java.lang.String arg0, java.lang.Object arg1);

    public abstract void saveConfig();

    public abstract void reloadConfig();

    public abstract java.util.Map getValues();

}
