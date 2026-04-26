package de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/protocol/protocol1_7_6_10to1_8/Protocol1_7_6_10TO1_8.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Protocol1_7_6_10TO1_8 extends com.viaversion.viaversion.api.protocol.AbstractProtocol {

    // ========== МЕТОДЫ ==========

    public Protocol1_7_6_10TO1_8() {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 57
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.packets.EntityPackets.register, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.packets.InventoryPackets.register, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.packets.PlayerPackets.register, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.packets.ScoreboardPackets.register, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.packets.SpawnPackets.register и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8.KEEP_ALIVE, com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8.SET_COMPRESSION, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ServerboundPackets1_7.KEEP_ALIVE, com.viaversion.viaversion.api.protocol.packet.State.LOGIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void transform(com.viaversion.viaversion.api.protocol.packet.Direction arg0, com.viaversion.viaversion.api.protocol.packet.State arg1, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg2) throws java.lang.Exception {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getProviders, com.viaversion.viaversion.api.platform.providers.ViaProviders.get, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.user, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.CompressionHandlerProvider.handleTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: de.gerrygames.viarewind.utils.Ticker.init, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.Windows.<init>, com.viaversion.viaversion.api.connection.UserConnection.put, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.<init>, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.PlayerPosition.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void register(com.viaversion.viaversion.api.platform.providers.ViaProviders arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.CompressionHandlerProvider.<init>, com.viaversion.viaversion.api.platform.providers.ViaProviders.register
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
