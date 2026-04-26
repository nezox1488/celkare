package com.mojang.patchy;

// Декомпилировано с демаппингом из: com/mojang/patchy/BlockedServers.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BlockedServers {

    // ========== ПОЛЯ ==========
    static final java.util.Set BLOCKED_SERVERS;
    private static final java.lang.String SRV_PREFIX = "_minecraft._tcp.";
    private static final com.google.common.base.Joiner DOT_JOINER;
    private static final com.google.common.base.Splitter DOT_SPLITTER;
    private static final java.nio.charset.Charset HASH_CHARSET;

    // ========== МЕТОДЫ ==========

    public BlockedServers() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isBlockedServer(java.lang.String arg0) {
        // Байткод инструкций: 119
        // Строковые константы: "_minecraft._tcp.", "_minecraft._tcp.", "*." и еще 2
        // Вызовы методов: java.lang.String.isEmpty, java.lang.String.startsWith, java.lang.String.length, java.lang.String.substring, java.lang.String.charAt и другие...
        // Доступ к полям: com.mojang.patchy.BlockedServers.DOT_SPLITTER, com.mojang.patchy.BlockedServers.DOT_JOINER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isIp(java.util.List arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.util.List.size, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Integer.parseInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isBlockedServerHostName(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.hash.Hashing.sha1, java.lang.String.toLowerCase, java.lang.String.getBytes, com.google.common.hash.HashFunction.hashBytes, com.google.common.hash.HashCode.toString
        // Доступ к полям: com.mojang.patchy.BlockedServers.BLOCKED_SERVERS, com.mojang.patchy.BlockedServers.HASH_CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
