package com.viaversion.viaversion.connection;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/connection/ConnectionManagerImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ConnectionManagerImpl implements com.viaversion.viaversion.api.connection.ConnectionManager {

    // ========== ПОЛЯ ==========
    protected final java.util.Map clients;
    protected final java.util.Set connections;

    // ========== МЕТОДЫ ==========

    public ConnectionManagerImpl() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.ConcurrentHashMap.<init>, java.util.Collections.newSetFromMap
        // Доступ к полям: com.viaversion.viaversion.connection.ConnectionManagerImpl.clients, com.viaversion.viaversion.connection.ConnectionManagerImpl.connections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onLoginSuccess(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 74
        // Строковые константы: "connection is null!", "Duplicate UUID on frontend con...", ")"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.api.connection.UserConnection.getChannel, io.netty.channel.Channel.isOpen, java.util.Set.add, com.viaversion.viaversion.connection.ConnectionManagerImpl.isFrontEnd и другие...
        // Доступ к полям: com.viaversion.viaversion.connection.ConnectionManagerImpl.connections, com.viaversion.viaversion.connection.ConnectionManagerImpl.clients
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onDisconnect(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "connection is null!"
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.Set.remove, com.viaversion.viaversion.connection.ConnectionManagerImpl.isFrontEnd, com.viaversion.viaversion.api.connection.UserConnection.getProtocolInfo, com.viaversion.viaversion.api.connection.ProtocolInfo.getUuid
        // Доступ к полям: com.viaversion.viaversion.connection.ConnectionManagerImpl.connections, com.viaversion.viaversion.connection.ConnectionManagerImpl.clients
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getConnectedClients() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableMap
        // Доступ к полям: com.viaversion.viaversion.connection.ConnectionManagerImpl.clients
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.connection.UserConnection getConnectedClient(java.util.UUID arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.connection.ConnectionManagerImpl.clients
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.UUID getConnectedClientId(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.getProtocolInfo, com.viaversion.viaversion.api.connection.ProtocolInfo.getUuid, java.util.Map.get, java.lang.Object.equals
        // Доступ к полям: com.viaversion.viaversion.connection.ConnectionManagerImpl.clients
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getConnections() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableSet
        // Доступ к полям: com.viaversion.viaversion.connection.ConnectionManagerImpl.connections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isClientConnected(java.util.UUID arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.containsKey
        // Доступ к полям: com.viaversion.viaversion.connection.ConnectionManagerImpl.clients
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void lambda$onLoginSuccess$0(com.viaversion.viaversion.api.connection.UserConnection arg0, io.netty.channel.ChannelFuture arg1) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.connection.ConnectionManagerImpl.onDisconnect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
