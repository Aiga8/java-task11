package ru.netology;

public class Radio {
    
    private static final int MIN_STATION = 0;
    private int stationCount;
    private int currentStation;

    private static final int MIN_VOLUME = 0;
    private static final int MAX_VOLUME = 100;
    private int currentVolume;

    public Radio() {
        this.stationCount = 10;
    }

    public Radio(int stationCount) {
        if (stationCount <= 0) {
            this.stationCount = 10;
        } else {
            this.stationCount = stationCount;
        }
    }

    public int getCurrentStation() {
        return currentStation;
    }

    public void setCurrentStation(int newStation) {
        if (newStation > stationCount - 1) {
            return;
        }

        if (newStation < MIN_STATION) {
            return;
        }

        currentStation = newStation;
    }

    public void next() {
        if (currentStation < stationCount - 1) {
            currentStation = currentStation + 1;
        } else {
            currentStation = MIN_STATION;
        }
    }

    public void prev() {
        if (currentStation <= MIN_STATION) {
            currentStation = stationCount - 1;
        }
        else {
            currentStation = currentStation - 1;
        }
    }

    public int getCurrentVolume() {
        return currentVolume;
    }

    public void setCurrentVolume(int newVolume) {
        if (newVolume > MAX_VOLUME) {
            return;
        }

        if (newVolume < MIN_VOLUME) {
            return;
        }

        currentVolume = newVolume;
    }

    public void increaseVolume() {
        if (currentVolume < MAX_VOLUME) {
          currentVolume = currentVolume + 1;
        }
        else {
            currentVolume = MAX_VOLUME;
        }
    }

    public void decreaseVolume() {
        if (currentVolume > MIN_VOLUME) {
          currentVolume = currentVolume - 1;
        }
        else {
            currentVolume = MIN_VOLUME;
        }
    }
}
