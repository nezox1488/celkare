package com.mojang.patchy;

// Декомпилировано с демаппингом из: com/mojang/patchy/BlockingICF.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BlockingICF implements javax.naming.spi.InitialContextFactory {

    // ========== ПОЛЯ ==========
    private final java.util.function.Predicate blockList;
    private final javax.naming.spi.InitialContextFactory parent;

    // ========== МЕТОДЫ ==========

    public BlockingICF(java.util.function.Predicate arg0, javax.naming.spi.InitialContextFactory arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.patchy.BlockingICF.blockList, com.mojang.patchy.BlockingICF.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javax.naming.Context getInitialContext(java.util.Hashtable arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 11
        // Вызовы методов: javax.naming.spi.InitialContextFactory.getInitialContext, com.mojang.patchy.BlockingDC.<init>
        // Доступ к полям: com.mojang.patchy.BlockingICF.blockList, com.mojang.patchy.BlockingICF.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
