package term2.homework.OOP_Lab3.Clock;

public class Clock {
    private int hour;
    private int minute;

    public Clock(){
        this.hour = 0;
        this.minute = 0;
    }

    public Clock(int hour, int minute){
        this.hour = hour;
        this.minute = minute;
    }

    public void setTime(int hour , int minute){
        this.hour = hour;
        this.minute = minute;
    }
    public int getHour(){
        return this.hour;
    }
    public int getMinute(){
        return this.minute;
    }

    public void increaseMin(){
        this.minute++;
        if(this.minute >= 60){
            this.minute = 0;
            this.hour++;
        }

        if(this.hour >= 24){
            this.hour = 0;
        }

    }
    public void increaseHour(){
        this.hour++;
        if (this.hour >= 24) {
            this.hour = 0;
        }
    }

    @Override
    public String toString(){
        return String.format("%02d:%02d", this.hour, this.minute);
    }
}
