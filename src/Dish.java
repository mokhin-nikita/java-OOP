public class Dish {
    private String name;
    private double prize;
    public Dish(String name, double prize) {
        this.name = name;
        if(name.length() == 0) throw new IllegalArgumentException("Empty String");
        this.prize = prize;
        if(this.prize <= 0) throw new IllegalArgumentException("Negative or zero");
    }

    public double getPrize() {
        return prize;
    }

    public void setPrize(double prize) {
        this.prize = prize;
        if(this.prize <= 0) throw new IllegalArgumentException("Negative or zero");
    }

    @Override
    public String toString() {
        return name;
    }

    public String getName() {
        return name;
    }
}
