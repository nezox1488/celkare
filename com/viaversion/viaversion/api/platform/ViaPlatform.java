package com.viaversion.viaversion.api.platform;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/platform/ViaPlatform.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ViaPlatform {

    // ========== МЕТОДЫ ==========

    public abstract java.util.logging.Logger getLogger();

    public abstract java.lang.String getPlatformName();

    public abstract java.lang.String getPlatformVersion();

    public boolean isProxy() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract java.lang.String getPluginVersion();

    public abstract com.viaversion.viaversion.api.platform.PlatformTask runAsync(java.lang.Runnable arg0);

    public abstract com.viaversion.viaversion.api.platform.PlatformTask runSync(java.lang.Runnable arg0);

    public abstract com.viaversion.viaversion.api.platform.PlatformTask runSync(java.lang.Runnable arg0, long arg1);

    public abstract com.viaversion.viaversion.api.platform.PlatformTask runRepeatingSync(java.lang.Runnable arg0, long arg1);

    public abstract com.viaversion.viaversion.api.command.ViaCommandSender[] getOnlinePlayers();

    public abstract void sendMessage(java.util.UUID arg0, java.lang.String arg1);

    public abstract boolean kickPlayer(java.util.UUID arg0, java.lang.String arg1);

    public boolean disconnect(com.viaversion.viaversion.api.connection.UserConnection arg0, java.lang.String arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.isClientSide, com.viaversion.viaversion.api.connection.UserConnection.getProtocolInfo, com.viaversion.viaversion.api.connection.ProtocolInfo.getUuid, com.viaversion.viaversion.api.platform.ViaPlatform.kickPlayer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean isPluginEnabled();

    public abstract com.viaversion.viaversion.api.ViaAPI getApi();

    public abstract com.viaversion.viaversion.api.configuration.ViaVersionConfig getConf();

    public abstract com.viaversion.viaversion.api.configuration.ConfigurationProvider getConfigurationProvider();

    public abstract java.io.File getDataFolder();

    public abstract void onReload();

    public abstract com.viaversion.viaversion.libs.gson.JsonObject getDump();

    public abstract boolean isOldClientsAllowed();

    public java.util.Collection getUnsupportedSoftwareClasses() {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.Collections.emptyList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract boolean hasPlugin(java.lang.String arg0);

}
