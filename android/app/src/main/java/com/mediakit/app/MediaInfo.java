package com.mediakit.app;

import android.content.Context;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import java.util.Locale;

/** 媒体信息探测。先用 MediaMetadataRetriever（宽容），拿不到再用 MediaExtractor 兜底。 */
public final class MediaInfo {
    public static final MediaInfo INSTANCE = new MediaInfo();

    private MediaInfo() {
    }

    public static final class Info {
        private final long durationMs;
        private final int width;
        private final int height;
        private final boolean hasAudio;
        private final boolean hasVideo;

        public Info(long durationMs, int width, int height, boolean hasAudio, boolean hasVideo) {
            this.durationMs = durationMs;
            this.width = width;
            this.height = height;
            this.hasAudio = hasAudio;
            this.hasVideo = hasVideo;
        }

        public final long getDurationMs() { return this.durationMs; }
        public final int getWidth() { return this.width; }
        public final int getHeight() { return this.height; }
        public final boolean getHasAudio() { return this.hasAudio; }
        public final boolean getHasVideo() { return this.hasVideo; }
        public final String getDurationText() {
            if (this.durationMs <= 0) return "未知";
            long s = this.durationMs / 1000;
            return String.format(Locale.US, "%d:%02d", s / 60, s % 60);
        }
    }

    public final Info probe(Context ctx, Uri uri) {
        long duration = 0L;
        int w = 0;
        int h = 0;
        boolean hasAudio = false;
        boolean hasVideo = false;

        MediaMetadataRetriever r = new MediaMetadataRetriever();
        try {
            r.setDataSource(ctx, uri);
            String d = r.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION);
            if (d != null) { try { duration = Long.parseLong(d); } catch (NumberFormatException ignored) { duration = 0L; } }
            String ws = r.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_WIDTH);
            if (ws != null) { try { w = Integer.parseInt(ws); } catch (NumberFormatException ignored) { w = 0; } }
            String hs = r.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_HEIGHT);
            if (hs != null) { try { h = Integer.parseInt(hs); } catch (NumberFormatException ignored) { h = 0; } }
            boolean hasVideoMeta = "yes".equals(r.extractMetadata(MediaMetadataRetriever.METADATA_KEY_HAS_VIDEO));
            boolean hasAudioMeta = "yes".equals(r.extractMetadata(MediaMetadataRetriever.METADATA_KEY_HAS_AUDIO));
            hasVideo = hasVideoMeta || w > 0;
            hasAudio = hasAudioMeta;
        } catch (Throwable ignored) {
        } finally {
            try { r.release(); } catch (Throwable ignored) { }
        }

        if ((!hasAudio && !hasVideo) || duration <= 0) {
            MediaExtractor ex = new MediaExtractor();
            try {
                ex.setDataSource(ctx, uri, null);
                int trackCount = ex.getTrackCount();
                for (int i = 0; i < trackCount; i++) {
                    MediaFormat f = ex.getTrackFormat(i);
                    String m = f.getString(MediaFormat.KEY_MIME);
                    if (m == null) m = "";
                    if (m.startsWith("audio/")) {
                        hasAudio = true;
                    } else if (m.startsWith("video/")) {
                        hasVideo = true;
                        if (w == 0 && f.containsKey(MediaFormat.KEY_WIDTH)) w = f.getInteger(MediaFormat.KEY_WIDTH);
                        if (h == 0 && f.containsKey(MediaFormat.KEY_HEIGHT)) h = f.getInteger(MediaFormat.KEY_HEIGHT);
                    }
                    if (duration <= 0 && f.containsKey(MediaFormat.KEY_DURATION)) {
                        long d2 = f.getLong(MediaFormat.KEY_DURATION) / 1000;
                        if (d2 > duration) duration = d2;
                    }
                }
            } catch (Throwable ignored) {
            } finally {
                try { ex.release(); } catch (Throwable ignored) { }
            }
        }

        return new Info(duration, w, h, hasAudio, hasVideo);
    }
}
