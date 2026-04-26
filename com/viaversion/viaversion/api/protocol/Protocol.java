package com.viaversion.viaversion.api.protocol;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/protocol/Protocol.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Protocol {

    // ========== МЕТОДЫ ==========

    public void registerServerbound(com.viaversion.viaversion.api.protocol.packet.State arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.protocol.Protocol.registerServerbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerServerbound(com.viaversion.viaversion.api.protocol.packet.State arg0, int arg1, int arg2, com.viaversion.viaversion.api.protocol.remapper.PacketRemapper arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.api.protocol.Protocol.registerServerbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void registerServerbound(com.viaversion.viaversion.api.protocol.packet.State arg0, int arg1, int arg2, com.viaversion.viaversion.api.protocol.remapper.PacketRemapper arg3, boolean arg4);

    public abstract void cancelServerbound(com.viaversion.viaversion.api.protocol.packet.State arg0, int arg1, int arg2);

    public abstract void cancelServerbound(com.viaversion.viaversion.api.protocol.packet.State arg0, int arg1);

    public void registerClientbound(com.viaversion.viaversion.api.protocol.packet.State arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerClientbound(com.viaversion.viaversion.api.protocol.packet.State arg0, int arg1, int arg2, com.viaversion.viaversion.api.protocol.remapper.PacketRemapper arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void cancelClientbound(com.viaversion.viaversion.api.protocol.packet.State arg0, int arg1, int arg2);

    public abstract void cancelClientbound(com.viaversion.viaversion.api.protocol.packet.State arg0, int arg1);

    public abstract void registerClientbound(com.viaversion.viaversion.api.protocol.packet.State arg0, int arg1, int arg2, com.viaversion.viaversion.api.protocol.remapper.PacketRemapper arg3, boolean arg4);

    public abstract void registerClientbound(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0, com.viaversion.viaversion.api.protocol.remapper.PacketRemapper arg1);

    public void registerClientbound(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0, com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerClientbound(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0, com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg1, com.viaversion.viaversion.api.protocol.remapper.PacketRemapper arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void registerClientbound(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0, com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg1, com.viaversion.viaversion.api.protocol.remapper.PacketRemapper arg2, boolean arg3);

    public abstract void cancelClientbound(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0);

    public void registerServerbound(com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg0, com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.protocol.Protocol.registerServerbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void registerServerbound(com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg0, com.viaversion.viaversion.api.protocol.remapper.PacketRemapper arg1);

    public void registerServerbound(com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg0, com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg1, com.viaversion.viaversion.api.protocol.remapper.PacketRemapper arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.protocol.Protocol.registerServerbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void registerServerbound(com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg0, com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg1, com.viaversion.viaversion.api.protocol.remapper.PacketRemapper arg2, boolean arg3);

    public abstract void cancelServerbound(com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg0);

    public abstract boolean hasRegisteredClientbound(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0);

    public abstract boolean hasRegisteredServerbound(com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg0);

    public abstract boolean hasRegisteredClientbound(com.viaversion.viaversion.api.protocol.packet.State arg0, int arg1);

    public abstract boolean hasRegisteredServerbound(com.viaversion.viaversion.api.protocol.packet.State arg0, int arg1);

    public abstract void transform(com.viaversion.viaversion.api.protocol.packet.Direction arg0, com.viaversion.viaversion.api.protocol.packet.State arg1, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg2) throws java.lang.Exception;

    public abstract java.lang.Object get(java.lang.Class arg0);

    public abstract void put(java.lang.Object arg0);

    public abstract void initialize();

    public abstract boolean hasMappingDataToLoad();

    public abstract void loadMappingData();

    public void register(com.viaversion.viaversion.api.platform.providers.ViaProviders arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.data.MappingData getMappingData() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.ItemRewriter getItemRewriter() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isBaseProtocol() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
