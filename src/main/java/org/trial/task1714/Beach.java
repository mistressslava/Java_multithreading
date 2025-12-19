package org.trial.task1714;

public class Beach implements Comparable<Beach>{
    private String name;
    private float distance;
    private int quality;

    @Override
    public int compareTo(Beach o) {
        int tMarks = 0;
        int oMarks = 0;

        if (this.distance < o.distance) {
            ++tMarks;
        } else if (this.distance > o.distance) {
            ++oMarks;
        }

        if (this.quality > o.quality) {
            ++tMarks;
        } else if (this.quality < o.quality) {
            ++oMarks;
        }

        return Integer.compare(tMarks, oMarks);
    }

    public  Beach(String name, float distance, int quality) {
        this.name = name;
        this.distance = distance;
        this.quality = quality;
    }

    public synchronized String getName() {
        return name;
    }

    public synchronized void setName(String name) {
        this.name = name;
    }

    public synchronized float getDistance() {
        return distance;
    }

    public synchronized void setDistance(float distance) {
        this.distance = distance;
    }

    public synchronized int getQuality() {
        return quality;
    }

    public synchronized void setQuality(int quality) {
        this.quality = quality;
    }

    public static void main(String[] args) {

    }
}
