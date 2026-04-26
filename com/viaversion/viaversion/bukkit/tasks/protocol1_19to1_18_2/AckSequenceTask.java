package com.viaversion.viaversion.bukkit.tasks.protocol1_19to1_18_2;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bukkit/tasks/protocol1_19to1_18_2/AckSequenceTask.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class AckSequenceTask implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.api.connection.UserConnection connection;
    private final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.storage.SequenceStorage sequenceStorage;

    // ========== МЕТОДЫ ==========

    public AckSequenceTask(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.storage.SequenceStorage arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.bukkit.tasks.protocol1_19to1_18_2.AckSequenceTask.connection, com.viaversion.viaversion.bukkit.tasks.protocol1_19to1_18_2.AckSequenceTask.sequenceStorage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 27
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.storage.SequenceStorage.setSequenceId, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, java.lang.Integer.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.scheduleSend
        // Доступ к полям: com.viaversion.viaversion.bukkit.tasks.protocol1_19to1_18_2.AckSequenceTask.sequenceStorage, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19.BLOCK_CHANGED_ACK, com.viaversion.viaversion.bukkit.tasks.protocol1_19to1_18_2.AckSequenceTask.connection, com.viaversion.viaversion.api.type.Type.VAR_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
