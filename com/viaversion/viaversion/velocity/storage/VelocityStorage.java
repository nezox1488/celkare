package com.viaversion.viaversion.velocity.storage;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/velocity/storage/VelocityStorage.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class VelocityStorage implements com.viaversion.viaversion.api.connection.StorableObject {

    // ========== ПОЛЯ ==========
    private final com.velocitypowered.api.proxy.Player player;
    private java.lang.String currentServer;
    private java.util.List cachedBossbar;
    private static java.lang.reflect.Method getServerBossBars;
    private static java.lang.Class clientPlaySessionHandler;
    private static java.lang.reflect.Method getMinecraftConnection;

    // ========== МЕТОДЫ ==========

    public VelocityStorage(com.velocitypowered.api.proxy.Player arg0) {
        // Байткод инструкций: 9
        // Строковые константы: ""
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.velocity.storage.VelocityStorage.player, com.viaversion.viaversion.velocity.storage.VelocityStorage.currentServer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getBossbar() {
        // Байткод инструкций: 51
        // Строковые константы: "getSessionHandler"
        // Вызовы методов: java.lang.reflect.Method.invoke, com.viaversion.viaversion.util.ReflectionUtil.invoke, java.lang.Class.isInstance, java.lang.ReflectiveOperationException.printStackTrace и другие...
        // Доступ к полям: com.viaversion.viaversion.velocity.storage.VelocityStorage.cachedBossbar, com.viaversion.viaversion.velocity.storage.VelocityStorage.clientPlaySessionHandler, com.viaversion.viaversion.velocity.storage.VelocityStorage.getServerBossBars, com.viaversion.viaversion.velocity.storage.VelocityStorage.getMinecraftConnection, com.viaversion.viaversion.velocity.storage.VelocityStorage.player
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.velocitypowered.api.proxy.Player getPlayer() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.velocity.storage.VelocityStorage.player
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getCurrentServer() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.velocity.storage.VelocityStorage.currentServer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCurrentServer(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.velocity.storage.VelocityStorage.currentServer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getCachedBossbar() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.velocity.storage.VelocityStorage.cachedBossbar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Object.getClass, java.util.Objects.equals
        // Доступ к полям: com.viaversion.viaversion.velocity.storage.VelocityStorage.player, com.viaversion.viaversion.velocity.storage.VelocityStorage.currentServer, com.viaversion.viaversion.velocity.storage.VelocityStorage.cachedBossbar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 43
        // Вызовы методов: java.lang.Object.hashCode, java.lang.String.hashCode, java.util.List.hashCode
        // Доступ к полям: com.viaversion.viaversion.velocity.storage.VelocityStorage.player, com.viaversion.viaversion.velocity.storage.VelocityStorage.currentServer, com.viaversion.viaversion.velocity.storage.VelocityStorage.cachedBossbar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
