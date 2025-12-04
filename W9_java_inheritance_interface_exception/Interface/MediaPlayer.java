interface Playable {
    void play();
    void stop();
}

class MusicPlayer implements Playable {
    String songName;

    MusicPlayer(String songName) {
        this.songName = songName;
    }

    @Override
    public void play() {
        System.out.println("Playing music: " + songName);
    }

    @Override
    public void stop() {
        System.out.println("Stopped music: " + songName);
    }
}

class VideoPlayer implements Playable {
    String videoName;

    VideoPlayer(String videoName) {
        this.videoName = videoName;
    }

    @Override
    public void play() {
        System.out.println("Playing video: " + videoName);
    }

    @Override
    public void stop() {
        System.out.println("Stopped video: " + videoName);
    }
}

public class MediaPlayer {
    public static void main(String[] args) {
        Playable music = new MusicPlayer("Bohemian Rhapsody");
        Playable video = new VideoPlayer("Inception Trailer");

        music.play();
        music.stop();
        video.play();
        video.stop();
    }
}