package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/OpenSslSessionTicketKey.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class OpenSslSessionTicketKey {

    // ========== ПОЛЯ ==========
    public static final int NAME_SIZE = 16;
    public static final int HMAC_KEY_SIZE = 16;
    public static final int AES_KEY_SIZE = 16;
    public static final int TICKET_KEY_SIZE = 48;
    final io.netty.internal.tcnative.SessionTicketKey key;

    // ========== МЕТОДЫ ==========

    public OpenSslSessionTicketKey(byte[] arg0, byte[] arg1, byte[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, [B.clone, io.netty.internal.tcnative.SessionTicketKey.<init>
        // Доступ к полям: io.netty.handler.ssl.OpenSslSessionTicketKey.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] name() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.internal.tcnative.SessionTicketKey.getName, [B.clone
        // Доступ к полям: io.netty.handler.ssl.OpenSslSessionTicketKey.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] hmacKey() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.internal.tcnative.SessionTicketKey.getHmacKey, [B.clone
        // Доступ к полям: io.netty.handler.ssl.OpenSslSessionTicketKey.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] aesKey() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.internal.tcnative.SessionTicketKey.getAesKey, [B.clone
        // Доступ к полям: io.netty.handler.ssl.OpenSslSessionTicketKey.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
