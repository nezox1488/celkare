package com.sun.prism.d3d;

// Декомпилировано с демаппингом из: com/sun/prism/d3d/D3DResource$D3DRecord.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class D3DResource$D3DRecord implements com.sun.prism.impl.Disposer$Record {

    // ========== ПОЛЯ ==========
    private final com.sun.prism.d3d.D3DContext context;
    private long pResource;
    private boolean isDefaultPool;

    // ========== МЕТОДЫ ==========

    D3DResource$D3DRecord(com.sun.prism.d3d.D3DContext arg0, long arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.<init>, com.sun.prism.d3d.D3DContext.getResourceFactory, com.sun.prism.d3d.D3DResourceFactory.addRecord, com.sun.prism.d3d.D3DResourceFactory.nIsDefaultPool
        // Доступ к полям: com.sun.prism.d3d.D3DResource$D3DRecord.context, com.sun.prism.d3d.D3DResource$D3DRecord.pResource, com.sun.prism.d3d.D3DResource$D3DRecord.isDefaultPool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long getResource() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.d3d.D3DResource$D3DRecord.pResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    com.sun.prism.d3d.D3DContext getContext() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.d3d.D3DResource$D3DRecord.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isDefaultPool() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.d3d.D3DResource$D3DRecord.isDefaultPool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void markDisposed() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.d3d.D3DResource$D3DRecord.pResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dispose() {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.prism.d3d.D3DContext.getResourceFactory, com.sun.prism.d3d.D3DResourceFactory.removeRecord, com.sun.prism.d3d.D3DContext.getContextHandle, com.sun.prism.d3d.D3DResourceFactory.nReleaseResource
        // Доступ к полям: com.sun.prism.d3d.D3DResource$D3DRecord.pResource, com.sun.prism.d3d.D3DResource$D3DRecord.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
