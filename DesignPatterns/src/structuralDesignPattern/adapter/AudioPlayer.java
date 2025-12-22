package structuralDesignPattern.adapter;

public class AudioPlayer implements MediaPlayer{

    @Override
    public void play(String audio, String fileName) {
        if(audio.equalsIgnoreCase("mp3")){
            System.out.println("Playing MP3 file " + fileName);
        } else if (audio.equalsIgnoreCase("vlc") || audio.equalsIgnoreCase("mp4")) {
            MediaAdapter adapter = new MediaAdapter(audio);
            adapter.play(audio, fileName);
        }
        else {
            System.out.println("Invalid media type: " + audio);
        }
    }
}
