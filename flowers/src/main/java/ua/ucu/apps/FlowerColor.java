package ua.ucu.apps;

public enum FlowerColor {
    RED("#FF0000"), WHITE("#FFFFFF"), PINK("#FFC0CB");

    private final String code;

    FlowerColor(String code) {
        this.code = code;
    }

    public String ToString() {
        return code;
    }
}
