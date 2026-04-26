package com.viaversion.viaversion.bukkit.compat;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bukkit/compat/ProtocolSupportConnectionListener.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ProtocolSupportConnectionListener extends protocolsupport.api.Connection$PacketListener {

    // ========== ПОЛЯ ==========
    static final java.lang.reflect.Method ADD_PACKET_LISTENER_METHOD;
    private static final java.lang.Class HANDSHAKE_PACKET_CLASS;
    private static final java.lang.reflect.Method GET_VERSION_METHOD;
    private static final java.lang.reflect.Method SET_VERSION_METHOD;
    private static final java.lang.reflect.Method REMOVE_PACKET_LISTENER_METHOD;
    private static final java.lang.reflect.Method GET_LATEST_METHOD;
    private static final java.lang.Object PROTOCOL_VERSION_MINECRAFT_FUTURE;
    private static final java.lang.Object PROTOCOL_TYPE_PC;
    private final java.lang.Object connection;

    // ========== МЕТОДЫ ==========

    ProtocolSupportConnectionListener(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: protocolsupport.api.Connection$PacketListener.<init>
        // Доступ к полям: com.viaversion.viaversion.bukkit.compat.ProtocolSupportConnectionListener.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPacketReceiving(protocolsupport.api.Connection$PacketListener$PacketEvent arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: protocolsupport.api.Connection$PacketListener$PacketEvent.getPacket, java.lang.Class.isInstance, java.lang.reflect.Method.invoke, com.viaversion.viaversion.bukkit.compat.ProtocolSupportCompat.handshakeVersionMethod, com.viaversion.viaversion.bukkit.compat.ProtocolSupportCompat$HandshakeProtocolType.methodName и другие...
        // Доступ к полям: com.viaversion.viaversion.bukkit.compat.ProtocolSupportConnectionListener.HANDSHAKE_PACKET_CLASS, com.viaversion.viaversion.bukkit.compat.ProtocolSupportConnectionListener.GET_VERSION_METHOD, com.viaversion.viaversion.bukkit.compat.ProtocolSupportConnectionListener.connection, com.viaversion.viaversion.bukkit.compat.ProtocolSupportConnectionListener.PROTOCOL_VERSION_MINECRAFT_FUTURE, com.viaversion.viaversion.bukkit.compat.ProtocolSupportConnectionListener.SET_VERSION_METHOD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
