package com.viaversion.viaversion.api;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/ViaManager.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ViaManager {

    // ========== МЕТОДЫ ==========

    public abstract com.viaversion.viaversion.api.protocol.ProtocolManager getProtocolManager();

    public abstract com.viaversion.viaversion.api.platform.ViaPlatform getPlatform();

    public abstract com.viaversion.viaversion.api.connection.ConnectionManager getConnectionManager();

    public abstract com.viaversion.viaversion.api.platform.providers.ViaProviders getProviders();

    public abstract com.viaversion.viaversion.api.platform.ViaInjector getInjector();

    public abstract com.viaversion.viaversion.api.command.ViaVersionCommand getCommandHandler();

    public abstract com.viaversion.viaversion.api.platform.ViaPlatformLoader getLoader();

    public boolean isDebug() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.ViaManager.debugHandler, com.viaversion.viaversion.api.debug.DebugHandler.enabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setDebug(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.ViaManager.debugHandler, com.viaversion.viaversion.api.debug.DebugHandler.setEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract com.viaversion.viaversion.api.debug.DebugHandler debugHandler();

    public abstract java.util.Set getSubPlatforms();

    public abstract void addEnableListener(java.lang.Runnable arg0);

}
