package icecream.icecream.model;

public class DegreeEntity {
    private String key;
    private int degree;

    public DegreeEntity(int degree) {
        this.degree = degree;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public int getDegree() {
        return degree;
    }

    public void setDegree(int degree) {
        this.degree = degree;
    }
}
