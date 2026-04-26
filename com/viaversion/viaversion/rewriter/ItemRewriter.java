package com.viaversion.viaversion.rewriter;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/rewriter/ItemRewriter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ItemRewriter extends com.viaversion.viaversion.api.rewriter.RewriterBase implements com.viaversion.viaversion.api.rewriter.ItemRewriter {

    // ========== МЕТОДЫ ==========

    protected ItemRewriter(com.viaversion.viaversion.api.protocol.Protocol arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.rewriter.RewriterBase.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.item.Item handleItemToClient(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.api.protocol.Protocol.getMappingData, com.viaversion.viaversion.api.data.MappingData.getItemMappings, com.viaversion.viaversion.api.minecraft.item.Item.identifier, com.viaversion.viaversion.api.data.MappingData.getNewItemId, com.viaversion.viaversion.api.minecraft.item.Item.setIdentifier
        // Доступ к полям: com.viaversion.viaversion.rewriter.ItemRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.minecraft.item.Item handleItemToServer(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.api.protocol.Protocol.getMappingData, com.viaversion.viaversion.api.data.MappingData.getItemMappings, com.viaversion.viaversion.api.minecraft.item.Item.identifier, com.viaversion.viaversion.api.data.MappingData.getOldItemId, com.viaversion.viaversion.api.minecraft.item.Item.setIdentifier
        // Доступ к полям: com.viaversion.viaversion.rewriter.ItemRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void registerWindowItems(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0, com.viaversion.viaversion.api.type.Type arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.rewriter.ItemRewriter$1.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.ItemRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerWindowItems1_17_1(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.rewriter.ItemRewriter$2.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.ItemRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerSetSlot(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0, com.viaversion.viaversion.api.type.Type arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.rewriter.ItemRewriter$3.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.ItemRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerSetSlot1_17_1(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.rewriter.ItemRewriter$4.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.ItemRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerEntityEquipment(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0, com.viaversion.viaversion.api.type.Type arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.rewriter.ItemRewriter$5.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.ItemRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerEntityEquipmentArray(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.rewriter.ItemRewriter$6.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.ItemRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerCreativeInvAction(com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg0, com.viaversion.viaversion.api.type.Type arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.rewriter.ItemRewriter$7.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerServerbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.ItemRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerClickWindow(com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg0, com.viaversion.viaversion.api.type.Type arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.rewriter.ItemRewriter$8.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerServerbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.ItemRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerClickWindow1_17_1(com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.rewriter.ItemRewriter$9.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerServerbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.ItemRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerSetCooldown(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.rewriter.ItemRewriter$10.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.ItemRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerTradeList(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.rewriter.ItemRewriter$11.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.ItemRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerTradeList1_19(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.rewriter.ItemRewriter$12.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.ItemRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerAdvancements(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0, com.viaversion.viaversion.api.type.Type arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.rewriter.ItemRewriter$13.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.ItemRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerWindowPropertyEnchantmentHandler(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.rewriter.ItemRewriter$14.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.ItemRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerSpawnParticle(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0, com.viaversion.viaversion.api.type.Type arg1, com.viaversion.viaversion.api.type.Type arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.rewriter.ItemRewriter$15.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.ItemRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerSpawnParticle1_19(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.rewriter.ItemRewriter$16.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.ItemRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.protocol.remapper.PacketHandler getSpawnParticleHandler(com.viaversion.viaversion.api.type.Type arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.rewriter.ItemRewriter.getSpawnParticleHandler
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.remapper.PacketHandler getSpawnParticleHandler(com.viaversion.viaversion.api.type.Type arg0, com.viaversion.viaversion.api.type.Type arg1) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.remapper.PacketHandler itemArrayHandler(com.viaversion.viaversion.api.type.Type arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.remapper.PacketHandler itemToClientHandler(com.viaversion.viaversion.api.type.Type arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.remapper.PacketHandler itemToServerHandler(com.viaversion.viaversion.api.type.Type arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$itemToServerHandler$3(com.viaversion.viaversion.api.type.Type arg0, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg1) throws java.lang.Exception {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, com.viaversion.viaversion.rewriter.ItemRewriter.handleItemToServer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$itemToClientHandler$2(com.viaversion.viaversion.api.type.Type arg0, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg1) throws java.lang.Exception {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, com.viaversion.viaversion.rewriter.ItemRewriter.handleItemToClient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$itemArrayHandler$1(com.viaversion.viaversion.api.type.Type arg0, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg1) throws java.lang.Exception {
        // Байткод инструкций: 29
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, com.viaversion.viaversion.rewriter.ItemRewriter.handleItemToClient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$getSpawnParticleHandler$0(com.viaversion.viaversion.api.type.Type arg0, com.viaversion.viaversion.api.type.Type arg1, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg2) throws java.lang.Exception {
        // Байткод инструкций: 67
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, java.lang.Integer.intValue, com.viaversion.viaversion.api.protocol.Protocol.getMappingData, com.viaversion.viaversion.api.data.MappingData.getParticleMappings, com.viaversion.viaversion.api.data.ParticleMappings.isBlockParticle и другие...
        // Доступ к полям: com.viaversion.viaversion.rewriter.ItemRewriter.protocol, com.viaversion.viaversion.api.type.Type.VAR_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.api.protocol.Protocol access$000(com.viaversion.viaversion.rewriter.ItemRewriter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.rewriter.ItemRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.Protocol access$100(com.viaversion.viaversion.rewriter.ItemRewriter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.rewriter.ItemRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
