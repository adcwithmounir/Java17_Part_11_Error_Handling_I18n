class VideoNotFoundException extends Exception {
    VideoNotFoundException(String message) {
        super(message);
    }
}

public class StreamPlayer {
    static void load(String title) throws VideoNotFoundException {
        if (title.isEmpty()) {
            throw new IllegalArgumentException("Empty title");
        }
        if (!title.equals("Dune")) {
            throw new VideoNotFoundException(title + " is missing");
        }
        System.out.println("Playing " + title);
    }

    static void play(String title) {
        try {
            load(title);
        } catch (VideoNotFoundException e) {
            System.out.println("Sorry, " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        play("Dune");
        play("Heat");
        play("");
    }
}
