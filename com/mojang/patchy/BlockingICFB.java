package com.mojang.patchy;

// Декомпилировано с демаппингом из: com/mojang/patchy/BlockingICFB.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BlockingICFB implements javax.naming.spi.InitialContextFactoryBuilder {

    // ========== ПОЛЯ ==========
    private final java.util.function.Predicate blockList;

    // ========== МЕТОДЫ ==========

    public BlockingICFB(java.util.function.Predicate arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.patchy.BlockingICFB.blockList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void install() {
        // Байткод инструкций: 22
        // Строковые константы: "sun.net.spi.nameservice.provid...", "dns,sun", "Block failed :("
        // Вызовы методов: java.lang.System.getProperties, java.util.Properties.setProperty, com.mojang.patchy.BlockingICFB.<init>, javax.naming.spi.NamingManager.setInitialContextFactoryBuilder, java.io.PrintStream.println
        // Доступ к полям: java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javax.naming.spi.InitialContextFactory createInitialContextFactory(java.util.Hashtable arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 46
        // Строковые константы: "java.naming.factory.initial", "com.sun.jndi.dns.DnsContextFac...", "Cannot instantiate class: "
        // Вызовы методов: java.util.Hashtable.get, java.lang.Class.forName, java.lang.Class.newInstance, java.lang.String.equals, com.mojang.patchy.BlockingICF.<init>
        // Доступ к полям: com.mojang.patchy.BlockingICFB.blockList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
