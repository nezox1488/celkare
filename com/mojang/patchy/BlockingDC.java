package com.mojang.patchy;

// Декомпилировано с демаппингом из: com/mojang/patchy/BlockingDC.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BlockingDC implements javax.naming.directory.DirContext {

    // ========== ПОЛЯ ==========
    private final java.util.function.Predicate blockList;
    private final javax.naming.directory.DirContext parent;

    // ========== МЕТОДЫ ==========

    public BlockingDC(java.util.function.Predicate arg0, javax.naming.directory.DirContext arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.patchy.BlockingDC.blockList, com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javax.naming.directory.Attributes getAttributes(java.lang.String arg0, java.lang.String[] arg1) throws javax.naming.NamingException {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.function.Predicate.test, javax.naming.directory.BasicAttributes.<init>, javax.naming.directory.DirContext.getAttributes
        // Доступ к полям: com.mojang.patchy.BlockingDC.blockList, com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.naming.directory.Attributes getAttributes(java.lang.String arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.function.Predicate.test, javax.naming.directory.BasicAttributes.<init>, javax.naming.directory.DirContext.getAttributes
        // Доступ к полям: com.mojang.patchy.BlockingDC.blockList, com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.naming.directory.Attributes getAttributes(javax.naming.Name arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 5
        // Вызовы методов: javax.naming.directory.DirContext.getAttributes
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.naming.directory.Attributes getAttributes(javax.naming.Name arg0, java.lang.String[] arg1) throws javax.naming.NamingException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.naming.directory.DirContext.getAttributes
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void modifyAttributes(javax.naming.Name arg0, int arg1, javax.naming.directory.Attributes arg2) throws javax.naming.NamingException {
        // Байткод инструкций: 7
        // Вызовы методов: javax.naming.directory.DirContext.modifyAttributes
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void modifyAttributes(java.lang.String arg0, int arg1, javax.naming.directory.Attributes arg2) throws javax.naming.NamingException {
        // Байткод инструкций: 7
        // Вызовы методов: javax.naming.directory.DirContext.modifyAttributes
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void modifyAttributes(javax.naming.Name arg0, javax.naming.directory.ModificationItem[] arg1) throws javax.naming.NamingException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.naming.directory.DirContext.modifyAttributes
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void modifyAttributes(java.lang.String arg0, javax.naming.directory.ModificationItem[] arg1) throws javax.naming.NamingException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.naming.directory.DirContext.modifyAttributes
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void bind(javax.naming.Name arg0, java.lang.Object arg1, javax.naming.directory.Attributes arg2) throws javax.naming.NamingException {
        // Байткод инструкций: 7
        // Вызовы методов: javax.naming.directory.DirContext.bind
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void bind(java.lang.String arg0, java.lang.Object arg1, javax.naming.directory.Attributes arg2) throws javax.naming.NamingException {
        // Байткод инструкций: 7
        // Вызовы методов: javax.naming.directory.DirContext.bind
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rebind(javax.naming.Name arg0, java.lang.Object arg1, javax.naming.directory.Attributes arg2) throws javax.naming.NamingException {
        // Байткод инструкций: 7
        // Вызовы методов: javax.naming.directory.DirContext.rebind
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rebind(java.lang.String arg0, java.lang.Object arg1, javax.naming.directory.Attributes arg2) throws javax.naming.NamingException {
        // Байткод инструкций: 7
        // Вызовы методов: javax.naming.directory.DirContext.rebind
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javax.naming.directory.DirContext createSubcontext(javax.naming.Name arg0, javax.naming.directory.Attributes arg1) throws javax.naming.NamingException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.naming.directory.DirContext.createSubcontext
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.naming.directory.DirContext createSubcontext(java.lang.String arg0, javax.naming.directory.Attributes arg1) throws javax.naming.NamingException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.naming.directory.DirContext.createSubcontext
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.naming.directory.DirContext getSchema(javax.naming.Name arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 5
        // Вызовы методов: javax.naming.directory.DirContext.getSchema
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.naming.directory.DirContext getSchema(java.lang.String arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 5
        // Вызовы методов: javax.naming.directory.DirContext.getSchema
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.naming.directory.DirContext getSchemaClassDefinition(javax.naming.Name arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 5
        // Вызовы методов: javax.naming.directory.DirContext.getSchemaClassDefinition
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.naming.directory.DirContext getSchemaClassDefinition(java.lang.String arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 5
        // Вызовы методов: javax.naming.directory.DirContext.getSchemaClassDefinition
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.naming.NamingEnumeration search(javax.naming.Name arg0, javax.naming.directory.Attributes arg1, java.lang.String[] arg2) throws javax.naming.NamingException {
        // Байткод инструкций: 7
        // Вызовы методов: javax.naming.directory.DirContext.search
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.naming.NamingEnumeration search(java.lang.String arg0, javax.naming.directory.Attributes arg1, java.lang.String[] arg2) throws javax.naming.NamingException {
        // Байткод инструкций: 7
        // Вызовы методов: javax.naming.directory.DirContext.search
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.naming.NamingEnumeration search(javax.naming.Name arg0, javax.naming.directory.Attributes arg1) throws javax.naming.NamingException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.naming.directory.DirContext.search
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.naming.NamingEnumeration search(java.lang.String arg0, javax.naming.directory.Attributes arg1) throws javax.naming.NamingException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.naming.directory.DirContext.search
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.naming.NamingEnumeration search(javax.naming.Name arg0, java.lang.String arg1, javax.naming.directory.SearchControls arg2) throws javax.naming.NamingException {
        // Байткод инструкций: 7
        // Вызовы методов: javax.naming.directory.DirContext.search
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.naming.NamingEnumeration search(java.lang.String arg0, java.lang.String arg1, javax.naming.directory.SearchControls arg2) throws javax.naming.NamingException {
        // Байткод инструкций: 7
        // Вызовы методов: javax.naming.directory.DirContext.search
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.naming.NamingEnumeration search(javax.naming.Name arg0, java.lang.String arg1, java.lang.Object[] arg2, javax.naming.directory.SearchControls arg3) throws javax.naming.NamingException {
        // Байткод инструкций: 8
        // Вызовы методов: javax.naming.directory.DirContext.search
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.naming.NamingEnumeration search(java.lang.String arg0, java.lang.String arg1, java.lang.Object[] arg2, javax.naming.directory.SearchControls arg3) throws javax.naming.NamingException {
        // Байткод инструкций: 8
        // Вызовы методов: javax.naming.directory.DirContext.search
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lookup(javax.naming.Name arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 5
        // Вызовы методов: javax.naming.directory.DirContext.lookup
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lookup(java.lang.String arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 5
        // Вызовы методов: javax.naming.directory.DirContext.lookup
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void bind(javax.naming.Name arg0, java.lang.Object arg1) throws javax.naming.NamingException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.naming.directory.DirContext.bind
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void bind(java.lang.String arg0, java.lang.Object arg1) throws javax.naming.NamingException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.naming.directory.DirContext.bind
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rebind(javax.naming.Name arg0, java.lang.Object arg1) throws javax.naming.NamingException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.naming.directory.DirContext.rebind
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rebind(java.lang.String arg0, java.lang.Object arg1) throws javax.naming.NamingException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.naming.directory.DirContext.rebind
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unbind(javax.naming.Name arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 5
        // Вызовы методов: javax.naming.directory.DirContext.unbind
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unbind(java.lang.String arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 5
        // Вызовы методов: javax.naming.directory.DirContext.unbind
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rename(javax.naming.Name arg0, javax.naming.Name arg1) throws javax.naming.NamingException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.naming.directory.DirContext.rename
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rename(java.lang.String arg0, java.lang.String arg1) throws javax.naming.NamingException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.naming.directory.DirContext.rename
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javax.naming.NamingEnumeration list(javax.naming.Name arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 5
        // Вызовы методов: javax.naming.directory.DirContext.list
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.naming.NamingEnumeration list(java.lang.String arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 5
        // Вызовы методов: javax.naming.directory.DirContext.list
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.naming.NamingEnumeration listBindings(javax.naming.Name arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 5
        // Вызовы методов: javax.naming.directory.DirContext.listBindings
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.naming.NamingEnumeration listBindings(java.lang.String arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 5
        // Вызовы методов: javax.naming.directory.DirContext.listBindings
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void destroySubcontext(javax.naming.Name arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 5
        // Вызовы методов: javax.naming.directory.DirContext.destroySubcontext
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void destroySubcontext(java.lang.String arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 5
        // Вызовы методов: javax.naming.directory.DirContext.destroySubcontext
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javax.naming.Context createSubcontext(javax.naming.Name arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 5
        // Вызовы методов: javax.naming.directory.DirContext.createSubcontext
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.naming.Context createSubcontext(java.lang.String arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 5
        // Вызовы методов: javax.naming.directory.DirContext.createSubcontext
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lookupLink(javax.naming.Name arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 5
        // Вызовы методов: javax.naming.directory.DirContext.lookupLink
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lookupLink(java.lang.String arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 5
        // Вызовы методов: javax.naming.directory.DirContext.lookupLink
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.naming.NameParser getNameParser(javax.naming.Name arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 5
        // Вызовы методов: javax.naming.directory.DirContext.getNameParser
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.naming.NameParser getNameParser(java.lang.String arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 5
        // Вызовы методов: javax.naming.directory.DirContext.getNameParser
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.naming.Name composeName(javax.naming.Name arg0, javax.naming.Name arg1) throws javax.naming.NamingException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.naming.directory.DirContext.composeName
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String composeName(java.lang.String arg0, java.lang.String arg1) throws javax.naming.NamingException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.naming.directory.DirContext.composeName
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object addToEnvironment(java.lang.String arg0, java.lang.Object arg1) throws javax.naming.NamingException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.naming.directory.DirContext.addToEnvironment
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeFromEnvironment(java.lang.String arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 5
        // Вызовы методов: javax.naming.directory.DirContext.removeFromEnvironment
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Hashtable getEnvironment() throws javax.naming.NamingException {
        // Байткод инструкций: 4
        // Вызовы методов: javax.naming.directory.DirContext.getEnvironment
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() throws javax.naming.NamingException {
        // Байткод инструкций: 4
        // Вызовы методов: javax.naming.directory.DirContext.close
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getNameInNamespace() throws javax.naming.NamingException {
        // Байткод инструкций: 4
        // Вызовы методов: javax.naming.directory.DirContext.getNameInNamespace
        // Доступ к полям: com.mojang.patchy.BlockingDC.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
