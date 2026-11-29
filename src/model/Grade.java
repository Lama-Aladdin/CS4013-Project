package model;

public enum Grade {
    A1(4.00, true, true),
    A2(3.60, true, true),
    B1(3.20, true, true),
    B2(3.00, true, true),
    B3(2.80, true, true),
    C1(2.60, true, true),
    C2(2.40, true, true),
    C3(2.00, true, true),
    D1(1.60, true, true),
    P(0.00, true, false),
    F(0.00, false, true),
    NG(0.00, false, true),
    I(0.00, false, false),
    I2(0.00, false, false),
    M(0.00, false, false),
    N(0.00, false, false);

    private final double qpv;
    private final boolean earnsCredits;
    private final boolean countsInQca;

    private Grade(double qpv, boolean earnsCredits, boolean countsInQca) {
        this.qpv = qpv;
        this.earnsCredits = earnsCredits;
        this.countsInQca = countsInQca;
    }

    public double getQpv() {
        return qpv;
    }

    public boolean earnsCredits() {
        return earnsCredits;
    }

    public boolean countsInQca() {
        return countsInQca;
    }

    public boolean canBeCompensated() {
        return this == D1;
    }

    public boolean isDeficient() {
        return this == F || this == NG || this == I || this == I2 || this == M || this == N;
    }

    public static Grade fromText(String text) throws InvalidGradeException {
        try {
            return Grade.valueOf(text.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidGradeException("Invalid grade: " + text);
        }
    }
}
