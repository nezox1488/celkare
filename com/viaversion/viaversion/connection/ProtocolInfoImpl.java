package com.viaversion.viaversion.connection;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/connection/ProtocolInfoImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ProtocolInfoImpl implements com.viaversion.viaversion.api.connection.ProtocolInfo {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.api.connection.UserConnection connection;
    private com.viaversion.viaversion.api.protocol.packet.State state;
    private int protocolVersion;
    private int serverProtocolVersion;
    private java.lang.String username;
    private java.util.UUID uuid;
    private com.viaversion.viaversion.api.protocol.ProtocolPipeline pipeline;

    // ========== МЕТОДЫ ==========

    public ProtocolInfoImpl(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.State.HANDSHAKE, com.viaversion.viaversion.connection.ProtocolInfoImpl.state, com.viaversion.viaversion.connection.ProtocolInfoImpl.protocolVersion, com.viaversion.viaversion.connection.ProtocolInfoImpl.serverProtocolVersion, com.viaversion.viaversion.connection.ProtocolInfoImpl.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.protocol.packet.State getState() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.connection.ProtocolInfoImpl.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setState(com.viaversion.viaversion.api.protocol.packet.State arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.connection.ProtocolInfoImpl.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getProtocolVersion() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.connection.ProtocolInfoImpl.protocolVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setProtocolVersion(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.api.protocol.version.ProtocolVersion.getProtocol, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.getVersion
        // Доступ к полям: com.viaversion.viaversion.connection.ProtocolInfoImpl.protocolVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getServerProtocolVersion() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.connection.ProtocolInfoImpl.serverProtocolVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setServerProtocolVersion(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.api.protocol.version.ProtocolVersion.getProtocol, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.getVersion
        // Доступ к полям: com.viaversion.viaversion.connection.ProtocolInfoImpl.serverProtocolVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getUsername() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.connection.ProtocolInfoImpl.username
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setUsername(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.connection.ProtocolInfoImpl.username
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.UUID getUuid() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.connection.ProtocolInfoImpl.uuid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setUuid(java.util.UUID arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.connection.ProtocolInfoImpl.uuid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.protocol.ProtocolPipeline getPipeline() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.connection.ProtocolInfoImpl.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPipeline(com.viaversion.viaversion.api.protocol.ProtocolPipeline arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.connection.ProtocolInfoImpl.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.connection.UserConnection getUser() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.connection.ProtocolInfoImpl.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 34
        // Строковые константы: "ProtocolInfo{state=", ", protocolVersion=", ", serverProtocolVersion=" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viaversion.connection.ProtocolInfoImpl.state, com.viaversion.viaversion.connection.ProtocolInfoImpl.protocolVersion, com.viaversion.viaversion.connection.ProtocolInfoImpl.serverProtocolVersion, com.viaversion.viaversion.connection.ProtocolInfoImpl.username, com.viaversion.viaversion.connection.ProtocolInfoImpl.uuid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
