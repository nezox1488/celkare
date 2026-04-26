package com.viaversion.viaversion.api.protocol.packet;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/protocol/packet/PacketWrapper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface PacketWrapper {

    // ========== ПОЛЯ ==========
    public static final int PASSTHROUGH_ID = 1000;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.api.protocol.packet.PacketWrapper create(com.viaversion.viaversion.api.protocol.packet.PacketType arg0, com.viaversion.viaversion.api.connection.UserConnection arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.api.protocol.packet.PacketWrapper create(com.viaversion.viaversion.api.protocol.packet.PacketType arg0, io.netty.buffer.ByteBuf arg1, com.viaversion.viaversion.api.connection.UserConnection arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getProtocolManager, com.viaversion.viaversion.api.protocol.ProtocolManager.createPacketWrapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.api.protocol.packet.PacketWrapper create(int arg0, io.netty.buffer.ByteBuf arg1, com.viaversion.viaversion.api.connection.UserConnection arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getProtocolManager, com.viaversion.viaversion.api.protocol.ProtocolManager.createPacketWrapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.lang.Object get(com.viaversion.viaversion.api.type.Type arg0, int arg1) throws java.lang.Exception;

    public abstract boolean method1(com.viaversion.viaversion.api.type.Type arg0, int arg1);

    public abstract boolean isReadable(com.viaversion.viaversion.api.type.Type arg0, int arg1);

    public abstract void set(com.viaversion.viaversion.api.type.Type arg0, int arg1, java.lang.Object arg2) throws java.lang.Exception;

    public abstract java.lang.Object read(com.viaversion.viaversion.api.type.Type arg0) throws java.lang.Exception;

    public abstract void write(com.viaversion.viaversion.api.type.Type arg0, java.lang.Object arg1);

    public abstract java.lang.Object passthrough(com.viaversion.viaversion.api.type.Type arg0) throws java.lang.Exception;

    public abstract void passthroughAll() throws java.lang.Exception;

    public abstract void writeToBuffer(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception;

    public abstract void clearInputBuffer();

    public abstract void clearPacket();

    public void send(java.lang.Class arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.send
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void send(java.lang.Class arg0, boolean arg1) throws java.lang.Exception;

    public void scheduleSend(java.lang.Class arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.scheduleSend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void scheduleSend(java.lang.Class arg0, boolean arg1) throws java.lang.Exception;

    public abstract io.netty.channel.ChannelFuture sendFuture(java.lang.Class arg0) throws java.lang.Exception;

    public void send() throws java.lang.Exception {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.sendRaw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void sendRaw() throws java.lang.Exception;

    public abstract void scheduleSendRaw() throws java.lang.Exception;

    public com.viaversion.viaversion.api.protocol.packet.PacketWrapper create(com.viaversion.viaversion.api.protocol.packet.PacketType arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketType.getId, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.packet.PacketWrapper create(com.viaversion.viaversion.api.protocol.packet.PacketType arg0, com.viaversion.viaversion.api.protocol.remapper.PacketHandler arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketType.getId, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.api.protocol.packet.PacketWrapper create(int arg0);

    public abstract com.viaversion.viaversion.api.protocol.packet.PacketWrapper create(int arg0, com.viaversion.viaversion.api.protocol.remapper.PacketHandler arg1) throws java.lang.Exception;

    public abstract com.viaversion.viaversion.api.protocol.packet.PacketWrapper apply(com.viaversion.viaversion.api.protocol.packet.Direction arg0, com.viaversion.viaversion.api.protocol.packet.State arg1, int arg2, java.util.List arg3, boolean arg4) throws java.lang.Exception;

    public abstract com.viaversion.viaversion.api.protocol.packet.PacketWrapper apply(com.viaversion.viaversion.api.protocol.packet.Direction arg0, com.viaversion.viaversion.api.protocol.packet.State arg1, int arg2, java.util.List arg3) throws java.lang.Exception;

    public abstract void cancel();

    public abstract boolean isCancelled();

    public abstract com.viaversion.viaversion.api.connection.UserConnection user();

    public abstract void resetReader();

    public void sendToServer() throws java.lang.Exception {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.sendToServerRaw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void sendToServerRaw() throws java.lang.Exception;

    public abstract void scheduleSendToServerRaw() throws java.lang.Exception;

    public void sendToServer(java.lang.Class arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.sendToServer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void sendToServer(java.lang.Class arg0, boolean arg1) throws java.lang.Exception;

    public void scheduleSendToServer(java.lang.Class arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.scheduleSendToServer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void scheduleSendToServer(java.lang.Class arg0, boolean arg1) throws java.lang.Exception;

    public abstract com.viaversion.viaversion.api.protocol.packet.PacketType getPacketType();

    public abstract void setPacketType(com.viaversion.viaversion.api.protocol.packet.PacketType arg0);

    public abstract int getId();

    public void setId(com.viaversion.viaversion.api.protocol.packet.PacketType arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.setPacketType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void setId(int arg0);

}
