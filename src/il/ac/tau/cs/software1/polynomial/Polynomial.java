package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.
	private int mDegree;
	private double[] mCoefficients;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		mCoefficients = new double[1];
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		// TODO (Question 1): implement
		int degree = 0;
		mCoefficients = new double[coefficients.length];
		for(int i=0; i<coefficients.length; i++)
		{	
			if(coefficients[i] != 0.0)
			{
				degree = i;
				mCoefficients[i] = coefficients[i];
			}
		}
		mDegree = degree;
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		// TODO (Question 1): implement
		return mDegree;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		// TODO (Question 1): implement
		if(n <= mDegree)
			return mCoefficients[n];
		return 0.0;
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		// TODO (Question 2): implement
		if(n < mCoefficients.length)
		{
			mCoefficients[n] = c;
			if(n > mDegree)
				mDegree = n;
			if(n == mDegree && c == 0.0)
			{
				boolean found = false;
				for(int i=n-1; i>0; i--)
				{
					if(mCoefficients[i] != 0.0)
					{
						mDegree = i;
						found = true;
						break;
					}
				}
				if(!found)
						mDegree = 0;

			}
		}
		else if(c != 0.0)
		{
			double[] temp = new double[n+1];
			for(int i=0; i<mCoefficients.length; i++)
			{
				temp[i] = mCoefficients[i];
			}
			temp[n] = c;
			mCoefficients = temp; 
			mDegree = n;
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		// TODO (Question 3): implement
		int polDeg = polynomial.getDegree();
		int degree;
		if(mDegree > polDeg)
			degree = mDegree;
		else
			degree = polDeg;
		double[] newCoefficients = new double[degree+1];
		for(int i=0; i<degree+1; i++)
		{
			newCoefficients[i] = polynomial.getCoefficient(i) + this.getCoefficient(i);
		}
		return new Polynomial(newCoefficients);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		if(a == 0.0)
			return new Polynomial();
		double[] newCoefficients = new double[mDegree+1];
		for(int i=0; i<mDegree+1; i++)
		{
			newCoefficients[i] = mCoefficients[i] * a;
		}
		return new Polynomial(newCoefficients);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double output = 0;
		for(int i=0; i<mDegree+1; i++) 
		{
			output += Math.pow(x, i) * mCoefficients[i];
		}
		return output;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		// TODO (Question 5): implement
		if(mDegree == 0)
			return new Polynomial();
		double[] derivCoefficients = new double[mDegree];
		for(int i=1; i<mDegree+1; i++)
		{
			derivCoefficients[i-1] = mCoefficients[i] * i;
		}
		return new Polynomial(derivCoefficients);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		// TODO (Question 6): implement
		Polynomial firstDeriv = this.getFirstDerivation();
		if(firstDeriv.computePolynomial(x) == 0.0)
		{
			Polynomial secondDeriv = firstDeriv.getFirstDerivation();
			if(secondDeriv.computePolynomial(x) != 0.0)
				return true;
		}
		return false;
	}
}
