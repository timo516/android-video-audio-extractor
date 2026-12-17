package com.mediakit.app;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006J$\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006J,\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u0006J\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0014\u0010\u0014\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000"}, d2 = {"Lcom/mediakit/app/Timeline;", "", "()V", "BUCKETS", "", "MIN_KEEP_MS", "", "MIN_SEL_MS", "add", "", "Lkotlin/ranges/LongRange;", "deleted", "durationMs", "keepOnly", "s0", "e0", "kept", "minKeepMs", "merge", "ranges", "total"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Timeline {
    public static final int BUCKETS = 1600;
    public static final Timeline INSTANCE = new Timeline();
    public static final long MIN_KEEP_MS = 50;
    public static final long MIN_SEL_MS = 300;

    private Timeline() {
    }

    public final List<LongRange> merge(List<LongRange> ranges) {
        Intrinsics.checkNotNullParameter(ranges, "ranges");
        if (ranges.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(ranges.size());
        for (LongRange longRange : CollectionsKt.sortedWith(ranges, new AnonymousClass1())) {
            LongRange longRange2 = (LongRange) CollectionsKt.lastOrNull((List) arrayList);
            if (longRange2 != null && longRange.getFirst() <= longRange2.getLast()) {
                arrayList.set(arrayList.size() - 1, new LongRange(longRange2.getFirst(), Math.max(longRange2.getLast(), longRange.getLast())));
            } else {
                arrayList.add(longRange);
            }
        }
        return arrayList;
    }

    /* renamed from: com.mediakit.app.Timeline$1, reason: invalid class name */
    class AnonymousClass1 implements Comparator<LongRange> {
        AnonymousClass1() {
        }

        @Override // java.util.Comparator
        public final int compare(LongRange longRange, LongRange longRange2) {
            return ComparisonsKt.compareValues(Long.valueOf(longRange.getFirst()), Long.valueOf(longRange2.getFirst()));
        }
    }

    public final List<LongRange> add(List<LongRange> deleted, LongRange add, long durationMs) {
        Intrinsics.checkNotNullParameter(deleted, "deleted");
        Intrinsics.checkNotNullParameter(add, "add");
        long coerceIn = RangesKt.coerceIn(add.getFirst(), 0L, durationMs);
        long coerceIn2 = RangesKt.coerceIn(add.getLast(), 0L, durationMs);
        if (coerceIn2 <= coerceIn) {
            return new ArrayList(deleted);
        }
        return merge(CollectionsKt.plus((Collection) CollectionsKt.toList(deleted), (Iterable) CollectionsKt.listOf(new LongRange(coerceIn, coerceIn2))));
    }

    public final List<LongRange> keepOnly(long s0, long e0, long durationMs) {
        long coerceIn = RangesKt.coerceIn(s0, 0L, durationMs);
        long coerceIn2 = RangesKt.coerceIn(e0, 0L, durationMs);
        if (coerceIn2 <= coerceIn) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(2);
        if (coerceIn > 0) {
            arrayList.add(new LongRange(0L, coerceIn));
        }
        if (coerceIn2 < durationMs) {
            arrayList.add(new LongRange(coerceIn2, durationMs));
        }
        return merge(arrayList);
    }

    public static List kept$default(Timeline timeline, List list, long j, long j2, int i, Object obj) {
        if ((i & 4) != 0) {
            j2 = 50;
        }
        return timeline.kept(list, j, j2);
    }

    public final List<LongRange> kept(List<LongRange> deleted, long durationMs, long minKeepMs) {
        Intrinsics.checkNotNullParameter(deleted, "deleted");
        long j = 0;
        if (durationMs <= 0) {
            return CollectionsKt.emptyList();
        }
        if (deleted.isEmpty()) {
            return CollectionsKt.listOf(new LongRange(0L, durationMs));
        }
        ArrayList arrayList = new ArrayList();
        for (LongRange longRange : CollectionsKt.sortedWith(deleted, new AnonymousClass2())) {
            if (longRange.getFirst() > j) {
                arrayList.add(new LongRange(j, longRange.getFirst()));
            }
            j = Math.max(j, longRange.getLast());
        }
        if (j < durationMs) {
            arrayList.add(new LongRange(j, durationMs));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            LongRange longRange2 = (LongRange) next;
            if (longRange2.getLast() - longRange2.getFirst() >= minKeepMs) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    /* renamed from: com.mediakit.app.Timeline$2, reason: invalid class name */
    class AnonymousClass2 implements Comparator<LongRange> {
        AnonymousClass2() {
        }

        @Override // java.util.Comparator
        public final int compare(LongRange longRange, LongRange longRange2) {
            return ComparisonsKt.compareValues(Long.valueOf(longRange.getFirst()), Long.valueOf(longRange2.getFirst()));
        }
    }

    public final long total(List<LongRange> ranges) {
        Intrinsics.checkNotNullParameter(ranges, "ranges");
        long j = 0;
        for (LongRange longRange : ranges) {
            j += longRange.getLast() - longRange.getFirst();
        }
        return j;
    }
}
