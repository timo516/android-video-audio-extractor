package com.mediakit.app;

import android.content.ClipData;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import com.mediakit.app.MediaInfo;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001KB\u0007¢\u0006\u0004\bI\u0010JJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002J(\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011H\u0002J\u0012\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\u0012\u0010\u0017\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014J\u001c\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000eH\u0002J\b\u0010\u001c\u001a\u00020\u0004H\u0002J\b\u0010\u001d\u001a\u00020\u0004H\u0002J\"\u0010\"\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010\u0002H\u0014J/\u0010'\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u000e\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0#2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0010\u0010*\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u000eH\u0002J\u0010\u0010,\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\bH\u0002J\u0010\u0010.\u001a\u00020-2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0010\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020\u000eH\u0002R\u0016\u00102\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010<\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010B\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010D\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010;R\u0016\u0010E\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u00105R\u0016\u0010F\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010;R\u0018\u0010G\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010H"}, d2 = {"Lcom/mediakit/app/MainActivity;", "Lcom/mediakit/app/BaseActivity;", "Landroid/content/Intent;", "intent", "", "handleSendIntent", "Landroid/view/View;", "buildUi", "", "visible", "showProgress", "Landroid/net/Uri;", "u", "loadInfo", "", WorkService.EXTRA_TITLE, "longTask", "Lkotlin/Function0;", "block", "runTask", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onNewIntent", "", "p", "label", "setProgress", "pickFile", "openEditor", "", "requestCode", "resultCode", "data", "onActivityResult", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "fmt", "extractAudio", "precise", "clip", "Ljava/io/File;", "copyToCache", "hintText", "Landroid/widget/EditText;", "timeInput", "busy", "Z", "endInput", "Landroid/widget/EditText;", "Lcom/mediakit/app/MediaInfo$Info;", "info", "Lcom/mediakit/app/MediaInfo$Info;", "Landroid/widget/TextView;", "infoView", "Landroid/widget/TextView;", "lastPct", "I", "", "lastSuccessAt", "J", "Landroid/widget/ProgressBar;", "progress", "Landroid/widget/ProgressBar;", "progressText", "startInput", "statusView", "uri", "Landroid/net/Uri;", "<init>", "()V", "Companion"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class MainActivity extends BaseActivity {
    private static final long COOLDOWN_MS = 5000;
    private static final int REQ_PICK = 1001;
    private boolean busy;
    private LinearLayout dropzone;
    private EditText endInput;
    private TextView engineBadge;
    private LinearLayout fileCard;
    private TextView fileNameView;
    private TextView fileStateView;
    private MediaInfo.Info info;
    private TextView infoView;
    private int lastPct = -1;
    private long lastSuccessAt;
    private ProgressBar progress;
    private TextView progressText;
    private EditText startInput;
    private TextView statusView;
    private Uri uri;

    private void addTile(LinearLayout linearLayout, View view, View view2, int i) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.rightMargin = dp(4);
        layoutParams.topMargin = dp(i);
        linearLayout.addView(view, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.leftMargin = dp(4);
        layoutParams2.topMargin = dp(i);
        linearLayout.addView(view2, layoutParams2);
    }

    private final View buildUi() {
        ScrollView scrollView = new ScrollView(this);
        scrollView.setBackgroundColor(paper());
        scrollView.setFillViewport(true);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        int dp = dp(20);
        linearLayout.setPadding(dp, dp(16), dp, dp(28));
        linearLayout.addView(topBar("本地音频提取与剪辑"), matchWrap(0));
        SpannableString spannableString = new SpannableString("把一段长录音，剪成你要的那一段。");
        spannableString.setSpan(new ForegroundColorSpan(accent()), 12, 15, 33);
        TextView textView = new TextView(this);
        textView.setText(spannableString);
        textView.setTextSize(32.0f);
        textView.setTypeface(serifBold());
        textView.setTextColor(ink());
        textView.setLineSpacing(dp(4), 1.0f);
        textView.setIncludeFontPadding(false);
        linearLayout.addView(textView, matchWrap(22));
        TextView textView2 = new TextView(this);
        textView2.setText("选文件、拖出区间、挑格式，三步在原机上完成。不上传，不联网，音轨不会离开这台设备。");
        textView2.setTextSize(14.0f);
        textView2.setTextColor(ink2());
        textView2.setLineSpacing(dp(5), 1.0f);
        linearLayout.addView(textView2, matchWrap(10));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        TextView badge = badge("引擎就绪", true);
        this.engineBadge = badge;
        linearLayout2.addView(badge);
        TextView badge2 = badge("m4a / mp3 / wav / flac", false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = dp(8);
        linearLayout2.addView(badge2, layoutParams);
        linearLayout.addView(linearLayout2, matchWrap(14));
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.addView(badge("视频也能提音轨", false));
        linearLayout.addView(linearLayout3, matchWrap(8));
        linearLayout.addView(spacedDivider(20, 12));
        TextView textView3 = new TextView(this);
        this.fileStateView = textView3;
        textView3.setText("未选择");
        linearLayout.addView(sectionHead("当前文件", this.fileStateView), matchWrap(0));
        LinearLayout linearLayout4 = new LinearLayout(this);
        this.dropzone = linearLayout4;
        linearLayout4.setOrientation(1);
        this.dropzone.setGravity(1);
        this.dropzone.setBackground(cardBg(true));
        this.dropzone.setPadding(dp(20), dp(26), dp(20), dp(26));
        ImageView imageView = new ImageView(this);
        imageView.setImageResource(R.drawable.ic_upload);
        imageView.setColorFilter(ink3());
        this.dropzone.addView(imageView, new LinearLayout.LayoutParams(dp(28), dp(28)));
        TextView textView4 = new TextView(this);
        textView4.setText("选一个音频或视频文件");
        textView4.setTextSize(16.0f);
        textView4.setTypeface(Typeface.create("sans-serif", 1));
        textView4.setTextColor(ink());
        textView4.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = dp(10);
        this.dropzone.addView(textView4, layoutParams2);
        TextView textView5 = new TextView(this);
        textView5.setText("最大 512 MB；视频会自动只取音轨，不处理画面。");
        textView5.setTextSize(12.0f);
        textView5.setTextColor(ink3());
        textView5.setGravity(17);
        textView5.setLineSpacing(dp(3), 1.0f);
        this.dropzone.addView(textView5, matchWrap(6));
        Button pickButton = pickButton("选择文件", new AnonymousClass1(this));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, dp(44));
        layoutParams3.topMargin = dp(14);
        layoutParams3.gravity = 1;
        this.dropzone.addView(pickButton, layoutParams3);
        linearLayout.addView(this.dropzone, matchWrap(10));
        LinearLayout linearLayout5 = new LinearLayout(this);
        this.fileCard = linearLayout5;
        linearLayout5.setOrientation(1);
        this.fileCard.setBackground(cardBg(false));
        this.fileCard.setPadding(dp(16), dp(14), dp(16), dp(14));
        this.fileCard.setVisibility(8);
        LinearLayout linearLayout6 = new LinearLayout(this);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(48);
        TextView textView6 = new TextView(this);
        this.fileNameView = textView6;
        textView6.setText("—");
        this.fileNameView.setTextSize(16.0f);
        this.fileNameView.setTypeface(Typeface.create("sans-serif", 1));
        this.fileNameView.setTextColor(ink());
        linearLayout6.addView(this.fileNameView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        ImageView imageView2 = new ImageView(this);
        imageView2.setImageResource(R.drawable.ic_close);
        imageView2.setColorFilter(ink3());
        imageView2.setPadding(dp(10), dp(4), dp(4), dp(10));
        imageView2.setBackgroundColor(0);
        imageView2.setOnClickListener(new AnonymousClass2(this));
        linearLayout6.addView(imageView2, new LinearLayout.LayoutParams(dp(34), dp(34)));
        this.fileCard.addView(linearLayout6);
        TextView textView7 = new TextView(this);
        textView7.setText("还没选文件");
        textView7.setTextSize(13.0f);
        textView7.setTextColor(ink2());
        textView7.setLineSpacing(dp(3), 1.0f);
        textView7.setPadding(0, dp(4), 0, 0);
        this.infoView = textView7;
        this.fileCard.addView(textView7, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(this.fileCard, matchWrap(10));
        linearLayout.addView(spacedDivider(20, 14));
        linearLayout.addView(sectionHead("音频剪辑器", null), matchWrap(0));
        linearLayout.addView(tile("打开剪辑器", "选段 · 裁剪 · 拼接 · 波形编辑", new AnonymousClass3(this)), matchWrap(10));
        linearLayout.addView(hint("剪辑器里可以再选文件：视频会自动抽出音轨后再剪，纯音频直接导入。只处理声音，不动画面。"));
        linearLayout.addView(spacedDivider(20, 14));
        TextView textView8 = new TextView(this);
        textView8.setText("原音轨不动");
        linearLayout.addView(sectionHead("提取音频", textView8), matchWrap(0));
        LinearLayout linearLayout7 = new LinearLayout(this);
        linearLayout7.setOrientation(1);
        LinearLayout linearLayout8 = new LinearLayout(this);
        linearLayout8.setOrientation(0);
        addTile(linearLayout8, tile("M4A", "保持原音质 · 推荐", new AnonymousClass4(this)), tile("MP3", "192 kbps · 通用", new AnonymousClass5(this)), 0);
        linearLayout7.addView(linearLayout8, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout9 = new LinearLayout(this);
        linearLayout9.setOrientation(0);
        addTile(linearLayout9, tile("WAV", "无损 · 体积大", new AnonymousClass6(this)), tile("FLAC", "无损压缩 · 省空间", new AnonymousClass7(this)), 10);
        linearLayout7.addView(linearLayout9, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(linearLayout7, matchWrap(10));
        linearLayout.addView(hint("m4a 会把视频里的 AAC 音轨原样搬出来，几秒完成、音质零损失。源音轨不是 AAC 时自动转码。"));
        linearLayout.addView(spacedDivider(20, 14));
        TextView textView9 = new TextView(this);
        textView9.setText("可输入 0:30 或 30");
        linearLayout.addView(sectionHead("剪辑片段", textView9), matchWrap(0));
        LinearLayout linearLayout10 = new LinearLayout(this);
        linearLayout10.setOrientation(0);
        LinearLayout linearLayout11 = new LinearLayout(this);
        linearLayout11.setOrientation(1);
        linearLayout11.addView(fieldLabel("起点"));
        EditText timeInput = timeInput("0:00.000");
        this.startInput = timeInput;
        linearLayout11.addView(timeInput, new LinearLayout.LayoutParams(-1, dp(48)));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams4.rightMargin = dp(5);
        linearLayout10.addView(linearLayout11, layoutParams4);
        LinearLayout linearLayout12 = new LinearLayout(this);
        linearLayout12.setOrientation(1);
        linearLayout12.addView(fieldLabel("终点"));
        EditText timeInput2 = timeInput("文件末尾");
        this.endInput = timeInput2;
        linearLayout12.addView(timeInput2, new LinearLayout.LayoutParams(-1, dp(48)));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams5.leftMargin = dp(5);
        linearLayout10.addView(linearLayout12, layoutParams5);
        linearLayout.addView(linearLayout10, matchWrap(8));
        LinearLayout linearLayout13 = new LinearLayout(this);
        linearLayout13.setOrientation(0);
        Button softButton = softButton("快速剪 · 无损", new AnonymousClass8(this));
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, dp(44), 1.0f);
        layoutParams6.rightMargin = dp(4);
        linearLayout13.addView(softButton, layoutParams6);
        Button actionButton = actionButton("精确剪 · 重编码", new AnonymousClass9(this));
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(0, dp(44), 1.0f);
        layoutParams7.leftMargin = dp(4);
        linearLayout13.addView(actionButton, layoutParams7);
        linearLayout.addView(linearLayout13, matchWrap(10));
        linearLayout.addView(hint("快速剪直接搬数据，几秒完成，但起点会落在最近的关键帧上（可能差零点几秒）。要严丝合缝用精确剪。"));
        linearLayout.addView(spacedDivider(20, 14));
        ProgressBar progressBar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
        progressBar.setMax(100);
        progressBar.setProgress(0);
        progressBar.setProgressDrawable(progressDrawable());
        this.progress = progressBar;
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, dp(4));
        layoutParams8.topMargin = dp(8);
        linearLayout.addView(progressBar, layoutParams8);
        TextView textView10 = new TextView(this);
        textView10.setText("0%");
        textView10.setTextSize(12.0f);
        textView10.setTypeface(Typeface.MONOSPACE);
        textView10.setTextColor(ink3());
        textView10.setGravity(8388613);
        this.progressText = textView10;
        linearLayout.addView(textView10, matchWrap(6));
        TextView textView11 = new TextView(this);
        textView11.setText("准备中…");
        textView11.setTextSize(13.0f);
        textView11.setTextColor(ink2());
        textView11.setLineSpacing(dp(3), 1.0f);
        this.statusView = textView11;
        linearLayout.addView(textView11, matchWrap(8));
        linearLayout.addView(hint("结果直接保存到 手机存储/Download。保存完会弹一个「查看」按钮，点了直接跳到文件管理器的 Download 目录。全程不联网、不上传。"), matchWrap(12));
        linearLayout.addView(footer("ffmpeg · 全程离线处理"), matchWrap(22));
        scrollView.addView(linearLayout);
        return scrollView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFile() {
        this.uri = null;
        this.info = null;
        TextView textView = this.fileNameView;
        if (textView != null) {
            textView.setText("—");
        }
        TextView textView2 = this.infoView;
        if (textView2 != null) {
            textView2.setText("还没选文件");
        }
        TextView textView3 = this.fileStateView;
        if (textView3 != null) {
            textView3.setText("未选择");
        }
        LinearLayout linearLayout = this.fileCard;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.dropzone;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        TextView textView4 = this.statusView;
        if (textView4 != null) {
            textView4.setText("就绪：选一个文件，即可提取音频或剪辑片段。全程本地处理，不联网。");
        }
    }

    static final void copyToCache$lambda$21(MainActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setProgress(0.0f, "准备文件…");
    }

    private final void handleSendIntent(Intent intent) {
        ClipData.Item itemAt;
        if (intent == null || !Intrinsics.areEqual(intent.getAction(), "android.intent.action.SEND")) {
            return;
        }
        Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.STREAM");
        if (uri == null) {
            ClipData clipData = intent.getClipData();
            uri = null;
            if (clipData != null) {
                if (clipData.getItemCount() <= 0) {
                    clipData = null;
                }
                if (clipData != null && (itemAt = clipData.getItemAt(0)) != null) {
                    uri = itemAt.getUri();
                }
            }
            if (uri == null) {
                return;
            }
        }
        this.uri = uri;
        loadInfo(uri);
    }

    private final void loadInfo(Uri u) {
        TextView textView = this.statusView;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            textView = null;
        }
        textView.setText("读取文件信息…");
        TextView textView3 = this.infoView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoView");
        } else {
            textView2 = textView3;
        }
        textView2.setText("…");
        TextView textView4 = this.fileNameView;
        if (textView4 != null) {
            textView4.setText(displayName(u));
        }
        new Thread(new AnonymousClass11(u)).start();
    }

    static final void loadInfo$lambda$15(MainActivity this$0, Uri u) {
        MediaInfo.Info info;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(u, "$u");
        try {
            info = MediaInfo.INSTANCE.probe(this$0, u);
        } catch (Throwable unused) {
            info = null;
        }
        this$0.runOnUiThread(this$0.new AnonymousClass12(info, this$0.displayName(u)));
    }

    static final void loadInfo$lambda$15$lambda$14(MainActivity this$0, MediaInfo.Info info, String name) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(name, "$name");
        if (this$0.uiAlive()) {
            this$0.info = info;
            TextView textView = this$0.fileNameView;
            if (textView != null) {
                textView.setText(name);
            }
            TextView textView2 = this$0.fileStateView;
            if (textView2 != null) {
                textView2.setText("已选择");
            }
            LinearLayout linearLayout = this$0.dropzone;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            LinearLayout linearLayout2 = this$0.fileCard;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            TextView textView3 = null;
            if (info == null) {
                TextView textView4 = this$0.infoView;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("infoView");
                    textView4 = null;
                }
                textView4.setText("文件：" + name + "\n读不出信息，但仍可以试着处理（ffmpeg 更宽容）");
                TextView textView5 = this$0.statusView;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                } else {
                    textView3 = textView5;
                }
                textView3.setText("已选择文件");
                return;
            }
            StringBuilder sb = new StringBuilder("时长  ");
            sb.append(info.getDurationText());
            if (info.getWidth() > 0) {
                sb.append("   画面  ");
                sb.append(info.getWidth());
                sb.append('x');
                sb.append(info.getHeight());
            }
            sb.append("\n轨道  ");
            if (info.getHasVideo()) {
                sb.append("视频 ");
            }
            sb.append(info.getHasAudio() ? "音频" : "没有音频（抽不了音轨）");
            TextView textView6 = this$0.infoView;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("infoView");
                textView6 = null;
            }
            textView6.setText(sb.toString());
            TextView textView7 = this$0.statusView;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                textView3 = textView7;
            }
            textView3.setText("已选择文件");
        }
    }

    private final void runTask(String title, boolean longTask, Function0<String> block) {
        if (this.busy) {
            toast("正在处理，稍等");
            return;
        }
        if (!Perm.INSTANCE.hasLegacyStorage(this)) {
            Perm.INSTANCE.ensureLegacyStorage(this);
            toast("需要存储权限才能保存到 Download，请点允许后重试");
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.lastSuccessAt;
        if (j != 0) {
            long j2 = elapsedRealtime - j;
            if (j2 < COOLDOWN_MS) {
                toast("刚保存过，" + (((COOLDOWN_MS - j2) / 1000) + 1) + " 秒后再试");
                return;
            }
        }
        this.busy = true;
        setActionsEnabled(false);
        this.lastPct = -1;
        showProgress(true);
        setProgress(0.0f, "准备中…");
        TextView textView = this.statusView;
        if (longTask) {
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                textView = null;
            }
            textView.setText(title + "（长任务，正在开启后台保护…）");
            LongTask.INSTANCE.start(this, title, new AnonymousClass13(title));
        } else {
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                textView = null;
            }
            textView.setText(title);
        }
        new Thread(new AnonymousClass14(block)).start();
    }

    static void runTask$default(MainActivity mainActivity, String str, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        mainActivity.runTask(str, z, function0);
    }

    static final void runTask$lambda$17(Function0 block, MainActivity this$0) {
        String str;
        Intrinsics.checkNotNullParameter(block, "$block");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            str = (String) block.invoke();
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = th.getClass().getSimpleName();
            }
            str = "⚠️ " + message;
        }
        this$0.runOnUiThread(this$0.new AnonymousClass15(str));
    }

    static final void runTask$lambda$17$lambda$16(MainActivity this$0, String msg) {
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
            if (msg.startsWith("✅")) {
                this$0.lastSuccessAt = SystemClock.elapsedRealtime();
                String takeLastSaved = Output.INSTANCE.takeLastSaved();
                if (takeLastSaved != null) {
                    Output.INSTANCE.promptSaved(this$0, takeLastSaved);
                }
            }
        }
    }

    static void setProgress$default(MainActivity mainActivity, float f, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        mainActivity.setProgress(f, str);
    }

    static final void setProgress$lambda$11(MainActivity this$0, int i, String str) {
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

    public final void clip(boolean precise) {
        Uri uri = this.uri;
        if (uri == null) {
            toast("先选一个文件");
            return;
        }
        EditText editText = this.startInput;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startInput");
            editText = null;
        }
        String charSequence = StringsKt.trim((CharSequence) editText.getText().toString()).toString();
        EditText editText2 = this.endInput;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endInput");
            editText2 = null;
        }
        String charSequence2 = StringsKt.trim((CharSequence) editText2.getText().toString()).toString();
        Double valueOf = charSequence.length() == 0 ? Double.valueOf(0.0d) : Fmt.INSTANCE.parseTime(charSequence);
        if (valueOf == null) {
            toast("起点格式不对，写成 0:30 或 90");
            return;
        }
        Double parseTime = charSequence2.length() == 0 ? null : Fmt.INSTANCE.parseTime(charSequence2);
        if (charSequence2.length() > 0 && parseTime == null) {
            toast("终点格式不对，写成 1:10 或 70");
            return;
        }
        if (parseTime != null && parseTime.doubleValue() <= valueOf.doubleValue()) {
            toast("终点必须大于起点");
            return;
        }
        String str = precise ? "精确剪辑中（要重编码，慢）…" : "剪辑中…";
        boolean z = true;
        if (!precise) {
            LongTask longTask = LongTask.INSTANCE;
            MediaInfo.Info info = this.info;
            if (!longTask.isLong(info != null ? info.getDurationMs() : 0L)) {
                z = false;
            }
        }
        runTask(str, z, new AnonymousClass17(uri, precise, parseTime, valueOf));
    }

    public final File copyToCache(Uri u) {
        try {
            String ext = Names.INSTANCE.ext(Names.sanitize$default(Names.INSTANCE, displayName(u), 0, 2, null));
            if (ext.length() == 0) {
                ext = "mp4";
            }
            File file = new File(getCacheDir(), "input_pending." + ext);
            if (file.exists()) {
                file.delete();
            }
            Storage.INSTANCE.requireFree(getCacheDir(), sizeOf(u));
            runOnUiThread(new AnonymousClass18(this));
            InputStream openInputStream = getContentResolver().openInputStream(u);
            if (openInputStream == null) {
                throw new IllegalStateException("读不到这个文件，可能权限没给");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[16384];
                while (true) {
                    int read = openInputStream.read(bArr);
                    if (read > 0) {
                        fileOutputStream.write(bArr, 0, read);
                    } else {
                        try {
                            break;
                        } catch (Throwable unused) {
                        }
                    }
                }
                fileOutputStream.close();
                try {
                    openInputStream.close();
                } catch (Throwable unused2) {
                }
                return file;
            } finally {
            }
        } catch (IOException e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            throw new IllegalStateException(message, e);
        }
    }

    public final void extractAudio(String fmt) {
        Uri uri = this.uri;
        if (uri == null) {
            toast("先选一个文件");
            return;
        }
        LongTask longTask = LongTask.INSTANCE;
        MediaInfo.Info info = this.info;
        runTask("提取音频中…", longTask.isLong(info != null ? info.getDurationMs() : 0L), new AnonymousClass16(uri, fmt));
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Uri data2;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != REQ_PICK || resultCode != -1 || data == null || (data2 = data.getData()) == null) {
            return;
        }
        try {
            getContentResolver().takePersistableUriPermission(data2, 1);
        } catch (Throwable unused) {
        }
        this.uri = data2;
        loadInfo(data2);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        initTheme();
        super.onCreate(savedInstanceState);
        setContentView(buildUi());
        applySystemBars();
        Perm.INSTANCE.ensureLegacyStorage(this);
        showProgress(false);
        TextView textView = this.statusView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            textView = null;
        }
        textView.setText(Ffmpeg.INSTANCE.available(this) ? "就绪：选一个文件，即可提取音频或剪辑片段。全程本地处理，不联网。" : "⚠️ 未找到内置 ffmpeg 引擎");
        TextView textView2 = this.engineBadge;
        if (textView2 != null) {
            textView2.setText(Ffmpeg.INSTANCE.available(this) ? "引擎就绪" : "引擎不可用");
        }
        handleSendIntent(getIntent());
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleSendIntent(intent);
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        boolean z;
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 2001) {
            Integer firstOrNull = ArraysKt.firstOrNull(grantResults);
            if (firstOrNull != null && firstOrNull.intValue() == 0) {
                toast("已授权，可以再点一次了");
                return;
            }
            try {
                z = shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE");
            } catch (Throwable unused) {
                z = false;
            }
            if (z) {
                toast("没给存储权限的话，结果存不到 Download");
            } else {
                toast("存储权限被永久拒绝，需要去设置里手动打开");
                openAppSettings();
            }
        }
    }

    @Override // com.mediakit.app.BaseActivity
    protected View onThemeChanged() {
        TextView textView = this.statusView;
        String charSequence = textView != null ? textView.getText().toString() : "";
        TextView textView2 = this.infoView;
        String charSequence2 = textView2 != null ? textView2.getText().toString() : "";
        TextView textView3 = this.fileNameView;
        String charSequence3 = textView3 != null ? textView3.getText().toString() : "—";
        TextView textView4 = this.fileStateView;
        String charSequence4 = textView4 != null ? textView4.getText().toString() : "未选择";
        ProgressBar progressBar = this.progress;
        int progress = progressBar != null ? progressBar.getProgress() : 0;
        ProgressBar progressBar2 = this.progress;
        boolean z = progressBar2 != null && progressBar2.getVisibility() == 0;
        boolean z2 = this.uri != null;
        View buildUi = buildUi();
        TextView textView5 = this.engineBadge;
        if (textView5 != null) {
            textView5.setText(Ffmpeg.INSTANCE.available(this) ? "引擎就绪" : "引擎不可用");
        }
        if (z2) {
            this.dropzone.setVisibility(8);
            this.fileCard.setVisibility(0);
        }
        this.fileNameView.setText(charSequence3);
        this.fileStateView.setText(charSequence4);
        this.infoView.setText(charSequence2);
        this.statusView.setText(charSequence);
        this.progress.setProgress(progress);
        this.progressText.setText(progress + "%");
        showProgress(z);
        setActionsEnabled(this.busy ^ true);
        return buildUi;
    }

    public final void openEditor() {
        Intent intent = new Intent(this, (Class<?>) AudioEditorActivity.class);
        Uri uri = this.uri;
        if (uri != null) {
            try {
                getContentResolver().takePersistableUriPermission(uri, 1);
            } catch (Throwable unused) {
            }
            intent.putExtra(AudioEditorActivity.EXTRA_URI, uri.toString());
            intent.addFlags(1);
        }
        try {
            startActivity(intent);
        } catch (Throwable th) {
            toast("打不开剪辑器：" + th.getMessage());
        }
    }

    public final void pickFile() {
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"video/*", "audio/*"});
        try {
            startActivityForResult(intent, REQ_PICK);
        } catch (Throwable unused) {
            toast("这台设备没有可用的文件选择器");
        }
    }

    public final void setProgress(float p, String label) {
        int coerceIn = (int) (RangesKt.coerceIn(p, 0.0f, 1.0f) * 100.0f);
        if (label == null && coerceIn == this.lastPct) {
            return;
        }
        this.lastPct = coerceIn;
        runOnUiThread(new AnonymousClass10(coerceIn, label));
    }

    /* renamed from: com.mediakit.app.MainActivity$1, reason: invalid class name */
    class AnonymousClass1 implements Function0<Unit> {
        final /* synthetic */ MainActivity val$self;

        AnonymousClass1(MainActivity mainActivity) {
            this.val$self = mainActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.val$self.pickFile();
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.mediakit.app.MainActivity$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        final /* synthetic */ MainActivity val$self;

        AnonymousClass2(MainActivity mainActivity) {
            this.val$self = mainActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.val$self.clearFile();
        }
    }

    /* renamed from: com.mediakit.app.MainActivity$3, reason: invalid class name */
    class AnonymousClass3 implements Function0<Unit> {
        final /* synthetic */ MainActivity val$self;

        AnonymousClass3(MainActivity mainActivity) {
            this.val$self = mainActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.val$self.openEditor();
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.mediakit.app.MainActivity$4, reason: invalid class name */
    class AnonymousClass4 implements Function0<Unit> {
        final /* synthetic */ MainActivity val$self;

        AnonymousClass4(MainActivity mainActivity) {
            this.val$self = mainActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.val$self.extractAudio("m4a");
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.mediakit.app.MainActivity$5, reason: invalid class name */
    class AnonymousClass5 implements Function0<Unit> {
        final /* synthetic */ MainActivity val$self;

        AnonymousClass5(MainActivity mainActivity) {
            this.val$self = mainActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.val$self.extractAudio("mp3");
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.mediakit.app.MainActivity$6, reason: invalid class name */
    class AnonymousClass6 implements Function0<Unit> {
        final /* synthetic */ MainActivity val$self;

        AnonymousClass6(MainActivity mainActivity) {
            this.val$self = mainActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.val$self.extractAudio("wav");
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.mediakit.app.MainActivity$7, reason: invalid class name */
    class AnonymousClass7 implements Function0<Unit> {
        final /* synthetic */ MainActivity val$self;

        AnonymousClass7(MainActivity mainActivity) {
            this.val$self = mainActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.val$self.extractAudio("flac");
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.mediakit.app.MainActivity$8, reason: invalid class name */
    class AnonymousClass8 implements Function0<Unit> {
        final /* synthetic */ MainActivity val$self;

        AnonymousClass8(MainActivity mainActivity) {
            this.val$self = mainActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.val$self.clip(false);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.mediakit.app.MainActivity$9, reason: invalid class name */
    class AnonymousClass9 implements Function0<Unit> {
        final /* synthetic */ MainActivity val$self;

        AnonymousClass9(MainActivity mainActivity) {
            this.val$self = mainActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.val$self.clip(true);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.mediakit.app.MainActivity$10, reason: invalid class name */
    class AnonymousClass10 implements Runnable {
        final /* synthetic */ int val$iCoerceIn;
        final /* synthetic */ String val$label;

        AnonymousClass10(int i, String str) {
            this.val$iCoerceIn = i;
            this.val$label = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MainActivity.setProgress$lambda$11(MainActivity.this, this.val$iCoerceIn, this.val$label);
        }
    }

    /* renamed from: com.mediakit.app.MainActivity$11, reason: invalid class name */
    class AnonymousClass11 implements Runnable {
        final /* synthetic */ Uri val$u;

        AnonymousClass11(Uri uri) {
            this.val$u = uri;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MainActivity.loadInfo$lambda$15(MainActivity.this, this.val$u);
        }
    }

    /* renamed from: com.mediakit.app.MainActivity$12, reason: invalid class name */
    class AnonymousClass12 implements Runnable {
        final /* synthetic */ MediaInfo.Info val$infoProbe;
        final /* synthetic */ String val$strDisplayName;

        AnonymousClass12(MediaInfo.Info info, String str) {
            this.val$infoProbe = info;
            this.val$strDisplayName = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MainActivity.loadInfo$lambda$15$lambda$14(MainActivity.this, this.val$infoProbe, this.val$strDisplayName);
        }
    }

    /* renamed from: com.mediakit.app.MainActivity$13, reason: invalid class name */
    class AnonymousClass13 implements Function2<Boolean, String, Unit> {
        final /* synthetic */ String val$title;

        AnonymousClass13(String str) {
            this.val$title = str;
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(Boolean bool, String str) {
            invoke(bool.booleanValue(), str);
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z, String str) {
            String str2;
            if (MainActivity.this.uiAlive()) {
                TextView textView = MainActivity.this.statusView;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    textView = null;
                }
                String str3 = this.val$title;
                if (z) {
                    str2 = str3 + "（长任务，后台保护已开启，切后台也不会中断）";
                } else {
                    str2 = str3 + "（⚠️ 后台保护没能开启，请保持本页在前台）";
                }
                textView.setText(str2);
            }
        }
    }

    /* renamed from: com.mediakit.app.MainActivity$14, reason: invalid class name */
    class AnonymousClass14 implements Runnable {
        final /* synthetic */ Function0 val$block;

        AnonymousClass14(Function0 function0) {
            this.val$block = function0;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MainActivity.runTask$lambda$17(this.val$block, MainActivity.this);
        }
    }

    /* renamed from: com.mediakit.app.MainActivity$15, reason: invalid class name */
    class AnonymousClass15 implements Runnable {
        final /* synthetic */ String val$str;

        AnonymousClass15(String str) {
            this.val$str = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MainActivity.runTask$lambda$17$lambda$16(MainActivity.this, this.val$str);
        }
    }

    /* renamed from: com.mediakit.app.MainActivity$16, reason: invalid class name */
    class AnonymousClass16 implements Function0<String> {
        final /* synthetic */ String val$fmt;
        final /* synthetic */ Uri val$uri;

        AnonymousClass16(Uri uri, String str) {
            this.val$uri = uri;
            this.val$fmt = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String run;
            String displayName = MainActivity.this.displayName(this.val$uri);
            File copyToCache = MainActivity.this.copyToCache(this.val$uri);
            String base$default = Names.base$default(Names.INSTANCE, displayName, null, 2, null);
            File file = new File(MainActivity.this.getCacheDir(), base$default + "." + this.val$fmt);
            try {
                if (file.exists()) {
                    file.delete();
                }
                MediaInfo.Info info = MainActivity.this.info;
                long durationMs = (info != null ? info.getDurationMs() : 0L) * 1000;
                if (Intrinsics.areEqual(this.val$fmt, "m4a")) {
                    Ffmpeg ffmpeg = Ffmpeg.INSTANCE;
                    MainActivity mainActivity = MainActivity.this;
                    FfmpegArgs ffmpegArgs = FfmpegArgs.INSTANCE;
                    String absolutePath = copyToCache.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    String absolutePath2 = file.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                    run = ffmpeg.run(mainActivity, ffmpegArgs.extractCopy(absolutePath, absolutePath2), durationMs, new AnonymousClass1(MainActivity.this));
                } else {
                    Ffmpeg ffmpeg2 = Ffmpeg.INSTANCE;
                    MainActivity mainActivity2 = MainActivity.this;
                    FfmpegArgs ffmpegArgs2 = FfmpegArgs.INSTANCE;
                    String absolutePath3 = copyToCache.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
                    String absolutePath4 = file.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath4, "getAbsolutePath(...)");
                    run = ffmpeg2.run(mainActivity2, ffmpegArgs2.extractEncode(absolutePath3, absolutePath4, this.val$fmt), durationMs, new AnonymousClass2(MainActivity.this));
                }
                if (run != null && Intrinsics.areEqual(this.val$fmt, "m4a")) {
                    MainActivity.this.setProgress(0.0f, "源音轨不是 AAC，转码中…");
                    Ffmpeg ffmpeg3 = Ffmpeg.INSTANCE;
                    MainActivity mainActivity3 = MainActivity.this;
                    FfmpegArgs ffmpegArgs3 = FfmpegArgs.INSTANCE;
                    String absolutePath5 = copyToCache.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath5, "getAbsolutePath(...)");
                    String absolutePath6 = file.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath6, "getAbsolutePath(...)");
                    run = ffmpeg3.run(mainActivity3, ffmpegArgs3.extractEncode(absolutePath5, absolutePath6, "m4a"), durationMs, new AnonymousClass3(MainActivity.this));
                }
                if (run != null) {
                    throw new IllegalStateException(run);
                }
                if (!file.exists() || file.length() == 0) {
                    throw new IllegalStateException("输出文件是空的");
                }
                MainActivity.this.setProgress(1.0f, "100%");
                long length = file.length();
                StringBuilder sb = new StringBuilder("✅ 已保存\n");
                sb.append(Output.INSTANCE.publish(MainActivity.this, file, base$default + "." + this.val$fmt, FfmpegArgs.INSTANCE.mimeFor(this.val$fmt)));
                sb.append("\n大小 ");
                sb.append(Fmt.INSTANCE.humanSize(length));
                String sb2 = sb.toString();
                copyToCache.delete();
                file.delete();
                return sb2;
            } catch (Throwable th) {
                copyToCache.delete();
                file.delete();
                if (th instanceof RuntimeException) {
                    throw ((RuntimeException) th);
                }
                if (th instanceof Error) {
                    throw ((Error) th);
                }
                throw new IllegalStateException(th.getMessage(), th);
            }
        }

        /* renamed from: com.mediakit.app.MainActivity$16$1, reason: invalid class name */
        class AnonymousClass1 implements Function1<Float, Unit> {
            final /* synthetic */ MainActivity val$mainActivity2;

            AnonymousClass1(MainActivity mainActivity) {
                this.val$mainActivity2 = mainActivity;
            }

            @Override // kotlin.jvm.functions.Function1
            public Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f) {
                MainActivity.setProgress$default(this.val$mainActivity2, f, null, 2, null);
            }
        }

        /* renamed from: com.mediakit.app.MainActivity$16$2, reason: invalid class name */
        class AnonymousClass2 implements Function1<Float, Unit> {
            final /* synthetic */ MainActivity val$mainActivity4;

            AnonymousClass2(MainActivity mainActivity) {
                this.val$mainActivity4 = mainActivity;
            }

            @Override // kotlin.jvm.functions.Function1
            public Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f) {
                MainActivity.setProgress$default(this.val$mainActivity4, f, null, 2, null);
            }
        }

        /* renamed from: com.mediakit.app.MainActivity$16$3, reason: invalid class name */
        class AnonymousClass3 implements Function1<Float, Unit> {
            final /* synthetic */ MainActivity val$mainActivity6;

            AnonymousClass3(MainActivity mainActivity) {
                this.val$mainActivity6 = mainActivity;
            }

            @Override // kotlin.jvm.functions.Function1
            public Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f) {
                MainActivity.setProgress$default(this.val$mainActivity6, f, null, 2, null);
            }
        }
    }

    /* renamed from: com.mediakit.app.MainActivity$17, reason: invalid class name */
    class AnonymousClass17 implements Function0<String> {
        final /* synthetic */ Double val$dValueOf;
        final /* synthetic */ boolean val$precise;
        final /* synthetic */ Double val$time;
        final /* synthetic */ Uri val$uri;

        AnonymousClass17(Uri uri, boolean z, Double d, Double d2) {
            this.val$uri = uri;
            this.val$precise = z;
            this.val$time = d;
            this.val$dValueOf = d2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Double valueOf;
            String displayName = MainActivity.this.displayName(this.val$uri);
            File copyToCache = MainActivity.this.copyToCache(this.val$uri);
            String clipContainer = FfmpegArgs.INSTANCE.clipContainer(displayName, this.val$precise);
            File file = new File(MainActivity.this.getCacheDir(), Names.base$default(Names.INSTANCE, displayName, null, 2, null) + " 片段." + clipContainer);
            try {
                if (file.exists()) {
                    file.delete();
                }
                double durationMs = (MainActivity.this.info != null ? MainActivity.this.info.getDurationMs() : 0L) / 1000.0d;
                Double d = this.val$time;
                if (d != null) {
                    valueOf = Double.valueOf(d.doubleValue() - this.val$dValueOf.doubleValue());
                } else {
                    valueOf = durationMs > this.val$dValueOf.doubleValue() ? Double.valueOf(durationMs - this.val$dValueOf.doubleValue()) : null;
                }
                double doubleValue = valueOf != null ? valueOf.doubleValue() : 0.0d;
                Ffmpeg ffmpeg = Ffmpeg.INSTANCE;
                MainActivity mainActivity = MainActivity.this;
                FfmpegArgs ffmpegArgs = FfmpegArgs.INSTANCE;
                String absolutePath = copyToCache.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                String absolutePath2 = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                String run = ffmpeg.run(mainActivity, ffmpegArgs.clip(absolutePath, absolutePath2, this.val$dValueOf.doubleValue(), valueOf, this.val$precise), (long) (doubleValue * 1000000.0d), new AnonymousClass1(MainActivity.this));
                if (run != null) {
                    if (!this.val$precise) {
                        run = run + "\n\n（这个文件不太适合直接剪切，试试「精确剪」）";
                    }
                    throw new IllegalStateException(run);
                }
                if (!file.exists() || file.length() == 0) {
                    throw new IllegalStateException("输出文件是空的");
                }
                MainActivity.this.setProgress(1.0f, "100%");
                long length = file.length();
                Output output = Output.INSTANCE;
                MainActivity mainActivity2 = MainActivity.this;
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                String str = "✅ 已保存\n" + output.publish(mainActivity2, file, name, FfmpegArgs.INSTANCE.mimeFor(clipContainer)) + "\n大小 " + Fmt.INSTANCE.humanSize(length);
                copyToCache.delete();
                file.delete();
                return str;
            } catch (Throwable th) {
                copyToCache.delete();
                file.delete();
                if (th instanceof RuntimeException) {
                    throw ((RuntimeException) th);
                }
                if (th instanceof Error) {
                    throw ((Error) th);
                }
                throw new IllegalStateException(th.getMessage(), th);
            }
        }

        /* renamed from: com.mediakit.app.MainActivity$17$1, reason: invalid class name */
        class AnonymousClass1 implements Function1<Float, Unit> {
            final /* synthetic */ MainActivity val$mainActivity2;

            AnonymousClass1(MainActivity mainActivity) {
                this.val$mainActivity2 = mainActivity;
            }

            @Override // kotlin.jvm.functions.Function1
            public Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f) {
                MainActivity.setProgress$default(this.val$mainActivity2, f, null, 2, null);
            }
        }
    }

    /* renamed from: com.mediakit.app.MainActivity$18, reason: invalid class name */
    class AnonymousClass18 implements Runnable {
        final /* synthetic */ MainActivity val$self;

        AnonymousClass18(MainActivity mainActivity) {
            this.val$self = mainActivity;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.val$self.setProgress(0.0f, "准备文件…");
        }
    }
}
