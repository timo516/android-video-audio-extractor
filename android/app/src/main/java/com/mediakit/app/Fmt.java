package com.mediakit.app;

import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006J\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000bJ\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006"}, d2 = {"Lcom/mediakit/app/Fmt;", "", "()V", "clock", "", "ms", "", "dur", "humanSize", "bytes", "parseTime", "", "raw", "(Ljava/lang/String;)Ljava/lang/Double;", "sec", "seconds", "secMs"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Fmt {
    public static final Fmt INSTANCE = new Fmt();

    private Fmt() {
    }

    public final Double parseTime(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String charSequence = StringsKt.trim((CharSequence) raw).toString();
        if (charSequence.length() == 0) {
            return null;
        }
        if (new Regex("^\\d+(\\.\\d+)?$").matches(charSequence)) {
            return StringsKt.toDoubleOrNull(charSequence);
        }
        String[] split = charSequence.split(":");
        if (split.length >= 2 && split.length <= 3) {
            double d = 0.0d;
            for (int i = 0; i < split.length; i++) {
                Double doubleOrNull = StringsKt.toDoubleOrNull(split[i]);
                if (doubleOrNull == null) {
                    return null;
                }
                double doubleValue = doubleOrNull.doubleValue();
                if (doubleValue < 0.0d) {
                    return null;
                }
                if (i > 0 && doubleValue >= 60.0d) {
                    return null;
                }
                if (i < split.length - 1 && doubleValue != ((long) doubleValue)) {
                    return null;
                }
                d = (d * 60.0d) + doubleValue;
            }
            return Double.valueOf(d);
        }
        return null;
    }

    public final String sec(double seconds) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%.3f", Arrays.copyOf(new Object[]{Double.valueOf(seconds)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public final String secMs(long ms) {
        return sec(ms / 1000.0d);
    }

    public final String clock3(long ms) {
        long v = RangesKt.coerceAtLeast(ms, 0L);
        String format = String.format(Locale.US, "%d:%02d.%03d", Arrays.copyOf(new Object[]{Long.valueOf(v / 60000), Long.valueOf((v / 1000) % 60), Long.valueOf(v % 1000)}, 3));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public final String clockShort(long ms) {
        long v = RangesKt.coerceAtLeast(ms, 0L);
        String format = String.format(Locale.US, "%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(v / 60000), Long.valueOf((v / 1000) % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public final String clock(long ms) {
        long coerceAtLeast = RangesKt.coerceAtLeast(ms, 0L);
        long j = coerceAtLeast / 1000;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%d:%02d.%d", Arrays.copyOf(new Object[]{Long.valueOf(j / 60), Long.valueOf(j % 60), Long.valueOf((coerceAtLeast % 1000) / 100)}, 3));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public final String dur(long ms) {
        long coerceAtLeast = RangesKt.coerceAtLeast(ms, 0L);
        if (coerceAtLeast < LongTask.THRESHOLD_MS) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.US, "%.1f秒", Arrays.copyOf(new Object[]{Double.valueOf(coerceAtLeast / 1000.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }
        long j = coerceAtLeast / 1000;
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String format2 = String.format(Locale.US, "%d分%02d秒", Arrays.copyOf(new Object[]{Long.valueOf(j / 60), Long.valueOf(j % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
        return format2;
    }

    public final String humanSize(long bytes) {
        if (bytes < 1024) {
            return bytes + " B";
        }
        double d = bytes / 1024.0d;
        if (d < 1024.0d) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.US, "%.0f KB", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }
        double d2 = d / 1024.0d;
        if (d2 < 1024.0d) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String format2 = String.format(Locale.US, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1));
            Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
            return format2;
        }
        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
        String format3 = String.format(Locale.US, "%.2f GB", Arrays.copyOf(new Object[]{Double.valueOf(d2 / 1024.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(format3, "format(...)");
        return format3;
    }
}
