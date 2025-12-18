package model;

public class Fan {
    private String fanName;
    private String teamName;
    private int p1, p2, p3;

    public Fan(String fanName, String teamName, int p1, int p2, int p3) {
        this.fanName = fanName;
        this.teamName = teamName;
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
    }

    public String getFanName() { return fanName; }
    public String getTeamName() { return teamName; }
    public int getP1() { return p1; }
    public int getP2() { return p2; }
    public int getP3() { return p3; }

    public double getAverageGoals() {
        return (p1 + p2 + p3) / 3.0;
    }
}
