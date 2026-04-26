package com.viaversion.viaversion;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/ViaListener.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ViaListener {

    // ========== ПОЛЯ ==========
    private final java.lang.Class requiredPipeline;
    private boolean registered;

    // ========== МЕТОДЫ ==========

    protected ViaListener(java.lang.Class arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.ViaListener.requiredPipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.viaversion.viaversion.api.connection.UserConnection getUserConnection(java.util.UUID arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getConnectionManager, com.viaversion.viaversion.api.connection.ConnectionManager.getConnectedClient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isOnPipe(java.util.UUID arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.ViaListener.getUserConnection, com.viaversion.viaversion.api.connection.UserConnection.getProtocolInfo, com.viaversion.viaversion.api.connection.ProtocolInfo.getPipeline, com.viaversion.viaversion.api.protocol.ProtocolPipeline.contains
        // Доступ к полям: com.viaversion.viaversion.ViaListener.requiredPipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract void register();

    protected java.lang.Class getRequiredPipeline() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.ViaListener.requiredPipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isRegistered() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.ViaListener.registered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void setRegistered(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.ViaListener.registered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
