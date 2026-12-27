record MediaFile(String name) implements AutoCloseable {
    MediaFile {
        System.out.println("Open " + name);
    }

    public void close() {
        System.out.println("Close " + name);
        if (name.startsWith("old")) {
            throw new IllegalStateException(name + " is stuck");
        }
    }
}

public class OfflinePlayer {
    static void watch(String video, String subtitles, int minutes) {
        try (var v = new MediaFile(video); var s = new MediaFile(subtitles)) {
            if (minutes == 0) {
                throw new IllegalStateException("empty video");
            }
            System.out.println("Playing " + v.name());
        } catch (IllegalStateException e) {
            System.out.println("Problem: " + e.getMessage());
            for (Throwable t : e.getSuppressed()) {
                System.out.println("Also: " + t.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        watch("heat.mp4", "old.srt", 0);
    }
}
