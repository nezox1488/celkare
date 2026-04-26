package com.mojang.authlib.minecraft;

// Декомпилировано с демаппингом из: com/mojang/authlib/minecraft/InsecureTextureException$WrongTextureOwnerException.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class InsecureTextureException$WrongTextureOwnerException extends com.mojang.authlib.minecraft.InsecureTextureException {

    // ========== ПОЛЯ ==========
    private final com.mojang.authlib.GameProfile expected;
    private final java.util.UUID resultId;
    private final java.lang.String resultName;

    // ========== МЕТОДЫ ==========

    public InsecureTextureException$WrongTextureOwnerException(com.mojang.authlib.GameProfile arg0, java.util.UUID arg1, java.lang.String arg2) {
        // Байткод инструкций: 36
        // Строковые константы: "Decrypted textures payload was...", "/", " but was for " и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.mojang.authlib.GameProfile.getId, com.mojang.authlib.GameProfile.getName, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.authlib.minecraft.InsecureTextureException$WrongTextureOwnerException.expected, com.mojang.authlib.minecraft.InsecureTextureException$WrongTextureOwnerException.resultId, com.mojang.authlib.minecraft.InsecureTextureException$WrongTextureOwnerException.resultName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
