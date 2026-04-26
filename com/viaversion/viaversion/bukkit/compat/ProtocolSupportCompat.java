package com.viaversion.viaversion.bukkit.compat;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bukkit/compat/ProtocolSupportCompat.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ProtocolSupportCompat {

    // ========== МЕТОДЫ ==========

    public ProtocolSupportCompat() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void registerPSConnectListener(com.viaversion.viaversion.ViaVersionPlugin arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "Registering ProtocolSupport co...", "protocolsupport.api.events.Con...", "Unable to register ProtocolSup..."
        // Вызовы методов: com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.getLogger, java.util.logging.Logger.info, java.lang.Class.forName, org.bukkit.Bukkit.getPluginManager
        // Доступ к полям: org.bukkit.event.EventPriority.HIGH, java.util.logging.Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isMultiplatformPS() {
        // Байткод инструкций: 11
        // Строковые константы: "protocolsupport.zplatform.impl..."
        // Вызовы методов: java.lang.Class.forName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static com.viaversion.viaversion.bukkit.compat.ProtocolSupportCompat$HandshakeProtocolType handshakeVersionMethod() {
        // Байткод инструкций: 70
        // Строковые константы: "PacketHandshakingInSetProtocol", "net.minecraft.network.protocol...", "getProtocolVersion" и еще 3
        // Вызовы методов: com.viaversion.viaversion.bukkit.util.NMSUtil.nms, java.lang.Class.getMethod, java.lang.RuntimeException.<init>, java.lang.reflect.Method.getReturnType, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.bukkit.compat.ProtocolSupportCompat$HandshakeProtocolType.MAPPED, java.lang.Integer.TYPE, com.viaversion.viaversion.bukkit.compat.ProtocolSupportCompat$HandshakeProtocolType.OBFUSCATED_B, com.viaversion.viaversion.bukkit.compat.ProtocolSupportCompat$HandshakeProtocolType.OBFUSCATED_C
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$registerPSConnectListener$0(org.bukkit.event.Listener arg0, org.bukkit.event.Event arg1) throws org.bukkit.event.EventException {
        // Байткод инструкций: 39
        // Строковые константы: "getConnection", "Error when handling ProtocolSu..."
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getMethod, java.lang.reflect.Method.invoke, com.viaversion.viaversion.bukkit.compat.ProtocolSupportConnectionListener.<init>, com.viaversion.viaversion.api.Via.getPlatform
        // Доступ к полям: com.viaversion.viaversion.bukkit.compat.ProtocolSupportConnectionListener.ADD_PACKET_LISTENER_METHOD, java.util.logging.Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
