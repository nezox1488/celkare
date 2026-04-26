package com.sun.prism.impl;

// Декомпилировано с демаппингом из: com/sun/prism/impl/VertexBuffer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class VertexBuffer {

    // ========== ПОЛЯ ==========
    protected static final int VERTS_PER_QUAD = 4;
    protected static final int FLOATS_PER_TC = 2;
    protected static final int FLOATS_PER_VC = 3;
    protected static final int FLOATS_PER_VERT = 7;
    protected static final int BYTES_PER_VERT = 4;
    protected static final int VCOFF = 0;
    protected static final int TC1OFF = 3;
    protected static final int TC2OFF = 5;
    protected int capacity;
    protected int index;
    protected byte field53;
    protected byte field16;
    protected byte config6;
    protected byte instance7;
    protected byte[] colorArray;
    protected float[] coordArray;
    private final com.sun.prism.impl.BaseContext ownerCtx;

    // ========== МЕТОДЫ ==========

    public VertexBuffer(com.sun.prism.impl.BaseContext arg0, int arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.prism.impl.VertexBuffer.ownerCtx, com.sun.prism.impl.VertexBuffer.capacity, com.sun.prism.impl.VertexBuffer.index, com.sun.prism.impl.VertexBuffer.colorArray, com.sun.prism.impl.VertexBuffer.coordArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setPerVertexColor(com.sun.prism.paint.Color arg0, float arg1) {
        // Байткод инструкций: 43
        // Числовые константы: 255.0, 255.0, 255.0, 255.0
        // Вызовы методов: com.sun.prism.paint.Color.getAlpha, com.sun.prism.paint.Color.getRed, com.sun.prism.paint.Color.getGreen, com.sun.prism.paint.Color.getBlue
        // Доступ к полям: com.sun.prism.impl.VertexBuffer.r, com.sun.prism.impl.VertexBuffer.g, com.sun.prism.impl.VertexBuffer.b, com.sun.prism.impl.VertexBuffer.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setPerVertexColor(float arg0) {
        // Байткод инструкций: 17
        // Числовые константы: 255.0
        // Доступ к полям: com.sun.prism.impl.VertexBuffer.a, com.sun.prism.impl.VertexBuffer.b, com.sun.prism.impl.VertexBuffer.g, com.sun.prism.impl.VertexBuffer.r
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void updateVertexColors(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.prism.impl.VertexBuffer.putColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void putColor(int arg0) {
        // Байткод инструкций: 37
        // Доступ к полям: com.sun.prism.impl.VertexBuffer.colorArray, com.sun.prism.impl.VertexBuffer.r, com.sun.prism.impl.VertexBuffer.g, com.sun.prism.impl.VertexBuffer.b, com.sun.prism.impl.VertexBuffer.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void flush() {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.prism.impl.BaseContext.drawQuads
        // Доступ к полям: com.sun.prism.impl.VertexBuffer.index, com.sun.prism.impl.VertexBuffer.ownerCtx, com.sun.prism.impl.VertexBuffer.coordArray, com.sun.prism.impl.VertexBuffer.colorArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void rewind() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.impl.VertexBuffer.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void grow() {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Arrays.copyOf
        // Доступ к полям: com.sun.prism.impl.VertexBuffer.capacity, com.sun.prism.impl.VertexBuffer.colorArray, com.sun.prism.impl.VertexBuffer.coordArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addVert(float arg0, float arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: com.sun.prism.impl.VertexBuffer.grow, com.sun.prism.impl.VertexBuffer.putColor
        // Доступ к полям: com.sun.prism.impl.VertexBuffer.index, com.sun.prism.impl.VertexBuffer.capacity, com.sun.prism.impl.VertexBuffer.coordArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addVert(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 59
        // Вызовы методов: com.sun.prism.impl.VertexBuffer.grow, com.sun.prism.impl.VertexBuffer.putColor и другие...
        // Доступ к полям: com.sun.prism.impl.VertexBuffer.index, com.sun.prism.impl.VertexBuffer.capacity, com.sun.prism.impl.VertexBuffer.coordArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addVert(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 73
        // Вызовы методов: com.sun.prism.impl.VertexBuffer.grow, com.sun.prism.impl.VertexBuffer.putColor и другие...
        // Доступ к полям: com.sun.prism.impl.VertexBuffer.index, com.sun.prism.impl.VertexBuffer.capacity, com.sun.prism.impl.VertexBuffer.coordArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addVertNoCheck(float arg0, float arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: com.sun.prism.impl.VertexBuffer.putColor
        // Доступ к полям: com.sun.prism.impl.VertexBuffer.index, com.sun.prism.impl.VertexBuffer.coordArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addVertNoCheck(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 51
        // Вызовы методов: com.sun.prism.impl.VertexBuffer.putColor и другие...
        // Доступ к полям: com.sun.prism.impl.VertexBuffer.index, com.sun.prism.impl.VertexBuffer.coordArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addVertNoCheck(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 65
        // Вызовы методов: com.sun.prism.impl.VertexBuffer.putColor и другие...
        // Доступ к полям: com.sun.prism.impl.VertexBuffer.index, com.sun.prism.impl.VertexBuffer.coordArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ensureCapacityForQuad() {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.prism.impl.BaseContext.drawQuads
        // Доступ к полям: com.sun.prism.impl.VertexBuffer.index, com.sun.prism.impl.VertexBuffer.capacity, com.sun.prism.impl.VertexBuffer.ownerCtx, com.sun.prism.impl.VertexBuffer.coordArray, com.sun.prism.impl.VertexBuffer.colorArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addQuad(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.prism.impl.VertexBuffer.ensureCapacityForQuad, com.sun.prism.impl.VertexBuffer.addVertNoCheck
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addQuad(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11) {
        // Байткод инструкций: 35
        // Вызовы методов: com.sun.prism.impl.VertexBuffer.ensureCapacityForQuad, com.sun.prism.impl.VertexBuffer.addVertNoCheck
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addMappedQuad(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.prism.impl.VertexBuffer.ensureCapacityForQuad, com.sun.prism.impl.VertexBuffer.addVertNoCheck
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addMappedQuad(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12, float arg13, float arg14, float arg15, float arg16, float arg17, float arg18, float arg19) {
        // Байткод инструкций: 35
        // Вызовы методов: com.sun.prism.impl.VertexBuffer.ensureCapacityForQuad, com.sun.prism.impl.VertexBuffer.addVertNoCheck
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addQuad(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, com.sun.javafx.geom.transform.AffineBase arg8) {
        // Байткод инструкций: 76
        // Вызовы методов: com.sun.prism.impl.VertexBuffer.addQuad, com.sun.javafx.geom.transform.AffineBase.transform и другие...
        // Доступ к полям: com.sun.prism.impl.VertexBuffer.index, com.sun.prism.impl.VertexBuffer.coordArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addSuperQuad(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, boolean arg8) {
        // Байткод инструкций: 290
        // Вызовы методов: com.sun.prism.impl.BaseContext.drawQuads и другие...
        // Доступ к полям: com.sun.prism.impl.VertexBuffer.index, com.sun.prism.impl.VertexBuffer.capacity, com.sun.prism.impl.VertexBuffer.ownerCtx, com.sun.prism.impl.VertexBuffer.coordArray, com.sun.prism.impl.VertexBuffer.colorArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addQuad(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7) {
        // Байткод инструкций: 233
        // Вызовы методов: com.sun.prism.impl.BaseContext.drawQuads и другие...
        // Доступ к полям: com.sun.prism.impl.VertexBuffer.index, com.sun.prism.impl.VertexBuffer.capacity, com.sun.prism.impl.VertexBuffer.ownerCtx, com.sun.prism.impl.VertexBuffer.coordArray, com.sun.prism.impl.VertexBuffer.colorArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addQuadVO(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9) {
        // Байткод инструкций: 233
        // Числовые константы: 255.0, 255.0
        // Вызовы методов: com.sun.prism.impl.BaseContext.drawQuads и другие...
        // Доступ к полям: com.sun.prism.impl.VertexBuffer.index, com.sun.prism.impl.VertexBuffer.capacity, com.sun.prism.impl.VertexBuffer.ownerCtx, com.sun.prism.impl.VertexBuffer.coordArray, com.sun.prism.impl.VertexBuffer.colorArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addMappedPgram(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12, float arg13, float arg14, float arg15, float arg16, float arg17, float arg18, float arg19, com.sun.javafx.geom.transform.AffineBase arg20) {
        // Байткод инструкций: 89
        // Вызовы методов: com.sun.prism.impl.VertexBuffer.addMappedPgram, com.sun.javafx.geom.transform.AffineBase.transform и другие...
        // Доступ к полям: com.sun.prism.impl.VertexBuffer.index, com.sun.prism.impl.VertexBuffer.coordArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addMappedPgram(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12, float arg13, float arg14, float arg15, float arg16, float arg17) {
        // Байткод инструкций: 273
        // Вызовы методов: com.sun.prism.impl.BaseContext.drawQuads и другие...
        // Доступ к полям: com.sun.prism.impl.VertexBuffer.index, com.sun.prism.impl.VertexBuffer.capacity, com.sun.prism.impl.VertexBuffer.ownerCtx, com.sun.prism.impl.VertexBuffer.coordArray, com.sun.prism.impl.VertexBuffer.colorArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addMappedPgram(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12, float arg13, float arg14, float arg15, float arg16, float arg17, float arg18, float arg19, float arg20, float arg21, float arg22, float arg23) {
        // Байткод инструкций: 273
        // Вызовы методов: com.sun.prism.impl.BaseContext.drawQuads и другие...
        // Доступ к полям: com.sun.prism.impl.VertexBuffer.index, com.sun.prism.impl.VertexBuffer.capacity, com.sun.prism.impl.VertexBuffer.ownerCtx, com.sun.prism.impl.VertexBuffer.coordArray, com.sun.prism.impl.VertexBuffer.colorArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
