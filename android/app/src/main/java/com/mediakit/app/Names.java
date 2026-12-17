package com.mediakit.app;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000"}, d2 = {"Lcom/mediakit/app/Names;", "", "()V", "ILLEGAL", "Lkotlin/text/Regex;", "base", "", "name", "fallback", "ext", "sanitize", "maxLen", ""}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Names {
    public static final Names INSTANCE = new Names();
    private static final Regex ILLEGAL = new Regex("[\\\\/:*?\"<>|\\x00-\\x1f]");

    private Names() {
    }

    public static String sanitize$default(Names names, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 100;
        }
        return names.sanitize(str, i);
    }

    public final String sanitize(String name, int maxLen) {
        String str;
        Intrinsics.checkNotNullParameter(name, "name");
        String trimEnd = StringsKt.trimEnd(StringsKt.trim((CharSequence) ILLEGAL.replace(name, "_")).toString(), '.', ' ');
        if (trimEnd.length() == 0) {
            trimEnd = "未命名";
        }
        if (trimEnd.length() <= maxLen) {
            return trimEnd;
        }
        int lastIndexOf = trimEnd.lastIndexOf(46);
        if (lastIndexOf <= 0 || trimEnd.length() - lastIndexOf > 10) {
            str = "";
        } else {
            str = trimEnd.substring(lastIndexOf);
            Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
        }
        if (str.length() != 0) {
            trimEnd = trimEnd.substring(0, lastIndexOf);
            Intrinsics.checkNotNullExpressionValue(trimEnd, "substring(...)");
        }
        return StringsKt.take(trimEnd, maxLen - str.length()) + str;
    }

    public final String ext(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String substringAfterLast = StringsKt.substringAfterLast(name, '.', "");
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = substringAfterLast.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static String base$default(Names names, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "音频";
        }
        return names.base(str, str2);
    }

    public final String base(String name, String fallback) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        String trimStart = StringsKt.trimStart(sanitize$default(this, name, 0, 2, null), '.');
        int lastIndexOf = trimStart.lastIndexOf(46);
        if (lastIndexOf > 0) {
            trimStart = trimStart.substring(0, lastIndexOf);
            Intrinsics.checkNotNullExpressionValue(trimStart, "substring(...)");
        }
        String charSequence = StringsKt.trim((CharSequence) trimStart).toString();
        return charSequence.length() == 0 ? fallback : charSequence;
    }
}
