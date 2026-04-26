package com.mojang.authlib.yggdrasil;

// Декомпилировано с демаппингом из: com/mojang/authlib/yggdrasil/TextureUrlChecker.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class TextureUrlChecker {

    // ========== ПОЛЯ ==========
    private static final java.util.Set ALLOWED_SCHEMES;
    private static final java.util.List ALLOWED_DOMAINS;
    private static final java.util.List BLOCKED_DOMAINS;

    // ========== МЕТОДЫ ==========

    public TextureUrlChecker() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isAllowedTextureDomain(java.lang.String arg0) {
        // Байткод инструкций: 74
        // Строковые константы: "Invalid URL '", "'"
        // Вызовы методов: java.net.URI.<init>, java.net.URI.normalize, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.mojang.authlib.yggdrasil.TextureUrlChecker.ALLOWED_SCHEMES, java.util.Locale.ROOT, com.mojang.authlib.yggdrasil.TextureUrlChecker.ALLOWED_DOMAINS, com.mojang.authlib.yggdrasil.TextureUrlChecker.BLOCKED_DOMAINS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isDomainOnList(java.lang.String arg0, java.util.List arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.String.endsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
