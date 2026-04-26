package com.viaversion.viaversion.api.connection;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/connection/ConnectionManager.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ConnectionManager {

    // ========== МЕТОДЫ ==========

    public abstract boolean isClientConnected(java.util.UUID arg0);

    public boolean isFrontEnd(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.isClientSide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract com.viaversion.viaversion.api.connection.UserConnection getConnectedClient(java.util.UUID arg0);

    public abstract java.util.UUID getConnectedClientId(com.viaversion.viaversion.api.connection.UserConnection arg0);

    public abstract java.util.Set getConnections();

    public abstract java.util.Map getConnectedClients();

    public abstract void onLoginSuccess(com.viaversion.viaversion.api.connection.UserConnection arg0);

    public abstract void onDisconnect(com.viaversion.viaversion.api.connection.UserConnection arg0);

}
