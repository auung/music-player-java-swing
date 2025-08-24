package main.java.page;

import main.java.Utils;
import main.java.model.Album;
import main.java.model.Favorites;
import main.java.model.Playlist;
import main.java.model.Track;
import main.java.page.observer.*;

import java.util.List;
import java.util.stream.IntStream;

public class PlayerState {
    private static volatile PlayerState instance;
    private final PlayerStateObserver playerStateObserver;
    private final ProgressObserver progressObserver;
    private final TrackObserver trackObserver;
    private final PlaybackObserver playbackObserver;
    private final RefreshObserver refreshObserver;

    private Album album;
    private Playlist playlist;
    private Favorites favorites;
    private List<Track> trackList;
    private int[] idxOrder;
    private int currentTrackIdx;
    private Track currentTrack;

    private boolean repeatOne = false;
    private boolean shuffle = false;

    private int maxDuration = 0;
    private int currentDuration;
    private boolean isPlaying = false;
    private boolean isMuted = false;
    private int volume = 20;
    private int prevVol;

    private PlayerState() {
        playerStateObserver = PlayerStateObserver.getInstance();
        progressObserver = ProgressObserver.getInstance();
        trackObserver = TrackObserver.getInstance();
        playbackObserver = PlaybackObserver.getInstance();
        refreshObserver = RefreshObserver.getInstance();
    }

    public int getCurrentTrackIdx() {
        return currentTrackIdx;
    }

    public void setCurrentTrackIdx(int currentTrackIdx) {
        this.currentTrackIdx = currentTrackIdx;
        this.currentTrack = trackList.get(idxOrder[currentTrackIdx]);
        trackObserver.notify(this);
    }

    public Track getCurrentTrack() {
        return currentTrack;
    }

    public void toggleVolume() {
        if (volume == 0) {
            volume = Integer.valueOf(prevVol);
        } else {
            prevVol = Integer.valueOf(volume);
            volume = 0;
        }
        playerStateObserver.notify(this);
    }

    public void logout() {
        instance = new PlayerState();
        playerStateObserver.notify(PlayerState.getInstance());
    }

    public int getMaxDuration() {
        return maxDuration;
    }

    public void setMaxDuration(int maxDuration) {
        this.maxDuration = maxDuration;
        progressObserver.notify(this);
    }

    public int getCurrentDuration() {
        return currentDuration;
    }

    public void setCurrentDuration(int currentDuration) {
        this.currentDuration = currentDuration;
        progressObserver.notify(this);
    }

    public boolean isPlaying() {
        return isPlaying;
    }

    public void setPlaying(boolean playing) {
        isPlaying = playing;
        playerStateObserver.notify(this);
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
        playerStateObserver.notify(this);
    }

    public boolean isFirstTrack() {
        return currentTrackIdx == 0;
    }

    public boolean isLastTrack() {
        return currentTrackIdx == trackList.size() - 1;
    }

    public void playAlbum(List<Track> trackList, boolean isPlaying, Album album) {
        this.trackList = trackList;
        this.currentTrackIdx = 0;
        this.idxOrder = IntStream.rangeClosed(0, trackList.size() - 1).toArray();
        this.currentTrack = trackList.get(idxOrder[currentTrackIdx]);
        this.isPlaying = isPlaying;
        this.album = album;
        trackObserver.notify(this);
    }

    public void playAlbum(List<Track> trackList, boolean isPlaying, Album album, int id) {
        this.trackList = trackList;
        this.currentTrackIdx = id;
        this.idxOrder = IntStream.rangeClosed(0, trackList.size() - 1).toArray();
        this.currentTrack = trackList.get(idxOrder[currentTrackIdx]);
        this.isPlaying = isPlaying;
        this.album = album;
        this.playlist = null;
        trackObserver.notify(this);
    }

    public void playAlbumShuffle(List<Track> trackList, boolean isPlaying, Album album) {
        this.trackList = trackList;
        this.currentTrackIdx = 0;
        this.idxOrder = IntStream.rangeClosed(0, trackList.size() - 1).toArray();
        Utils.shuffleArray(idxOrder);
        this.currentTrack = trackList.get(idxOrder[currentTrackIdx]);
        this.isPlaying = isPlaying;
        this.album = album;
        this.shuffle = true;
        this.playlist = null;
        trackObserver.notify(this);
        playbackObserver.notify(this);
    }

    public void playPlaylist(List<Track> trackList, boolean isPlaying, Playlist playlist) {
        this.trackList = trackList;
        this.currentTrackIdx = 0;
        this.idxOrder = IntStream.rangeClosed(0, trackList.size() - 1).toArray();
        this.currentTrack = trackList.get(idxOrder[currentTrackIdx]);
        this.isPlaying = isPlaying;
        this.playlist = playlist;
        this.album = null;
        trackObserver.notify(this);
    }

    public void playPlaylist(List<Track> trackList, boolean isPlaying, Playlist playlist, int id) {
        this.trackList = trackList;
        this.currentTrackIdx = id;
        this.idxOrder = IntStream.rangeClosed(0, trackList.size() - 1).toArray();
        this.currentTrack = trackList.get(idxOrder[currentTrackIdx]);
        this.isPlaying = isPlaying;
        this.playlist = playlist;
        this.album = null;
        trackObserver.notify(this);
    }

    public void playPlaylistShuffle(List<Track> trackList, boolean isPlaying, Playlist playlist) {
        this.trackList = trackList;
        this.currentTrackIdx = 0;
        this.idxOrder = IntStream.rangeClosed(0, trackList.size() - 1).toArray();
        Utils.shuffleArray(idxOrder);
        this.currentTrack = trackList.get(idxOrder[currentTrackIdx]);
        this.isPlaying = isPlaying;
        this.playlist = playlist;
        this.shuffle = true;
        this.album = null;
        trackObserver.notify(this);
        playbackObserver.notify(this);
    }

    public void playFavorites(List<Track> trackList, boolean isPlaying, Favorites favorites) {
        this.trackList = trackList;
        this.currentTrackIdx = 0;
        this.idxOrder = IntStream.rangeClosed(0, trackList.size() - 1).toArray();
        this.currentTrack = trackList.get(idxOrder[currentTrackIdx]);
        this.isPlaying = isPlaying;
        this.favorites = favorites;
        this.album = null;
        trackObserver.notify(this);
    }

    public void playFavoritesShuffle(List<Track> trackList, boolean isPlaying, Favorites favorites) {
        this.trackList = trackList;
        this.currentTrackIdx = 0;
        this.idxOrder = IntStream.rangeClosed(0, trackList.size() - 1).toArray();
        Utils.shuffleArray(idxOrder);
        this.currentTrack = trackList.get(idxOrder[currentTrackIdx]);
        this.isPlaying = isPlaying;
        this.favorites = favorites;
        this.shuffle = true;
        this.album = null;
        trackObserver.notify(this);
        playbackObserver.notify(this);
    }

    public List<Track> getTrackList() {
        return trackList;
    }

    public Album getAlbum() {
        return album;
    }

    public void setAlbum(Album album) {
        this.album = album;
    }

    public boolean isMuted() {
        return isMuted;
    }

    public void setMuted(boolean isMuted) {
        this.isMuted = isMuted;
        playerStateObserver.notify(this);
    }

    public boolean isRepeatOne() {
        return repeatOne;
    }

    public void setRepeatOne(boolean repeatOne) {
        this.repeatOne = repeatOne;
        playbackObserver.notify(this);
    }

    public boolean isShuffle() {
        return shuffle;
    }

    public void setShuffle(boolean shuffle) {
        this.shuffle = shuffle;
        if (shuffle) {
            Utils.shuffleArray(this.idxOrder);
        } else {
            this.idxOrder = IntStream.rangeClosed(0, trackList.size() - 1).toArray();
        }
        playbackObserver.notify(this);
    }

    public static PlayerState getInstance() {
        PlayerState result = instance;
        if (result != null) {
            return result;
        }

        synchronized(PlayerState.class) {
            if (instance == null) {
                instance = new PlayerState();
            }
            return instance;
        }
    }

    public Playlist getPlaylist() {
        return playlist;
    }

    public void setPlaylist(Playlist playlist) {
        this.playlist = playlist;
        playerStateObserver.notify(this);
    }

    public void refresh() {
        refreshObserver.notify(this);
    }

    public Favorites getFavorites() {
        return favorites;
    }

    public void setFavorites(Favorites favorites) {
        this.favorites = favorites;
        trackObserver.notify(this);
    }
}
