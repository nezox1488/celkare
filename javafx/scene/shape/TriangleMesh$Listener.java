package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/TriangleMesh$Listener.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class TriangleMesh$Listener implements javafx.collections.ArrayChangeListener, com.sun.javafx.collections.FloatArraySyncer, com.sun.javafx.collections.IntegerArraySyncer {

    // ========== ПОЛЯ ==========
    protected final javafx.collections.ObservableArray array;
    protected boolean dirty;
    protected boolean dirtyInFull;
    protected int dirtyRangeFrom;
    protected int dirtyRangeLength;
    static final boolean $assertionsDisabled;
    final javafx.scene.shape.TriangleMesh this$0;

    // ========== МЕТОДЫ ==========

    public TriangleMesh$Listener(javafx.scene.shape.TriangleMesh arg0, javafx.collections.ObservableArray arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, javafx.collections.ObservableArray.addListener
        // Доступ к полям: javafx.scene.shape.TriangleMesh$Listener.this$0, javafx.scene.shape.TriangleMesh$Listener.dirty, javafx.scene.shape.TriangleMesh$Listener.dirtyInFull, javafx.scene.shape.TriangleMesh$Listener.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void addDirtyRange(int arg0, int arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: javafx.scene.shape.TriangleMesh$Listener.markDirty, java.lang.Math.min, java.lang.Math.max
        // Доступ к полям: javafx.scene.shape.TriangleMesh$Listener.dirtyInFull, javafx.scene.shape.TriangleMesh$Listener.dirtyRangeLength, javafx.scene.shape.TriangleMesh$Listener.dirtyRangeFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void markDirty() {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.shape.TriangleMesh.setDirty
        // Доступ к полям: javafx.scene.shape.TriangleMesh$Listener.dirty, javafx.scene.shape.TriangleMesh$Listener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onChanged(javafx.collections.ObservableArray arg0, boolean arg1, int arg2, int arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.scene.shape.TriangleMesh$Listener.setDirty, javafx.scene.shape.TriangleMesh$Listener.addDirtyRange
        // Доступ к полям: javafx.scene.shape.TriangleMesh$Listener.this$0, javafx.scene.shape.TriangleMesh.isValidDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setDirty(boolean arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: javafx.scene.shape.TriangleMesh$Listener.markDirty, javafx.collections.ObservableArray.size
        // Доступ к полям: javafx.scene.shape.TriangleMesh$Listener.dirtyInFull, javafx.scene.shape.TriangleMesh$Listener.dirtyRangeFrom, javafx.scene.shape.TriangleMesh$Listener.array, javafx.scene.shape.TriangleMesh$Listener.dirtyRangeLength, javafx.scene.shape.TriangleMesh$Listener.dirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float[] syncTo(float[] arg0, int[] arg1) {
        // Байткод инструкций: 64
        // Вызовы методов: java.lang.AssertionError.<init>, javafx.collections.ObservableFloatArray.size, javafx.collections.ObservableFloatArray.toArray, javafx.collections.ObservableFloatArray.copyTo и другие...
        // Доступ к полям: javafx.scene.shape.TriangleMesh$Listener.$assertionsDisabled, javafx.scene.shape.TriangleMesh$Listener.array, javafx.scene.shape.TriangleMesh$Listener.dirtyInFull, javafx.scene.shape.TriangleMesh$Listener.dirtyRangeFrom, javafx.scene.shape.TriangleMesh$Listener.dirtyRangeLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int[] syncTo(int[] arg0, int[] arg1) {
        // Байткод инструкций: 64
        // Вызовы методов: java.lang.AssertionError.<init>, javafx.collections.ObservableIntegerArray.size, javafx.collections.ObservableIntegerArray.toArray, javafx.collections.ObservableIntegerArray.copyTo и другие...
        // Доступ к полям: javafx.scene.shape.TriangleMesh$Listener.$assertionsDisabled, javafx.scene.shape.TriangleMesh$Listener.array, javafx.scene.shape.TriangleMesh$Listener.dirtyInFull, javafx.scene.shape.TriangleMesh$Listener.dirtyRangeFrom, javafx.scene.shape.TriangleMesh$Listener.dirtyRangeLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
