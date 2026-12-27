class NetworkException extends Exception {
    NetworkException(String message) {
        super(message);
    }
}

class SlowException extends NetworkException {
    SlowException(String message) {
        super(message);
    }
}

public class Downloader {
    static void fetch(String episode, int speed) throws NetworkException {
        if (speed == 0) {
            throw new NetworkException("no network");
        }
        if (speed < 5) {
            throw new SlowException(speed + " Mbps");
        }
        System.out.println("Saved " + episode);
    }

    static void download(String episode, String speed) {
        try {
            fetch(episode, Integer.parseInt(speed));
        } catch (SlowException e) {
            System.out.println("Too slow: " + e.getMessage());
        } catch (NetworkException | NumberFormatException e) {
            System.out.println("Failed: " + e.getMessage());
        } finally {
            System.out.println("Connection closed");
        }
    }

    public static void main(String[] args) {
        download("Episode 1", "50");
        download("Episode 2", "2");
        download("Episode 3", "0");
        download("Episode 4", "fast");
    }
}
