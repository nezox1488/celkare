package com.mojang.authlib.yggdrasil;

// Декомпилировано с демаппингом из: com/mojang/authlib/yggdrasil/ServicesKeyInfo.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ServicesKeyInfo {

    // ========== МЕТОДЫ ==========

    public abstract int keyBitCount();

    public int signatureBitCount() {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.authlib.yggdrasil.ServicesKeyInfo.keyBitCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract java.security.Signature signature();

    public abstract boolean validateProperty(com.mojang.authlib.properties.Property arg0);

}
