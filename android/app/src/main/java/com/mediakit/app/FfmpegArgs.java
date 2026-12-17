package com.mediakit.app;

import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\u000b\u001a\u00020\u0005J;\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013J\u0014\u0010\u0017\u001a\u00020\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\nJ\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005J2\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\n2\u0006\u0010\u000b\u001a\u00020\u0005J<\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\u000b\u001a\u00020\u0005J\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J$\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005J\u000e\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u0005J\u000e\u0010'\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u0005J\u000e\u0010(\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000"}, d2 = {"Lcom/mediakit/app/FfmpegArgs;", "", "()V", "AUDIO_EXT", "", "", "MIME", "", "VIDEO_EXT", "audioCodec", "", "outExt", "clip", "srcPath", "outPath", "startSec", "", "durSec", "precise", "", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/Double;Z)Ljava/util/List;", "clipContainer", "srcName", "concatFilter", "kept", "Lkotlin/ranges/LongRange;", "decodeToPcm", "rawPath", "exportConcat", "exportOne", "startMs", "", "endMs", "totalMs", "extractCopy", "extractEncode", "fmt", "isAudioExt", "ext", "isVideoExt", "mimeFor"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final class FfmpegArgs {
    public static final FfmpegArgs INSTANCE = new FfmpegArgs();
    private static final Set<String> VIDEO_EXT = new java.util.HashSet<String>(java.util.Arrays.asList("mp4", "m4v", "mov", "mkv", "webm", "avi", "ts", "m2ts", "3gp", "flv", "wmv"));
    private static final Set<String> AUDIO_EXT = new java.util.HashSet<String>(java.util.Arrays.asList("mp3", "m4a", "aac", "wav", "flac", "ogg", "opus", "mka", "amr", "wma", "aiff", "ape"));
    private static final Map<String, String> MIME = buildMime();

    private static Map<String, String> buildMime() {
        Map<String, String> m = new java.util.HashMap<>();
        m.put("mp4", "video/mp4");
        m.put("m4v", "video/mp4");
        m.put("mov", "video/quicktime");
        m.put("mkv", "video/x-matroska");
        m.put("webm", "video/webm");
        m.put("avi", "video/x-msvideo");
        m.put("ts", "video/mp2t");
        m.put("m2ts", "video/mp2t");
        m.put("3gp", "video/3gpp");
        m.put("flv", "video/x-flv");
        m.put("wmv", "video/x-ms-wmv");
        m.put("mp3", "audio/mpeg");
        m.put("m4a", "audio/mp4");
        m.put("aac", "audio/aac");
        m.put("wav", "audio/wav");
        m.put("flac", "audio/flac");
        m.put("ogg", "audio/ogg");
        m.put("opus", "audio/opus");
        m.put("mka", "audio/x-matroska");
        return m;
    }

    private FfmpegArgs() {
    }

    public final boolean isVideoExt(String ext) {
        Intrinsics.checkNotNullParameter(ext, "ext");
        return VIDEO_EXT.contains(ext);
    }

    public final boolean isAudioExt(String ext) {
        Intrinsics.checkNotNullParameter(ext, "ext");
        return AUDIO_EXT.contains(ext);
    }

    public final String mimeFor(String ext) {
        Intrinsics.checkNotNullParameter(ext, "ext");
        String str = MIME.get(ext);
        return str == null ? "application/octet-stream" : str;
    }

    public final String clipContainer(String srcName, boolean precise) {
        Intrinsics.checkNotNullParameter(srcName, "srcName");
        if (precise) {
            return "mp4";
        }
        String ext = Names.INSTANCE.ext(srcName);
        return (VIDEO_EXT.contains(ext) || AUDIO_EXT.contains(ext)) ? ext : "mp4";
    }

    public final List<String> extractCopy(String srcPath, String outPath) {
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(outPath, "outPath");
        return java.util.Arrays.asList("-y", "-i", srcPath, "-vn", "-c:a", "copy", outPath);
    }

    public final List<String> extractEncode(String srcPath, String outPath, String fmt) {
        List listOf;
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(outPath, "outPath");
        Intrinsics.checkNotNullParameter(fmt, "fmt");
        List<String> mutableListOf = CollectionsKt.mutableListOf("-y", "-i", srcPath, "-vn");
        int hashCode = fmt.hashCode();
        if (hashCode != 108272) {
            if (hashCode != 117484) {
                if (hashCode == 3145576 && fmt.equals("flac")) {
                    listOf = java.util.Arrays.asList("-c:a", "flac");
                } else {
                    listOf = java.util.Arrays.asList("-c:a", "aac", "-b:a", "192k");
                }
            } else if (fmt.equals("wav")) {
                listOf = java.util.Arrays.asList("-c:a", "pcm_s16le");
            } else {
                listOf = java.util.Arrays.asList("-c:a", "aac", "-b:a", "192k");
            }
        } else if (fmt.equals("mp3")) {
            listOf = java.util.Arrays.asList("-c:a", "libmp3lame", "-b:a", "192k");
        } else {
            listOf = java.util.Arrays.asList("-c:a", "aac", "-b:a", "192k");
        }
        CollectionsKt.addAll(mutableListOf, listOf);
        mutableListOf.add(outPath);
        return mutableListOf;
    }

    public final List<String> clip(String srcPath, String outPath, double startSec, Double durSec, boolean precise) {
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(outPath, "outPath");
        List<String> mutableListOf = CollectionsKt.mutableListOf("-y");
        if (startSec > 0.0d) {
            mutableListOf.add("-ss");
            mutableListOf.add(Fmt.INSTANCE.sec(startSec));
        }
        mutableListOf.add("-i");
        mutableListOf.add(srcPath);
        if (durSec != null && durSec.doubleValue() > 0.0d) {
            mutableListOf.add("-t");
            mutableListOf.add(Fmt.INSTANCE.sec(durSec.doubleValue()));
        }
        if (precise) {
            CollectionsKt.addAll(mutableListOf, java.util.Arrays.asList("-c:v", "libx264", "-preset", "veryfast", "-crf", "20", "-pix_fmt", "yuv420p", "-c:a", "aac", "-b:a", "192k", "-movflags", "+faststart"));
        } else {
            CollectionsKt.addAll(mutableListOf, java.util.Arrays.asList("-c", "copy", "-map", "0:v:0?", "-map", "0:a:0?"));
        }
        mutableListOf.add(outPath);
        return mutableListOf;
    }

    public final List<String> decodeToPcm(String srcPath, String rawPath) {
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(rawPath, "rawPath");
        return java.util.Arrays.asList("-y", "-i", srcPath, "-vn", "-ac", "1", "-ar", "8000", "-f", "s16le", rawPath);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public final List<String> audioCodec(String outExt) {
        Intrinsics.checkNotNullParameter(outExt, "outExt");
        switch (outExt.hashCode()) {
            case 108272:
                if (outExt.equals("mp3")) {
                    return java.util.Arrays.asList("-c:a", "libmp3lame", "-b:a", "192k");
                }
                break;
            case 109967:
                if (outExt.equals("ogg")) {
                    return java.util.Arrays.asList("-c:a", "libvorbis", "-q:a", "5");
                }
                break;
            case 117484:
                if (outExt.equals("wav")) {
                    return java.util.Arrays.asList("-c:a", "pcm_s16le");
                }
                break;
            case 3145576:
                if (outExt.equals("flac")) {
                    return java.util.Arrays.asList("-c:a", "flac");
                }
                break;
            case 3418175:
                if (outExt.equals("opus")) {
                    return java.util.Arrays.asList("-c:a", "libopus", "-b:a", "128k");
                }
                break;
        }
        return java.util.Arrays.asList("-c:a", "aac", "-b:a", "192k");
    }

    public final List<String> exportOne(String srcPath, String outPath, long startMs, long endMs, long totalMs, String outExt) {
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(outPath, "outPath");
        Intrinsics.checkNotNullParameter(outExt, "outExt");
        List<String> mutableListOf = CollectionsKt.mutableListOf("-y");
        if (startMs > 0) {
            mutableListOf.add("-ss");
            mutableListOf.add(Fmt.INSTANCE.secMs(startMs));
        }
        mutableListOf.add("-i");
        mutableListOf.add(srcPath);
        if (totalMs > 0 && endMs < totalMs) {
            mutableListOf.add("-t");
            mutableListOf.add(Fmt.INSTANCE.secMs(endMs - startMs));
        }
        mutableListOf.add("-vn");
        CollectionsKt.addAll(mutableListOf, audioCodec(outExt));
        mutableListOf.add(outPath);
        return mutableListOf;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.Iterator, kotlin.collections.IntIterator] */
    public final String concatFilter(List<LongRange> kept) {
        Intrinsics.checkNotNullParameter(kept, "kept");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (LongRange longRange : kept) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            LongRange longRange2 = longRange;
            sb.append("[0:a]atrim=start=");
            sb.append(Fmt.INSTANCE.secMs(longRange2.getFirst()));
            sb.append(":end=");
            sb.append(Fmt.INSTANCE.secMs(longRange2.getLast()));
            sb.append(",asetpts=PTS-STARTPTS[a");
            sb.append(i);
            sb.append("];");
            i = i2;
        }
        for (int nextInt = 0; nextInt < kept.size(); nextInt++) {
            sb.append("[a");
            sb.append(nextInt);
            sb.append("]");
        }
        sb.append("concat=n=");
        sb.append(kept.size());
        sb.append(":v=0:a=1[out]");
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public final List<String> exportConcat(String srcPath, String outPath, List<LongRange> kept, String outExt) {
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(outPath, "outPath");
        Intrinsics.checkNotNullParameter(kept, "kept");
        Intrinsics.checkNotNullParameter(outExt, "outExt");
        List<String> mutableListOf = CollectionsKt.mutableListOf("-y", "-i", srcPath, "-filter_complex", concatFilter(kept), "-map", "[out]", "-vn");
        CollectionsKt.addAll(mutableListOf, audioCodec(outExt));
        mutableListOf.add(outPath);
        return mutableListOf;
    }
}
