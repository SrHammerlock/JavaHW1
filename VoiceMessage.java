package hw1;

import java.util.ArrayList;
import java.util.Date;

public class VoiceMessage extends Message {
    private int durationinSecs;
    private String audioFormat;
    public enum AudioFormat {
        MP3, WAV, OGG, FLAC;
    }
    public VoiceMessage(String sender, String content, Date sendDate,int id, int durationinSecs, String audioFormat) throws AudioException {super(sender, content, sendDate,id);
        setDurationinSecs(durationinSecs);
        setAudioFormat(audioFormat);

    }
    public int getDurationinSecs(){
        return durationinSecs;
    }
    public void setDurationinSecs(int durationinSecs){
        if(durationinSecs<0){
            throw new IllegalArgumentException("No audio to save!");
        }
        this.durationinSecs = durationinSecs;
    }
    public String getAudioFormat(){
        return audioFormat;
    }

    public void setAudioFormat(String audioFormat) throws AudioException {
        try {
            AudioFormat.valueOf(audioFormat.toUpperCase());
            this.audioFormat = audioFormat.toUpperCase();
        }
        catch (IllegalArgumentException e){
            throw new AudioException("Unsupported audio format: "+ audioFormat);
        }
    }
    @Override
    public String toString() {
        return super.toString() + "\nFormat: " + audioFormat + "\nDuration: " + durationinSecs;
    }

    public String generatePreview(){
        return "[Audio] "+sender+"| "+"Format: " +audioFormat +"| "+"Duration(seconds): "+durationinSecs;
    }

}
