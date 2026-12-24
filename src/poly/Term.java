package poly;


public class Term {
double Coefficient;
int Exponent;
public Term (double Coefficient, int Exponent) {
	this.Coefficient=Coefficient;
	this.Exponent=Exponent;
}
public double getCoefficient() {
	return Coefficient;
}
public void setCoefficient(double Coefficient) {
	this.Coefficient=Coefficient;
}
public int getExponent() {
	return Exponent;
}

public void setExponent(int Exponent) {
	this.Exponent=Exponent;
}
@Override             
	  public String toString() { 
	        if (Exponent == 0) return String.valueOf(Coefficient); 
	        if (Exponent == 1) return Coefficient + "x";
	        return Coefficient + "x^" + Exponent;
	    }
	}




