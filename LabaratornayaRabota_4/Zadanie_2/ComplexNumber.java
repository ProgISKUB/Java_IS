package LabaratornayaRabota_4.Zadanie_2;

public class ComplexNumber {

    private double real;
    private double mnim;

    public ComplexNumber() {
        real = 0;
        mnim = 0;
    }

    public ComplexNumber(double real, double imag) {
        this.real = real;
        this.mnim = imag;
    }

    public double getReal() {
        return real;
    }

    public void setReal(double real) {
        this.real = real;
    }

    public double getMnim() {
        return mnim;
    }

    public void setMnim(double mnim) {
        this.mnim = mnim;
    }

    public ComplexNumber multiply(ComplexNumber other) {
        double a = real;
        double b = mnim;
        double c = other.real;
        double d = other.mnim;

        double newReal = a * c - b * d;
        double newMnim = a * d + b * c;

        return new ComplexNumber(newReal, newMnim);
    }

    public String toString() {
        if (mnim < 0) {
            return real + " " + mnim + "i";
        } else {
            return real + " + " + mnim + "i";
        }
    }

}
