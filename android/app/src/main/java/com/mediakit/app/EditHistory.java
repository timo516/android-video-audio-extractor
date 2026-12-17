package com.mediakit.app;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011J\u0006\u0010\u0013\u001a\u00020\u0014J\u0014\u0010\u0015\u001a\u00020\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u001c\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u001c\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R*\u0010\b\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0007R*\u0010\u000f\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n`\fX\u0082\u0004¢\u0006\u0002\n\u0000"}, d2 = {"Lcom/mediakit/app/EditHistory;", "", "limit", "", "(I)V", "redoDepth", "getRedoDepth", "()I", "redoStack", "Ljava/util/ArrayList;", "", "Lkotlin/ranges/LongRange;", "Lkotlin/collections/ArrayList;", "undoDepth", "getUndoDepth", "undoStack", "canRedo", "", "canUndo", "clear", "", "record", "before", "redo", "current", "undo"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final class EditHistory {
    private final int limit;
    private final ArrayList<List<LongRange>> redoStack;
    private final ArrayList<List<LongRange>> undoStack;

    public EditHistory() {
        this(0, 1, null);
    }

    public EditHistory(int i) {
        this.limit = i;
        this.undoStack = new ArrayList<>();
        this.redoStack = new ArrayList<>();
    }

    public EditHistory(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 100 : i);
    }

    public final int getUndoDepth() {
        return this.undoStack.size();
    }

    public final int getRedoDepth() {
        return this.redoStack.size();
    }

    public final boolean canUndo() {
        return !this.undoStack.isEmpty();
    }

    public final boolean canRedo() {
        return !this.redoStack.isEmpty();
    }

    public final void record(List<LongRange> before) {
        Intrinsics.checkNotNullParameter(before, "before");
        this.undoStack.add(new ArrayList(before));
        if (this.undoStack.size() > this.limit) {
            this.undoStack.remove(0);
        }
        this.redoStack.clear();
    }

    public final List<LongRange> undo(List<LongRange> current) {
        Intrinsics.checkNotNullParameter(current, "current");
        if (this.undoStack.isEmpty()) {
            return null;
        }
        List<LongRange> remove = this.undoStack.remove(this.undoStack.size() - 1);
        Intrinsics.checkNotNullExpressionValue(remove, "removeAt(...)");
        this.redoStack.add(new ArrayList(current));
        return remove;
    }

    public final List<LongRange> redo(List<LongRange> current) {
        Intrinsics.checkNotNullParameter(current, "current");
        if (this.redoStack.isEmpty()) {
            return null;
        }
        List<LongRange> remove = this.redoStack.remove(this.redoStack.size() - 1);
        Intrinsics.checkNotNullExpressionValue(remove, "removeAt(...)");
        this.undoStack.add(new ArrayList(current));
        return remove;
    }

    public final void clear() {
        this.undoStack.clear();
        this.redoStack.clear();
    }
}
