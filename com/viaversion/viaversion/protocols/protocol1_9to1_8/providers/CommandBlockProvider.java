package com.viaversion.viaversion.protocols.protocol1_9to1_8.providers;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_9to1_8/providers/CommandBlockProvider.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class CommandBlockProvider implements com.viaversion.viaversion.api.platform.providers.Provider {

    // ========== МЕТОДЫ ==========

    public CommandBlockProvider() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addOrUpdateBlock(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg2) throws java.lang.Exception {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CommandBlockProvider.checkPermission, com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CommandBlockProvider.isEnabled, com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CommandBlockProvider.getStorage, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.CommandBlockStorage.addOrUpdateBlock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Optional get(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1) throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CommandBlockProvider.checkPermission, com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CommandBlockProvider.isEnabled, com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CommandBlockProvider.getStorage, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.CommandBlockStorage.getCommandBlock, java.util.Optional.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void unloadChunk(com.viaversion.viaversion.api.connection.UserConnection arg0, int arg1, int arg2) throws java.lang.Exception {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CommandBlockProvider.checkPermission, com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CommandBlockProvider.isEnabled, com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CommandBlockProvider.getStorage, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.CommandBlockStorage.unloadChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.CommandBlockStorage getStorage(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void sendPermission(com.viaversion.viaversion.api.connection.UserConnection arg0) throws java.lang.Exception {
        // Байткод инструкций: 36
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CommandBlockProvider.isEnabled, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, com.viaversion.viaversion.api.connection.UserConnection.getEntityTracker, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.getProvidedEntityId, java.lang.Integer.valueOf
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9.ENTITY_STATUS, com.viaversion.viaversion.api.type.Type.INT, com.viaversion.viaversion.api.type.Type.BYTE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkPermission(com.viaversion.viaversion.api.connection.UserConnection arg0) throws java.lang.Exception {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CommandBlockProvider.isEnabled, com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CommandBlockProvider.getStorage, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.CommandBlockStorage.isPermissions, com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CommandBlockProvider.sendPermission
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEnabled() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void unloadChunks(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CommandBlockProvider.isEnabled, com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CommandBlockProvider.getStorage, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.CommandBlockStorage.unloadChunks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
