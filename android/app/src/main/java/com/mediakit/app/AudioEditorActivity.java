package com.mediakit.app;

import android.content.Intent;
import android.graphics.Typeface;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import com.mediakit.app.MediaInfo;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000¹\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0006*\u0001t\u0018\u00002\u00020\u0001:\u0001yB\u0007¢\u0006\u0004\bw\u0010xJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J \u0010\u000e\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000b2\u0006\u0010\t\u001a\u00020\bH\u0002J8\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00100\u000b2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00060\u0012H\u0002J\u0010\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\fH\u0002J\b\u0010\u0019\u001a\u00020\u0006H\u0002J\b\u0010\u001a\u001a\u00020\u0006H\u0002J\u0018\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0010H\u0002J\u0016\u0010!\u001a\u00020\u00062\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\u0016\u0010\"\u001a\u00020\u00062\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\b\u0010$\u001a\u00020\u0006H\u0002J&\u0010'\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010&\u001a\u00020\u0010H\u0002J\u0010\u0010*\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H\u0002J\u0012\u0010-\u001a\u00020\u00062\b\u0010,\u001a\u0004\u0018\u00010+H\u0014J\b\u0010.\u001a\u00020\u0006H\u0014J\u001c\u00100\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00132\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\rH\u0002J\b\u00101\u001a\u00020\u0006H\u0002J\"\u00107\u001a\u00020\u00062\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u0002022\b\u00106\u001a\u0004\u0018\u000105H\u0014J\b\u00108\u001a\u00020\u0006H\u0002J\u0010\u0010:\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u0010H\u0002J\b\u0010;\u001a\u00020\u0006H\u0002J\b\u0010<\u001a\u00020\u0006H\u0002J\b\u0010=\u001a\u00020\u0006H\u0002J\b\u0010>\u001a\u00020\u0006H\u0002J\b\u0010?\u001a\u00020\u0006H\u0002J\b\u0010@\u001a\u00020\u0006H\u0002J\b\u0010A\u001a\u00020\u0006H\u0002J\b\u0010B\u001a\u00020\u0006H\u0002J\b\u0010C\u001a\u00020\u0006H\u0002J\b\u0010D\u001a\u00020\u0006H\u0002J\b\u0010E\u001a\u00020\u0006H\u0002R\u0016\u0010F\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010K\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010M\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010JR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010Q\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010LR\u0016\u0010T\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010LR\u0016\u0010U\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010GR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Y\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010JR\u0016\u0010Z\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010JR\u0018\u0010[\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010]\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010JR\u0016\u0010^\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b^\u0010JR\u0016\u0010`\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\u001a\u0010b\u001a\u00020\u00138\u0014X\u0094D¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR$\u0010h\u001a\u0012\u0012\u0004\u0012\u00020\u001f0fj\b\u0012\u0004\u0012\u00020\u001f`g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010k\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010n\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010p\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010r\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0014\u0010u\u001a\u00020t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010v"}, d2 = {"Lcom/mediakit/app/AudioEditorActivity;", "Lcom/mediakit/app/BaseActivity;", "Landroid/view/View;", "buildUi", "", "visible", "", "showProgress", "Landroid/net/Uri;", "u", "importUri", "Lkotlin/Pair;", "Ljava/io/File;", "", "prepareSource", "src", "", "totalUs", "Lkotlin/Function1;", "", "onProgress", "", "buildPeaks", "work", "clearWorkFiles", "preparePlayer", "releasePlayer", "s0", "e0", "addDeleted", "", "Lkotlin/ranges/LongRange;", "next", "commit", "applyDeleted", "keptSegments", "updateDelText", "kept", "totalMs", "doExport", "Landroid/media/MediaPlayer;", "p", "isPlaying", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onDestroy", "label", "setProgress", "pickFile", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "togglePlay", "ms", "seekTo", "previewSelection", "stopPreview", "setStartAtPlayhead", "setEndAtPlayhead", "updateSelText", "markDeleteSelection", "keepOnlySelection", "undoDelete", "redoDelete", "clearDelete", "export", "busy", "Z", "Landroid/widget/TextView;", "delView", "Landroid/widget/TextView;", "durationMs", "J", "infoView", "Landroid/widget/Button;", "playBtn", "Landroid/widget/Button;", "player", "Landroid/media/MediaPlayer;", "previewEndMs", "previewStartMs", "previewing", "Landroid/widget/ProgressBar;", "progress", "Landroid/widget/ProgressBar;", "progressText", "selView", "srcFile", "Ljava/io/File;", "statusView", "titleView", "Lcom/mediakit/app/WaveView;", "wave", "Lcom/mediakit/app/WaveView;", "buttonTextSize", "F", "getButtonTextSize", "()F", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "deleted", "Ljava/util/ArrayList;", "Lcom/mediakit/app/EditHistory;", "history", "Lcom/mediakit/app/EditHistory;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "lastPct", "I", "lastPlayLabel", "Ljava/lang/String;", "com/mediakit/app/AudioEditorActivity$ticker$1", "ticker", "Lcom/mediakit/app/AudioEditorActivity$ticker$1;", "<init>", "()V", "Companion"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class AudioEditorActivity extends BaseActivity {
    public static final String EXTRA_URI = "extra_uri";
    private static final int REQ_PICK = 2001;
    private boolean busy;
    private TextView delView;
    private LinearLayout dropzone;
    private long durationMs;
    private LinearLayout fileCard;
    private TextView fileStateView;
    private TextView infoView;
    private Button playBtn;
    private MediaPlayer player;
    private long previewEndMs;
    private long previewStartMs;
    private boolean previewing;
    private ProgressBar progress;
    private TextView progressText;
    private TextView rulerEnd;
    private TextView rulerMid;
    private TextView rulerStart;
    private TextView selView;
    private File srcFile;
    private TextView statusView;
    private TextView titleView;
    private WaveView wave;
    private final float buttonTextSize = 13.0f;
    private final ArrayList<LongRange> deleted = new ArrayList<>();
    private final EditHistory history = new EditHistory(0, 1, null);
    private final Handler handler = new Handler(Looper.getMainLooper());
    private int lastPct = -1;
    private String lastPlayLabel = "";
    private final Runnable ticker = new AnonymousClass1();

    private final void addDeleted(long s0, long e0) {
        long j = this.durationMs;
        if (j > 0) {
            long coerceIn = RangesKt.coerceIn(s0, 0L, j);
            long coerceIn2 = RangesKt.coerceIn(e0, 0L, this.durationMs);
            if (coerceIn2 > coerceIn) {
                List<LongRange> add = Timeline.INSTANCE.add(this.deleted, new LongRange(coerceIn, coerceIn2), this.durationMs);
                if (Intrinsics.areEqual(add, this.deleted)) {
                    return;
                }
                commit(add);
            }
        }
    }

    private final void applyDeleted(List<LongRange> next) {
        this.deleted.clear();
        this.deleted.addAll(next);
        WaveView waveView = this.wave;
        if (waveView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wave");
            waveView = null;
        }
        waveView.setDeleted(new ArrayList(this.deleted));
        updateDelText();
    }

    private final Pair<float[], Long> buildPeaks(File src, long totalUs, Function1<? super Float, Unit> onProgress) {
        File parentFile = src.getParentFile();
        if (parentFile == null) {
            parentFile = getCacheDir();
        }
        File file = new File(parentFile, "peaks.raw");
        if (file.exists()) {
            file.delete();
        }
        Ffmpeg ffmpeg = Ffmpeg.INSTANCE;
        FfmpegArgs ffmpegArgs = FfmpegArgs.INSTANCE;
        String absolutePath = src.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        String absolutePath2 = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        String run = ffmpeg.run(this, ffmpegArgs.decodeToPcm(absolutePath, absolutePath2), totalUs, new AnonymousClass25(onProgress));
        if (run != null || !file.exists() || file.length() == 0) {
            file.delete();
            return TuplesKt.to(new float[0], 0L);
        }
        int length = (int) (file.length() / 2);
        if (length <= 0) {
            file.delete();
            return TuplesKt.to(new float[0], 0L);
        }
        float[] fArr = new float[Timeline.BUCKETS];
        try {
            DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(file), 65536));
            for (int i = 0; i < length; i++) {
                try {
                    int lo = dataInputStream.read();
                    int hi = dataInputStream.read();
                    if (hi < 0 || lo < 0) {
                        break;
                    }
                    float abs = Math.abs((int) ((short) (lo | (hi << 8)))) / 32768.0f;
                    int coerceIn = RangesKt.coerceIn((int) ((i * 1600) / length), 0, 1599);
                    if (abs > fArr[coerceIn]) {
                        fArr[coerceIn] = abs;
                    }
                } finally {
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(dataInputStream, null);
        } catch (Throwable unused) {
        }
        file.delete();
        float f = 0.0f;
        for (int i2 = 0; i2 < 1600; i2++) {
            float f2 = fArr[i2];
            if (f2 > f) {
                f = f2;
            }
        }
        if (f > 0.0f) {
            for (int i3 = 0; i3 < 1600; i3++) {
                fArr[i3] = (float) Math.sqrt(fArr[i3] / f);
            }
        }
        return TuplesKt.to(fArr, Long.valueOf((length * 1000) / 8000));
    }

    private final View buildUi() {
        ScrollView scrollView = new ScrollView(this);
        scrollView.setBackgroundColor(paper());
        scrollView.setFillViewport(true);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        int dp = dp(20);
        linearLayout.setPadding(dp, dp(16), dp, dp(28));
        linearLayout.addView(topBar("音频剪辑与导出"), matchWrap(0));
        SpannableString spannableString = new SpannableString("把这段声音，剪成你要的那一段。");
        spannableString.setSpan(new ForegroundColorSpan(accent()), 11, 14, 33);
        TextView textView = new TextView(this);
        textView.setText(spannableString);
        textView.setTextSize(28.0f);
        textView.setTypeface(serifBold());
        textView.setTextColor(ink());
        textView.setLineSpacing(dp(4), 1.0f);
        textView.setIncludeFontPadding(false);
        linearLayout.addView(textView, matchWrap(20));
        TextView textView2 = new TextView(this);
        textView2.setText("拖波形选段、删中间、拼接，导出格式任选。全程本地处理，不联网。");
        textView2.setTextSize(13.0f);
        textView2.setTextColor(ink2());
        textView2.setLineSpacing(dp(4), 1.0f);
        linearLayout.addView(textView2, matchWrap(8));
        linearLayout.addView(spacedDivider(18, 12));
        TextView textView3 = new TextView(this);
        this.fileStateView = textView3;
        textView3.setText("未选择");
        linearLayout.addView(sectionHead("当前文件", this.fileStateView), matchWrap(0));
        LinearLayout linearLayout2 = new LinearLayout(this);
        this.dropzone = linearLayout2;
        linearLayout2.setOrientation(1);
        this.dropzone.setGravity(1);
        this.dropzone.setBackground(cardBg(true));
        this.dropzone.setPadding(dp(20), dp(22), dp(20), dp(22));
        ImageView imageView = new ImageView(this);
        imageView.setImageResource(R.drawable.ic_upload);
        imageView.setColorFilter(ink3());
        this.dropzone.addView(imageView, new LinearLayout.LayoutParams(dp(26), dp(26)));
        TextView textView4 = new TextView(this);
        textView4.setText("选一个音频或视频文件");
        textView4.setTextSize(15.0f);
        textView4.setTypeface(bold());
        textView4.setTextColor(ink());
        textView4.setGravity(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(8);
        this.dropzone.addView(textView4, layoutParams);
        TextView textView5 = new TextView(this);
        textView5.setText("视频会自动只取音轨，最大 512 MB。");
        textView5.setTextSize(12.0f);
        textView5.setTextColor(ink3());
        textView5.setGravity(17);
        this.dropzone.addView(textView5, matchWrap(4));
        Button pickButton = pickButton("选择文件", new AnonymousClass2(this));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, dp(44));
        layoutParams2.topMargin = dp(12);
        layoutParams2.gravity = 1;
        this.dropzone.addView(pickButton, layoutParams2);
        linearLayout.addView(this.dropzone, matchWrap(10));
        LinearLayout linearLayout3 = new LinearLayout(this);
        this.fileCard = linearLayout3;
        linearLayout3.setOrientation(1);
        this.fileCard.setBackground(cardBg(false));
        this.fileCard.setPadding(dp(16), dp(14), dp(16), dp(14));
        this.fileCard.setVisibility(8);
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(48);
        TextView textView6 = new TextView(this);
        this.titleView = textView6;
        textView6.setText("还没导入文件");
        this.titleView.setTextSize(16.0f);
        this.titleView.setTypeface(bold());
        this.titleView.setTextColor(ink());
        this.titleView.setMaxLines(3);
        linearLayout4.addView(this.titleView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        ImageView imageView2 = new ImageView(this);
        imageView2.setImageResource(R.drawable.ic_close);
        imageView2.setColorFilter(ink3());
        imageView2.setPadding(dp(10), dp(4), dp(4), dp(10));
        imageView2.setOnClickListener(new AnonymousClass3(this));
        linearLayout4.addView(imageView2, new LinearLayout.LayoutParams(dp(34), dp(34)));
        this.fileCard.addView(linearLayout4);
        TextView textView7 = new TextView(this);
        this.infoView = textView7;
        textView7.setText("还没导入文件");
        this.infoView.setTextSize(13.0f);
        this.infoView.setTextColor(ink2());
        this.infoView.setLineSpacing(dp(3), 1.0f);
        this.infoView.setPadding(0, dp(4), 0, 0);
        this.fileCard.addView(this.infoView, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(this.fileCard, matchWrap(10));
        linearLayout.addView(spacedDivider(18, 12));
        TextView textView8 = new TextView(this);
        textView8.setText("拖手柄改边界");
        linearLayout.addView(sectionHead("波形与选区", textView8), matchWrap(0));
        LinearLayout linearLayout5 = new LinearLayout(this);
        linearLayout5.setOrientation(1);
        linearLayout5.setBackground(cardBg(false));
        linearLayout5.setPadding(dp(10), dp(10), dp(10), dp(6));
        WaveView waveView = new WaveView(this);
        this.wave = waveView;
        waveView.applyDark(isDark());
        linearLayout5.addView(this.wave, new LinearLayout.LayoutParams(-1, dp(150)));
        this.wave.setOnSelectionChanged(new AnonymousClass4(this));
        this.wave.setOnSeek(new AnonymousClass5(this));
        LinearLayout linearLayout6 = new LinearLayout(this);
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(dp(2), dp(2), dp(2), dp(4));
        this.rulerStart = rulerText("0:00", 8388611);
        this.rulerMid = rulerText("—", 17);
        this.rulerEnd = rulerText("0:00", 8388613);
        linearLayout6.addView(this.rulerStart, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout6.addView(this.rulerMid, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout6.addView(this.rulerEnd, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout5.addView(linearLayout6, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(linearLayout5, matchWrap(10));
        LinearLayout linearLayout7 = new LinearLayout(this);
        linearLayout7.setOrientation(0);
        linearLayout7.setGravity(16);
        TextView textView9 = new TextView(this);
        this.selView = textView9;
        textView9.setText("选区 —");
        textView9.setTextSize(13.0f);
        textView9.setTypeface(Typeface.MONOSPACE);
        textView9.setTextColor(ink());
        linearLayout7.addView(textView9, new LinearLayout.LayoutParams(0, -2, 1.0f));
        Button previewBtn = actionButton("▶ 试听选区", new AnonymousClass7(this));
        LinearLayout.LayoutParams previewLp = new LinearLayout.LayoutParams(-2, dp(42));
        previewLp.leftMargin = dp(4);
        linearLayout7.addView(previewBtn, previewLp);
        Button stopBtn = actionButton("■ 停止", new AnonymousClass8(this));
        LinearLayout.LayoutParams stopLp = new LinearLayout.LayoutParams(-2, dp(42));
        stopLp.leftMargin = dp(4);
        linearLayout7.addView(stopBtn, stopLp);
        linearLayout.addView(linearLayout7, matchWrap(10));
        LinearLayout linearLayout8 = new LinearLayout(this);
        linearLayout8.setOrientation(0);
        Button actionButton = actionButton("▶ 播放", new AnonymousClass6(this));
        this.playBtn = actionButton;
        linearLayout8.addView(actionButton, btnLp(0, 4));
        linearLayout8.addView(actionButton("起点=播放头", new AnonymousClass9(this)), btnLp(4, 4));
        linearLayout8.addView(actionButton("终点=播放头", new AnonymousClass10(this)), btnLp(4, 0));
        linearLayout.addView(linearLayout8, matchWrap(6));
        linearLayout.addView(hint("拖手柄改边界；按选区中间可整体挪；按选区外移动播放头。"));
        linearLayout.addView(spacedDivider(18, 12));
        TextView textView10 = new TextView(this);
        textView10.setText("标记后统一导出");
        linearLayout.addView(sectionHead("剪辑操作", textView10), matchWrap(0));
        LinearLayout linearLayout9 = new LinearLayout(this);
        linearLayout9.setOrientation(0);
        linearLayout9.addView(softButton("删掉这段", new AnonymousClass11(this)), btnLp(0, 4));
        linearLayout9.addView(actionButton("只留这段", new AnonymousClass12(this)), btnLp(4, 0));
        linearLayout.addView(linearLayout9, matchWrap(10));
        TextView textView11 = new TextView(this);
        this.delView = textView11;
        textView11.setText("没有标记删除的片段");
        this.delView.setTextSize(12.0f);
        this.delView.setTextColor(ink2());
        this.delView.setLineSpacing(dp(3), 1.0f);
        linearLayout.addView(this.delView, matchWrap(8));
        LinearLayout linearLayout10 = new LinearLayout(this);
        linearLayout10.setOrientation(0);
        linearLayout10.addView(actionButton("撤销", new AnonymousClass13(this)), btnLp(0, 4));
        linearLayout10.addView(actionButton("重做", new AnonymousClass14(this)), btnLp(4, 4));
        linearLayout10.addView(actionButton("清空标记", new AnonymousClass15(this)), btnLp(4, 0));
        linearLayout.addView(linearLayout10, matchWrap(8));
        linearLayout.addView(spacedDivider(18, 12));
        TextView textView12 = new TextView(this);
        textView12.setText("保存到 Download");
        linearLayout.addView(sectionHead("导出", textView12), matchWrap(0));
        linearLayout.addView(tile("导出并保存", "拼接剩余片段 · 保存到 Download", new AnonymousClass16(this)), matchWrap(10));
        ProgressBar progressBar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
        this.progress = progressBar;
        progressBar.setMax(100);
        this.progress.setProgress(0);
        this.progress.setProgressDrawable(progressDrawable());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, dp(4));
        layoutParams3.topMargin = dp(12);
        linearLayout.addView(this.progress, layoutParams3);
        TextView textView13 = new TextView(this);
        this.progressText = textView13;
        textView13.setText("0%");
        this.progressText.setTextSize(12.0f);
        this.progressText.setTypeface(Typeface.MONOSPACE);
        this.progressText.setTextColor(ink3());
        this.progressText.setGravity(8388613);
        linearLayout.addView(this.progressText, matchWrap(6));
        TextView textView14 = new TextView(this);
        this.statusView = textView14;
        textView14.setText("准备中…");
        this.statusView.setTextSize(13.0f);
        this.statusView.setTextColor(ink2());
        this.statusView.setLineSpacing(dp(3), 1.0f);
        linearLayout.addView(this.statusView, matchWrap(8));
        linearLayout.addView(hint("只处理声音，不涉及画面。导出时音频要重编码一次（很快）；相邻片段衔接处可能有毫秒级误差。"));
        linearLayout.addView(footer("ffmpeg · 全程离线处理"), matchWrap(22));
        scrollView.addView(linearLayout);
        return scrollView;
    }

    public final void clearFile() {
        if (this.busy) {
            toast("正在处理，稍等");
            return;
        }
        releasePlayer();
        this.handler.removeCallbacks(this.ticker);
        this.previewing = false;
        this.previewStartMs = 0L;
        this.previewEndMs = 0L;
        this.srcFile = null;
        this.durationMs = 0L;
        this.deleted.clear();
        this.history.clear();
        this.lastPlayLabel = "";
        try {
            Storage.INSTANCE.clearWorkDir(this);
        } catch (Throwable unused) {
        }
        if (this.wave != null) {
            this.wave.setPeaks(new float[0]);
            this.wave.setDurationMs(0L);
            this.wave.setSelStartMs(0L);
            this.wave.setSelEndMs(0L);
            this.wave.setPlayheadMs(0L);
            this.wave.setDeleted(new ArrayList<LongRange>());
        }
        if (this.titleView != null) {
            this.titleView.setText("还没导入文件");
        }
        if (this.infoView != null) {
            this.infoView.setText("还没导入文件");
        }
        if (this.selView != null) {
            this.selView.setText("选区 —");
        }
        if (this.delView != null) {
            this.delView.setText("没有标记删除的片段");
        }
        if (this.rulerStart != null) {
            this.rulerStart.setText("0:00");
        }
        if (this.rulerMid != null) {
            this.rulerMid.setText("—");
        }
        if (this.rulerEnd != null) {
            this.rulerEnd.setText("0:00");
        }
        if (this.playBtn != null) {
            this.playBtn.setText("▶ 播放");
        }
        if (this.statusView != null) {
            this.statusView.setText("先导入一段音频（或视频，会自动抽音轨）");
        }
        if (this.fileStateView != null) {
            this.fileStateView.setText("未选择");
        }
        if (this.fileCard != null) {
            this.fileCard.setVisibility(8);
        }
        if (this.dropzone != null) {
            this.dropzone.setVisibility(0);
        }
        showProgress(false);
        setActionsEnabled(true);
    }

    private final void clearWorkFiles(File work) {
        try {
            File[] listFiles = work.listFiles();
            if (listFiles != null) {
                for (File file : listFiles) {
                    file.delete();
                }
            }
        } catch (Throwable unused) {
        }
    }

    private final void commit(List<LongRange> next) {
        this.history.record(this.deleted);
        applyDeleted(next);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0026, code lost:
    
        if (r1.equals("opus") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x004d, code lost:
    
        r6 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x002f, code lost:
    
        if (r1.equals("flac") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0038, code lost:
    
        if (r1.equals("wav") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0041, code lost:
    
        if (r1.equals("ogg") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x004a, code lost:
    
        if (r1.equals("mp3") == false) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String doExport(File src, List<LongRange> kept, long totalMs) {
        String ext = Names.INSTANCE.ext(src.getName());
        String outExt;
        switch (ext) {
            case "mp3":
            case "flac":
            case "wav":
            case "opus":
            case "ogg":
                outExt = ext;
                break;
            default:
                outExt = "m4a";
        }

        File out = new File(getCacheDir(), Names.INSTANCE.base(src.getName(), "音频") + "_剪辑." + outExt);
        if (out.exists()) out.delete();

        List<String> args;
        if (kept.size() == 1) {
            LongRange r = kept.get(0);
            args = FfmpegArgs.INSTANCE.exportOne(src.getAbsolutePath(), out.getAbsolutePath(), r.getFirst(), r.getLast(), this.durationMs, outExt);
        } else {
            args = FfmpegArgs.INSTANCE.exportConcat(src.getAbsolutePath(), out.getAbsolutePath(), kept, outExt);
        }

        try {
            String err = Ffmpeg.INSTANCE.run(this, args, totalMs * 1000L, new Function1<Float, Unit>() {
                @Override
                public Unit invoke(Float f) {
                    invoke(f.floatValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(float f) {
                    setProgress(f * 0.9f, "导出中…");
                }
            });
            if (err != null) throw new IllegalStateException(err);
            if (!out.exists() || out.length() == 0L) throw new IllegalStateException("输出文件是空的");

            setProgress(0.95f, "保存中…");
            long size = out.length();
            String saved = Output.INSTANCE.publish(this, out, out.getName(), FfmpegArgs.INSTANCE.mimeFor(outExt));
            setProgress(1.0f, "100%");
            return "✅ 已保存\n" + saved + "\n大小 " + Fmt.INSTANCE.humanSize(size);
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        } finally {
            out.delete();
        }
    }

    static final void export$lambda$30(AudioEditorActivity this$0, File src, List kept, long j) {
        String str;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(src, "$src");
        Intrinsics.checkNotNullParameter(kept, "$kept");
        try {
            str = this$0.doExport(src, kept, j);
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = th.getClass().getSimpleName();
            }
            str = "⚠️ " + message;
        }
        this$0.runOnUiThread(this$0.new AnonymousClass30(str));
    }

    static final void export$lambda$30$lambda$29(AudioEditorActivity this$0, String msg) {
        String takeLastSaved;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(msg, "$msg");
        this$0.busy = false;
        LongTask.INSTANCE.stop(this$0);
        if (this$0.uiAlive()) {
            this$0.setActionsEnabled(true);
            this$0.showProgress(false);
            TextView textView = this$0.statusView;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                textView = null;
            }
            textView.setText(msg);
            if (!msg.startsWith("✅") || (takeLastSaved = Output.INSTANCE.takeLastSaved()) == null) {
                return;
            }
            Output.INSTANCE.promptSaved(this$0, takeLastSaved);
        }
    }

    private final void importUri(Uri u) {
        if (this.busy) {
            toast("正在处理，稍等");
            return;
        }
        boolean isLongBytes = LongTask.INSTANCE.isLongBytes(sizeOf(u));
        this.busy = true;
        releasePlayer();
        setActionsEnabled(false);
        showProgress(true);
        setProgress(0.0f, "读取文件…");
        TextView textView = this.statusView;
        if (isLongBytes) {
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                textView = null;
            }
            textView.setText("准备中…（长任务，正在开启后台保护…）");
            LongTask.INSTANCE.start(this, "导入素材", new AnonymousClass18());
        } else {
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                textView = null;
            }
            textView.setText("准备中…");
        }
        new Thread(new AnonymousClass19(u)).start();
    }

    static final void importUri$lambda$16(AudioEditorActivity this$0, Uri u) {
        Pair<File, String> pair;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(u, "$u");
        try {
            pair = this$0.prepareSource(u);
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = th.getClass().getSimpleName();
            }
            pair = TuplesKt.to(null, message);
        }
        this$0.runOnUiThread(this$0.new AnonymousClass20(pair.getFirst(), pair.getSecond()));
    }

    static final void importUri$lambda$16$lambda$15(AudioEditorActivity this$0, File file, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.busy = false;
        LongTask.INSTANCE.stop(this$0);
        if (!this$0.uiAlive()) {
            Storage.INSTANCE.clearWorkDir(this$0);
            return;
        }
        TextView textView = null;
        if (file == null) {
            this$0.srcFile = null;
            Storage.INSTANCE.clearWorkDir(this$0);
            this$0.setActionsEnabled(true);
            this$0.showProgress(false);
            TextView textView2 = this$0.statusView;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                textView = textView2;
            }
            if (str == null) {
                str = "导入失败";
            }
            textView.setText("⚠️ " + str);
            TextView textView3 = this$0.fileStateView;
            if (textView3 != null) {
                textView3.setText("未选择");
            }
            LinearLayout linearLayout = this$0.dropzone;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            LinearLayout linearLayout2 = this$0.fileCard;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView4 = this$0.statusView;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            textView4 = null;
        }
        textView4.setText("就绪，拖手柄选范围");
        TextView textView5 = this$0.fileStateView;
        if (textView5 != null) {
            textView5.setText("已就绪");
        }
        LinearLayout linearLayout3 = this$0.dropzone;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(8);
        }
        LinearLayout linearLayout4 = this$0.fileCard;
        if (linearLayout4 != null) {
            linearLayout4.setVisibility(0);
        }
        this$0.showProgress(false);
        this$0.setActionsEnabled(true);
        TextView textView6 = this$0.infoView;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoView");
        } else {
            textView = textView6;
        }
        file.getName();
        String dur = Fmt.INSTANCE.dur(this$0.durationMs);
        if (this$0.deleted.isEmpty()) {
            str2 = "";
        } else {
            str2 = "\n已标记删除 " + this$0.deleted.size() + " 段";
        }
        textView.setText("时长  " + dur + str2);
        this$0.updateSelText();
        this$0.updateDelText();
    }

    private final List<LongRange> keptSegments() {
        return Timeline.kept$default(Timeline.INSTANCE, this.deleted, this.durationMs, 0L, 4, null);
    }

    private final void preparePlayer() {
        releasePlayer();
        File file = this.srcFile;
        if (file != null) {
            new Thread(new AnonymousClass26(file)).start();
        }
    }

    static final void preparePlayer$lambda$25(AudioEditorActivity activity, File f) {
        MediaPlayer mediaPlayer;
        Intrinsics.checkNotNullParameter(activity, "this$0");
        Intrinsics.checkNotNullParameter(f, "$f");
        try {
            mediaPlayer = new MediaPlayer();
            mediaPlayer.setDataSource(f.getAbsolutePath());
            mediaPlayer.prepare();
        } catch (Throwable unused) {
            mediaPlayer = null;
        }
        activity.runOnUiThread(new AnonymousClass27(mediaPlayer, activity));
    }

    static final void preparePlayer$lambda$25$lambda$24(MediaPlayer mediaPlayer, AudioEditorActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (mediaPlayer != null) {
            this$0.player = mediaPlayer;
            this$0.handler.removeCallbacks(this$0.ticker);
            this$0.handler.post(this$0.ticker);
        } else if (this$0.uiAlive()) {
            TextView textView = this$0.statusView;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                textView = null;
            }
            textView.setText("预览播放不可用，但剪辑导出不受影响");
        }
    }

    private final Pair<File, String> prepareSource(final Uri u) {
        File work = Storage.INSTANCE.workDir(this);
        clearWorkFiles(work);

        final String name = displayName(u);
        String ext = Names.INSTANCE.ext(name);
        if (ext.length() == 0) ext = "bin";
        long srcBytes = sizeOf(u);

        MediaInfo.Info info = null;
        try {
            info = MediaInfo.INSTANCE.probe(this, u);
        } catch (Throwable ignored) {
        }
        boolean maybeVideo = info != null ? info.getHasVideo() : FfmpegArgs.INSTANCE.isVideoExt(ext);
        long hintMs = info != null ? info.getDurationMs() : 0L;

        long need;
        if (hintMs > 0L) {
            need = srcBytes + (maybeVideo ? Storage.INSTANCE.aacBytes(hintMs) : 0L) + Storage.INSTANCE.pcmBytes(hintMs);
        } else {
            need = Math.max(srcBytes * 2L, srcBytes + 33554432L);
        }

        setProgress(0f, "检查空间…");
        try {
            Storage.INSTANCE.requireFree(work, need);
        } catch (IllegalStateException e) {
            String msg = e.getMessage();
            if (msg == null) msg = "空间不够";
            return TuplesKt.to(null, msg);
        }

        setProgress(0f, "复制文件…");
        File raw = new File(work, "input." + ext);
        try {
            InputStream in = getContentResolver().openInputStream(u);
            if (in == null) return TuplesKt.to(null, "读不到这个文件，可能权限没给");
            FileOutputStream out = new FileOutputStream(raw);
            try {
                ByteStreamsKt.copyTo(in, out, 8192);
            } finally {
                try { out.close(); } catch (Throwable ignored) { }
            }
            try { in.close(); } catch (Throwable ignored) { }
        } catch (Throwable t) {
            raw.delete();
            String msg = t.getMessage();
            if (msg == null) msg = t.getClass().getSimpleName();
            return TuplesKt.to(null, "复制文件失败：" + msg);
        }

        File audio;
        if (maybeVideo) {
            setProgress(0f, "抽音轨…");
            final File a = new File(work, "audio.m4a");
            String err = Ffmpeg.INSTANCE.run(this, FfmpegArgs.INSTANCE.extractCopy(raw.getAbsolutePath(), a.getAbsolutePath()), 0L, new Function1<Float, Unit>() {
                @Override
                public Unit invoke(Float f) {
                    invoke(f.floatValue());
                    return Unit.INSTANCE;
                }
                public final void invoke(float f) {
                    setProgress(f * 0.5f, "抽音轨…");
                }
            });
            if (err != null || !a.exists() || a.length() == 0L) {
                a.delete();
                err = Ffmpeg.INSTANCE.run(this, FfmpegArgs.INSTANCE.extractEncode(raw.getAbsolutePath(), a.getAbsolutePath(), "m4a"), 0L, new Function1<Float, Unit>() {
                    @Override
                    public Unit invoke(Float f) {
                        invoke(f.floatValue());
                        return Unit.INSTANCE;
                    }
                    public final void invoke(float f) {
                        setProgress(f * 0.5f, "转码音轨…");
                    }
                });
                if (err != null) {
                    raw.delete();
                    a.delete();
                    return TuplesKt.to(null, "抽音轨失败：" + err);
                }
            }
            raw.delete();
            audio = a;
        } else {
            audio = raw;
        }

        setProgress(0.5f, "分析波形…");
        final Pair<float[], Long> peaks = buildPeaks(audio, hintMs * 1000L, new Function1<Float, Unit>() {
            @Override
            public Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.INSTANCE;
            }
            public final void invoke(float f) {
                setProgress(0.5f + f * 0.45f, "分析波形…");
            }
        });
        this.durationMs = peaks.getSecond();
        if (this.durationMs <= 0L) return TuplesKt.to(null, "解不出音频内容，这个文件可能没有音轨");
        if (peaks.getFirst().length == 0) return TuplesKt.to(null, "波形为空，文件可能损坏");

        this.srcFile = audio;
        this.deleted.clear();
        this.history.clear();
        final File finalAudio = audio;
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                wave.setPeaks(peaks.getFirst());
                wave.setDurationMs(durationMs);
                wave.setSelStartMs(0L);
                wave.setSelEndMs(durationMs);
                wave.setPlayheadMs(0L);
                wave.setDeleted(new ArrayList<LongRange>());
                titleView.setText(name);
                preparePlayer();
            }
        });
        return TuplesKt.to(finalAudio, null);
    }

    static final void prepareSource$lambda$20(AudioEditorActivity this$0, Pair peaks, String name) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(peaks, "$peaks");
        Intrinsics.checkNotNullParameter(name, "$name");
        WaveView waveView = this$0.wave;
        TextView textView = null;
        if (waveView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wave");
            waveView = null;
        }
        waveView.setPeaks((float[]) peaks.getFirst());
        WaveView waveView2 = this$0.wave;
        if (waveView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wave");
            waveView2 = null;
        }
        waveView2.setDurationMs(this$0.durationMs);
        WaveView waveView3 = this$0.wave;
        if (waveView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wave");
            waveView3 = null;
        }
        waveView3.setSelStartMs(0L);
        WaveView waveView4 = this$0.wave;
        if (waveView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wave");
            waveView4 = null;
        }
        waveView4.setSelEndMs(this$0.durationMs);
        WaveView waveView5 = this$0.wave;
        if (waveView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wave");
            waveView5 = null;
        }
        waveView5.setPlayheadMs(0L);
        WaveView waveView6 = this$0.wave;
        if (waveView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wave");
            waveView6 = null;
        }
        waveView6.setDeleted(new ArrayList());
        TextView textView2 = this$0.titleView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
        } else {
            textView = textView2;
        }
        textView.setText(name);
        TextView textView3 = this$0.rulerStart;
        if (textView3 != null) {
            textView3.setText(Fmt.INSTANCE.clockShort(0L));
            this$0.rulerMid.setText(Fmt.INSTANCE.clock3(this$0.durationMs / 2));
            this$0.rulerEnd.setText(Fmt.INSTANCE.clock3(this$0.durationMs));
        }
        this$0.preparePlayer();
    }

    private final void releasePlayer() {
        try {
            MediaPlayer mediaPlayer = this.player;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
        } catch (Throwable unused) {
        }
        this.player = null;
    }

    static void setProgress$default(AudioEditorActivity audioEditorActivity, float f, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        audioEditorActivity.setProgress(f, str);
    }

    static final void setProgress$lambda$13(AudioEditorActivity this$0, int i, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ProgressBar progressBar = this$0.progress;
        TextView textView = null;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progress");
            progressBar = null;
        }
        progressBar.setProgress(i);
        TextView textView2 = this$0.progressText;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressText");
        } else {
            textView = textView2;
        }
        if (str == null) {
            str = i + "%";
        }
        textView.setText(str);
    }

    private final void showProgress(boolean visible) {
        ProgressBar progressBar = this.progress;
        TextView textView = null;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progress");
            progressBar = null;
        }
        progressBar.setVisibility(visible ? 0 : 8);
        TextView textView2 = this.progressText;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressText");
        } else {
            textView = textView2;
        }
        textView.setVisibility(visible ? 0 : 8);
    }

    private final void updateDelText() {
        if (this.durationMs > 0) {
            TextView textView = null;
            if (this.deleted.isEmpty()) {
                TextView textView2 = this.delView;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("delView");
                } else {
                    textView = textView2;
                }
                textView.setText("没有标记删除的片段");
                return;
            }
            List<LongRange> keptSegments = keptSegments();
            TextView textView3 = this.delView;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delView");
            } else {
                textView = textView3;
            }
            textView.setText("已标记删除 " + this.deleted.size() + " 段（共 " + Fmt.INSTANCE.dur(Timeline.INSTANCE.total(this.deleted)) + "）\n导出后剩 " + keptSegments.size() + " 段，共 " + Fmt.INSTANCE.dur(Timeline.INSTANCE.total(keptSegments)));
        }
    }

    public final void clearDelete() {
        if (this.deleted.isEmpty()) {
            return;
        }
        commit(CollectionsKt.emptyList());
        TextView textView = this.statusView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            textView = null;
        }
        textView.setText("删除标记已清空");
    }

    public final void export() {
        File file = this.srcFile;
        if (file == null) {
            toast("先导入一个文件");
            return;
        }
        if (this.busy) {
            toast("正在处理，稍等");
            return;
        }
        if (!Perm.INSTANCE.hasLegacyStorage(this)) {
            Perm.INSTANCE.ensureLegacyStorage(this);
            toast("需要存储权限才能保存到 Download，请点允许后重试");
            return;
        }
        List<LongRange> keptSegments = keptSegments();
        if (keptSegments.isEmpty()) {
            toast("整段都被删掉了，没东西可导出");
            return;
        }
        long j = Timeline.INSTANCE.total(keptSegments);
        boolean z = LongTask.INSTANCE.isLong(j) || keptSegments.size() > 1;
        this.busy = true;
        setActionsEnabled(false);
        showProgress(true);
        this.lastPct = -1;
        setProgress(0.0f, "准备导出…");
        TextView textView = this.statusView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            textView = null;
        }
        textView.setText(this.deleted.isEmpty() ? "导出整段…" : "拼接导出中…");
        if (z) {
            LongTask.INSTANCE.start(this, "导出音频", new AnonymousClass28());
        }
        new Thread(new AnonymousClass29(file, keptSegments, j)).start();
    }

    @Override // com.mediakit.app.BaseActivity
    protected float getButtonTextSize() {
        return 13.0f;
    }

    public final boolean isPlaying(MediaPlayer p) {
        try {
            return p.isPlaying();
        } catch (Throwable unused) {
            return false;
        }
    }

    public final void keepOnlySelection() {
        if (this.durationMs <= 0) {
            toast("先导入一个文件");
            return;
        }
        WaveView waveView = this.wave;
        TextView textView = null;
        if (waveView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wave");
            waveView = null;
        }
        long selStartMs = waveView.getSelStartMs();
        WaveView waveView2 = this.wave;
        if (waveView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wave");
            waveView2 = null;
        }
        long selEndMs = waveView2.getSelEndMs();
        if (selEndMs - selStartMs < 300) {
            toast("选区太短了");
            return;
        }
        List<LongRange> keepOnly = Timeline.INSTANCE.keepOnly(selStartMs, selEndMs, this.durationMs);
        if (Intrinsics.areEqual(keepOnly, this.deleted)) {
            TextView textView2 = this.statusView;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                textView = textView2;
            }
            textView.setText("没裁掉任何东西（选区就是全片）");
            return;
        }
        commit(keepOnly);
        TextView textView3 = this.statusView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            textView = textView3;
        }
        textView.setText(this.deleted.isEmpty() ? "没裁掉任何东西（选区就是全片）" : "已裁成选区，点导出");
    }

    public final void markDeleteSelection() {
        if (this.durationMs <= 0) {
            toast("先导入一个文件");
            return;
        }
        WaveView waveView = this.wave;
        TextView textView = null;
        if (waveView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wave");
            waveView = null;
        }
        long selStartMs = waveView.getSelStartMs();
        WaveView waveView2 = this.wave;
        if (waveView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wave");
            waveView2 = null;
        }
        long selEndMs = waveView2.getSelEndMs();
        if (selEndMs - selStartMs < 300) {
            toast("选区太短了");
            return;
        }
        addDeleted(selStartMs, selEndMs);
        boolean z = this.deleted.size() == 1 && this.deleted.get(0).getFirst() <= 0 && this.deleted.get(0).getLast() >= this.durationMs;
        TextView textView2 = this.statusView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            textView = textView2;
        }
        textView.setText(z ? "整段都标记删除了，撤销一下" : "已标记删除，可继续选下一段");
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Uri data2;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 2001 || resultCode != -1 || data == null || (data2 = data.getData()) == null) {
            return;
        }
        try {
            getContentResolver().takePersistableUriPermission(data2, 1);
        } catch (Throwable unused) {
        }
        importUri(data2);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        initTheme();
        super.onCreate(savedInstanceState);
        setContentView(buildUi());
        applySystemBars();
        Perm.INSTANCE.ensureLegacyStorage(this);
        showProgress(false);
        boolean available = Ffmpeg.INSTANCE.available(this);
        TextView textView = this.statusView;
        if (available) {
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                textView = null;
            }
            textView.setText("先导入一段音频（或视频，会自动抽音轨）");
        } else {
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                textView = null;
            }
            textView.setText("⚠️ 没找到内置 ffmpeg。可能这台设备的 CPU 架构不在支持范围内");
            setActionsEnabled(false);
        }
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra(EXTRA_URI) : null;
        if (stringExtra == null || stringExtra.length() == 0) {
            return;
        }
        Uri parse = Uri.parse(stringExtra);
        Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
        importUri(parse);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.handler.removeCallbacks(this.ticker);
        releasePlayer();
        if (this.busy) {
            return;
        }
        Storage.INSTANCE.clearWorkDir(this);
    }

    @Override // com.mediakit.app.BaseActivity
    protected View onThemeChanged() {
        int i;
        float[] fArr;
        String str;
        String str2;
        long j;
        String str3;
        String str4;
        long j2;
        TextView textView = this.statusView;
        String charSequence = textView != null ? textView.getText().toString() : "";
        TextView textView2 = this.infoView;
        String charSequence2 = textView2 != null ? textView2.getText().toString() : "";
        TextView textView3 = this.delView;
        String charSequence3 = textView3 != null ? textView3.getText().toString() : "";
        TextView textView4 = this.selView;
        String charSequence4 = textView4 != null ? textView4.getText().toString() : "";
        TextView textView5 = this.titleView;
        String charSequence5 = textView5 != null ? textView5.getText().toString() : "还没导入文件";
        TextView textView6 = this.fileStateView;
        String charSequence6 = textView6 != null ? textView6.getText().toString() : "未选择";
        Button button = this.playBtn;
        String charSequence7 = button != null ? button.getText().toString() : "▶ 播放";
        TextView textView7 = this.rulerStart;
        String charSequence8 = textView7 != null ? textView7.getText().toString() : "0:00";
        TextView textView8 = this.rulerMid;
        String charSequence9 = textView8 != null ? textView8.getText().toString() : "—";
        TextView textView9 = this.rulerEnd;
        String charSequence10 = textView9 != null ? textView9.getText().toString() : "0:00";
        ProgressBar progressBar = this.progress;
        int progress = progressBar != null ? progressBar.getProgress() : 0;
        ProgressBar progressBar2 = this.progress;
        boolean z = progressBar2 != null && progressBar2.getVisibility() == 0;
        long j3 = this.durationMs;
        WaveView waveView = this.wave;
        if (waveView != null) {
            fArr = waveView.getPeaks();
            i = progress;
        } else {
            i = progress;
            fArr = new float[0];
        }
        WaveView waveView2 = this.wave;
        if (waveView2 != null) {
            str = charSequence10;
            str2 = charSequence9;
            j = waveView2.getSelStartMs();
        } else {
            str = charSequence10;
            str2 = charSequence9;
            j = 0;
        }
        WaveView waveView3 = this.wave;
        if (waveView3 != null) {
            str3 = charSequence7;
            str4 = charSequence8;
            j2 = waveView3.getSelEndMs();
        } else {
            str3 = charSequence7;
            str4 = charSequence8;
            j2 = j3;
        }
        WaveView waveView4 = this.wave;
        long playheadMs = waveView4 != null ? waveView4.getPlayheadMs() : 0L;
        String str5 = charSequence;
        String str6 = charSequence4;
        long j4 = playheadMs;
        String str7 = charSequence6;
        ArrayList<LongRange> arrayList = this.deleted;
        boolean z2 = (this.srcFile == null || "还没导入文件".equals(charSequence5)) ? false : true;
        LinearLayout linearLayout = this.dropzone;
        boolean z3 = linearLayout != null && linearLayout.getVisibility() == 0;
        View buildUi = buildUi();
        boolean z4 = z3;
        this.wave.setDurationMs(j3);
        this.wave.setPeaks(fArr);
        this.wave.setSelStartMs(j);
        this.wave.setSelEndMs(j2);
        this.wave.setPlayheadMs(j4);
        this.wave.setDeleted(arrayList);
        this.titleView.setText(charSequence5);
        this.infoView.setText(charSequence2);
        this.delView.setText(charSequence3);
        this.selView.setText(str6);
        this.statusView.setText(str5);
        this.fileStateView.setText(str7);
        this.playBtn.setText(str3);
        this.rulerStart.setText(str4);
        this.rulerMid.setText(str2);
        this.rulerEnd.setText(str);
        int i2 = i;
        this.progress.setProgress(i2);
        this.progressText.setText(i2 + "%");
        if (z2) {
            this.dropzone.setVisibility(8);
            this.fileCard.setVisibility(0);
        } else {
            this.dropzone.setVisibility(z4 ? 0 : 8);
            this.fileCard.setVisibility(z4 ? 8 : 0);
        }
        showProgress(z);
        setActionsEnabled(!this.busy);
        return buildUi;
    }

    public final void pickFile() {
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"audio/*", "video/*"});
        try {
            startActivityForResult(intent, 2001);
        } catch (Throwable unused) {
            toast("这台设备没有可用的文件选择器");
        }
    }

    public final void previewSelection() {
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer == null) {
            toast("播放器还没准备好");
            return;
        }
        WaveView waveView = this.wave;
        WaveView waveView2 = null;
        if (waveView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wave");
            waveView = null;
        }
        long selEndMs = waveView.getSelEndMs();
        WaveView waveView3 = this.wave;
        if (waveView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wave");
            waveView3 = null;
        }
        if (selEndMs - waveView3.getSelStartMs() < 300) {
            toast("选区太短了");
            return;
        }
        try {
            WaveView waveView4 = this.wave;
            if (waveView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("wave");
                waveView4 = null;
            }
            this.previewStartMs = waveView4.getSelStartMs();
            WaveView waveView5 = this.wave;
            if (waveView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("wave");
            } else {
                waveView2 = waveView5;
            }
            this.previewEndMs = waveView2.getSelEndMs();
            mediaPlayer.seekTo((int) this.previewStartMs);
            this.previewing = true;
            mediaPlayer.start();
        } catch (Throwable unused) {
        }
    }

    public final void redoDelete() {
        List<LongRange> redo = this.history.redo(this.deleted);
        if (redo == null) {
            toast("没有可重做的");
            return;
        }
        applyDeleted(redo);
        TextView textView = this.statusView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            textView = null;
        }
        textView.setText("已重做（还可重做 " + this.history.getRedoDepth() + " 步）");
    }

    public final void seekTo(long ms) {
        try {
            MediaPlayer mediaPlayer = this.player;
            if (mediaPlayer != null) {
                mediaPlayer.seekTo((int) ms);
            }
        } catch (Throwable unused) {
        }
        this.previewing = false;
    }

    public final void setEndAtPlayhead() {
        WaveView waveView = this.wave;
        WaveView waveView2 = null;
        if (waveView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wave");
            waveView = null;
        }
        long coerceAtMost = RangesKt.coerceAtMost(waveView.getSelStartMs() + 300, this.durationMs);
        WaveView waveView3 = this.wave;
        if (waveView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wave");
            waveView3 = null;
        }
        WaveView waveView4 = this.wave;
        if (waveView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wave");
        } else {
            waveView2 = waveView4;
        }
        waveView3.setSelEndMs(RangesKt.coerceIn(waveView2.getPlayheadMs(), coerceAtMost, this.durationMs));
        updateSelText();
    }

    public final void setProgress(float p, String label) {
        int coerceIn = (int) (RangesKt.coerceIn(p, 0.0f, 1.0f) * 100.0f);
        if (label == null && coerceIn == this.lastPct) {
            return;
        }
        this.lastPct = coerceIn;
        runOnUiThread(new AnonymousClass17(coerceIn, label));
    }

    public final void setStartAtPlayhead() {
        WaveView waveView = this.wave;
        WaveView waveView2 = null;
        if (waveView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wave");
            waveView = null;
        }
        long coerceAtLeast = RangesKt.coerceAtLeast(waveView.getSelEndMs() - 300, 0L);
        WaveView waveView3 = this.wave;
        if (waveView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wave");
            waveView3 = null;
        }
        WaveView waveView4 = this.wave;
        if (waveView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wave");
        } else {
            waveView2 = waveView4;
        }
        waveView3.setSelStartMs(RangesKt.coerceIn(waveView2.getPlayheadMs(), 0L, coerceAtLeast));
        updateSelText();
    }

    public final void stopPreview() {
        this.previewing = false;
        try {
            MediaPlayer mediaPlayer = this.player;
            if (mediaPlayer != null) {
                mediaPlayer.pause();
            }
        } catch (Throwable unused) {
        }
    }

    public final void togglePlay() {
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer == null) {
            toast("播放器还没准备好");
            return;
        }
        try {
            if (isPlaying(mediaPlayer)) {
                mediaPlayer.pause();
                this.previewing = false;
            } else {
                if (this.previewing && mediaPlayer.getCurrentPosition() >= this.previewEndMs) {
                    mediaPlayer.seekTo((int) this.previewStartMs);
                }
                mediaPlayer.start();
            }
        } catch (Throwable unused) {
        }
    }

    public final void undoDelete() {
        List<LongRange> undo = this.history.undo(this.deleted);
        if (undo == null) {
            toast("没有可撤销的");
            return;
        }
        applyDeleted(undo);
        TextView textView = this.statusView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            textView = null;
        }
        textView.setText("已撤销（还可撤销 " + this.history.getUndoDepth() + " 步）");
    }

    public final void updateSelText() {
        WaveView waveView = this.wave;
        TextView textView = null;
        if (waveView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wave");
            waveView = null;
        }
        long selStartMs = waveView.getSelStartMs();
        WaveView waveView2 = this.wave;
        if (waveView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wave");
            waveView2 = null;
        }
        long selEndMs = waveView2.getSelEndMs();
        TextView textView2 = this.selView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selView");
        } else {
            textView = textView2;
        }
        if (this.durationMs <= 0) {
            textView.setText("选区 —");
            return;
        }
        String endText = selEndMs >= this.durationMs ? "末尾" : Fmt.INSTANCE.clock3(selEndMs);
        textView.setText(Fmt.INSTANCE.clock3(selStartMs) + " - " + endText);
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            long j;
            String str;
            MediaPlayer mediaPlayer = AudioEditorActivity.this.player;
            if (mediaPlayer != null) {
                try {
                    j = mediaPlayer.getCurrentPosition();
                } catch (Throwable unused) {
                    j = 0;
                }
                WaveView waveView = AudioEditorActivity.this.wave;
                Button button = null;
                if (waveView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("wave");
                    waveView = null;
                }
                waveView.setPlayheadMs(j);
                if (AudioEditorActivity.this.previewing && j >= AudioEditorActivity.this.previewEndMs) {
                    AudioEditorActivity.this.stopPreview();
                }
                if (AudioEditorActivity.this.previewing) {
                    str = "■ 试听中";
                } else {
                    str = AudioEditorActivity.this.isPlaying(mediaPlayer) ? "⏸ 暂停" : "▶ 播放";
                }
                if (!Intrinsics.areEqual(str, AudioEditorActivity.this.lastPlayLabel)) {
                    Button button2 = AudioEditorActivity.this.playBtn;
                    if (button2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("playBtn");
                    } else {
                        button = button2;
                    }
                    button.setText(str);
                    AudioEditorActivity.this.lastPlayLabel = str;
                }
                AudioEditorActivity.this.handler.postDelayed(this, 80L);
            }
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$2, reason: invalid class name */
    class AnonymousClass2 implements Function0<Unit> {
        final /* synthetic */ AudioEditorActivity val$self;

        AnonymousClass2(AudioEditorActivity audioEditorActivity) {
            this.val$self = audioEditorActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.val$self.pickFile();
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        final /* synthetic */ AudioEditorActivity val$self;

        AnonymousClass3(AudioEditorActivity audioEditorActivity) {
            this.val$self = audioEditorActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.val$self.clearFile();
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$4, reason: invalid class name */
    class AnonymousClass4 implements Function0<Unit> {
        final /* synthetic */ AudioEditorActivity val$self;

        AnonymousClass4(AudioEditorActivity audioEditorActivity) {
            this.val$self = audioEditorActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.val$self.updateSelText();
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$5, reason: invalid class name */
    class AnonymousClass5 implements Function1<Long, Unit> {
        final /* synthetic */ AudioEditorActivity val$self;

        AnonymousClass5(AudioEditorActivity audioEditorActivity) {
            this.val$self = audioEditorActivity;
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(Long l) {
            this.val$self.seekTo(l.longValue());
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$6, reason: invalid class name */
    class AnonymousClass6 implements Function0<Unit> {
        final /* synthetic */ AudioEditorActivity val$self;

        AnonymousClass6(AudioEditorActivity audioEditorActivity) {
            this.val$self = audioEditorActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.val$self.togglePlay();
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$7, reason: invalid class name */
    class AnonymousClass7 implements Function0<Unit> {
        final /* synthetic */ AudioEditorActivity val$self;

        AnonymousClass7(AudioEditorActivity audioEditorActivity) {
            this.val$self = audioEditorActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.val$self.previewSelection();
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$8, reason: invalid class name */
    class AnonymousClass8 implements Function0<Unit> {
        final /* synthetic */ AudioEditorActivity val$self;

        AnonymousClass8(AudioEditorActivity audioEditorActivity) {
            this.val$self = audioEditorActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.val$self.stopPreview();
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$9, reason: invalid class name */
    class AnonymousClass9 implements Function0<Unit> {
        final /* synthetic */ AudioEditorActivity val$self;

        AnonymousClass9(AudioEditorActivity audioEditorActivity) {
            this.val$self = audioEditorActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.val$self.setStartAtPlayhead();
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$10, reason: invalid class name */
    class AnonymousClass10 implements Function0<Unit> {
        final /* synthetic */ AudioEditorActivity val$self;

        AnonymousClass10(AudioEditorActivity audioEditorActivity) {
            this.val$self = audioEditorActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.val$self.setEndAtPlayhead();
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$11, reason: invalid class name */
    class AnonymousClass11 implements Function0<Unit> {
        final /* synthetic */ AudioEditorActivity val$self;

        AnonymousClass11(AudioEditorActivity audioEditorActivity) {
            this.val$self = audioEditorActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.val$self.markDeleteSelection();
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$12, reason: invalid class name */
    class AnonymousClass12 implements Function0<Unit> {
        final /* synthetic */ AudioEditorActivity val$self;

        AnonymousClass12(AudioEditorActivity audioEditorActivity) {
            this.val$self = audioEditorActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.val$self.keepOnlySelection();
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$13, reason: invalid class name */
    class AnonymousClass13 implements Function0<Unit> {
        final /* synthetic */ AudioEditorActivity val$self;

        AnonymousClass13(AudioEditorActivity audioEditorActivity) {
            this.val$self = audioEditorActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.val$self.undoDelete();
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$14, reason: invalid class name */
    class AnonymousClass14 implements Function0<Unit> {
        final /* synthetic */ AudioEditorActivity val$self;

        AnonymousClass14(AudioEditorActivity audioEditorActivity) {
            this.val$self = audioEditorActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.val$self.redoDelete();
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$15, reason: invalid class name */
    class AnonymousClass15 implements Function0<Unit> {
        final /* synthetic */ AudioEditorActivity val$self;

        AnonymousClass15(AudioEditorActivity audioEditorActivity) {
            this.val$self = audioEditorActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.val$self.clearDelete();
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$16, reason: invalid class name */
    class AnonymousClass16 implements Function0<Unit> {
        final /* synthetic */ AudioEditorActivity val$self;

        AnonymousClass16(AudioEditorActivity audioEditorActivity) {
            this.val$self = audioEditorActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.val$self.export();
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$17, reason: invalid class name */
    class AnonymousClass17 implements Runnable {
        final /* synthetic */ int val$iCoerceIn;
        final /* synthetic */ String val$label;

        AnonymousClass17(int i, String str) {
            this.val$iCoerceIn = i;
            this.val$label = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AudioEditorActivity.setProgress$lambda$13(AudioEditorActivity.this, this.val$iCoerceIn, this.val$label);
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$18, reason: invalid class name */
    class AnonymousClass18 implements Function2<Boolean, String, Unit> {
        AnonymousClass18() {
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(Boolean bool, String str) {
            invoke(bool.booleanValue(), str);
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z, String str) {
            if (AudioEditorActivity.this.uiAlive()) {
                TextView textView = AudioEditorActivity.this.statusView;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    textView = null;
                }
                textView.setText("准备中…".concat(z ? "（长任务，后台保护已开启，切后台也不会中断）" : "（⚠️ 后台保护没能开启，请保持本页在前台）"));
            }
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$19, reason: invalid class name */
    class AnonymousClass19 implements Runnable {
        final /* synthetic */ Uri val$u;

        AnonymousClass19(Uri uri) {
            this.val$u = uri;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AudioEditorActivity.importUri$lambda$16(AudioEditorActivity.this, this.val$u);
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$20, reason: invalid class name */
    class AnonymousClass20 implements Runnable {
        final /* synthetic */ File val$first;
        final /* synthetic */ String val$second;

        AnonymousClass20(File file, String str) {
            this.val$first = file;
            this.val$second = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AudioEditorActivity.importUri$lambda$16$lambda$15(AudioEditorActivity.this, this.val$first, this.val$second);
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$21, reason: invalid class name */
    class AnonymousClass21 implements Function1<Float, Unit> {
        AnonymousClass21() {
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(Float f) {
            invoke(f.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f) {
            AudioEditorActivity.this.setProgress(f * 0.5f, "抽音轨…");
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$22, reason: invalid class name */
    class AnonymousClass22 implements Function1<Float, Unit> {
        AnonymousClass22() {
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(Float f) {
            invoke(f.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f) {
            AudioEditorActivity.this.setProgress(f * 0.5f, "转码音轨…");
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$23, reason: invalid class name */
    class AnonymousClass23 implements Function1<Float, Unit> {
        AnonymousClass23() {
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(Float f) {
            invoke(f.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f) {
            AudioEditorActivity.this.setProgress((f * 0.45f) + 0.5f, "分析波形…");
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$24, reason: invalid class name */
    class AnonymousClass24 implements Runnable {
        final /* synthetic */ Pair val$pairBuildPeaks;
        final /* synthetic */ String val$strDisplayName;

        AnonymousClass24(Pair pair, String str) {
            this.val$pairBuildPeaks = pair;
            this.val$strDisplayName = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AudioEditorActivity.prepareSource$lambda$20(AudioEditorActivity.this, this.val$pairBuildPeaks, this.val$strDisplayName);
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$25, reason: invalid class name */
    class AnonymousClass25 implements Function1<Float, Unit> {
        final /* synthetic */ Function1 val$onProgress;

        AnonymousClass25(Function1 function1) {
            this.val$onProgress = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(Float f) {
            invoke(f.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f) {
            this.val$onProgress.invoke(Float.valueOf(f));
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$26, reason: invalid class name */
    class AnonymousClass26 implements Runnable {
        final /* synthetic */ File val$file;

        AnonymousClass26(File file) {
            this.val$file = file;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AudioEditorActivity.preparePlayer$lambda$25(AudioEditorActivity.this, this.val$file);
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$27, reason: invalid class name */
    static class AnonymousClass27 implements Runnable {
        final /* synthetic */ MediaPlayer val$mediaPlayer;
        final /* synthetic */ AudioEditorActivity val$this$0;

        AnonymousClass27(MediaPlayer mediaPlayer, AudioEditorActivity audioEditorActivity) {
            this.val$mediaPlayer = mediaPlayer;
            this.val$this$0 = audioEditorActivity;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AudioEditorActivity.preparePlayer$lambda$25$lambda$24(this.val$mediaPlayer, this.val$this$0);
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$28, reason: invalid class name */
    class AnonymousClass28 implements Function2<Boolean, String, Unit> {
        AnonymousClass28() {
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(Boolean bool, String str) {
            invoke(bool.booleanValue(), str);
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z, String str) {
            if (z || !AudioEditorActivity.this.uiAlive()) {
                return;
            }
            TextView textView = AudioEditorActivity.this.statusView;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                textView = null;
            }
            textView.setText("拼接导出中…（⚠️ 后台保护没能开启，请保持本页在前台）");
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$29, reason: invalid class name */
    class AnonymousClass29 implements Runnable {
        final /* synthetic */ File val$file;
        final /* synthetic */ long val$j;
        final /* synthetic */ List val$listKeptSegments;

        AnonymousClass29(File file, List list, long j) {
            this.val$file = file;
            this.val$listKeptSegments = list;
            this.val$j = j;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AudioEditorActivity.export$lambda$30(AudioEditorActivity.this, this.val$file, this.val$listKeptSegments, this.val$j);
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$30, reason: invalid class name */
    class AnonymousClass30 implements Runnable {
        final /* synthetic */ String val$strDoExport;

        AnonymousClass30(String str) {
            this.val$strDoExport = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AudioEditorActivity.export$lambda$30$lambda$29(AudioEditorActivity.this, this.val$strDoExport);
        }
    }

    /* renamed from: com.mediakit.app.AudioEditorActivity$31, reason: invalid class name */
    class AnonymousClass31 implements Function1<Float, Unit> {
        AnonymousClass31() {
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(Float f) {
            invoke(f.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f) {
            AudioEditorActivity.this.setProgress(f * 0.9f, "导出中…");
        }
    }
}
