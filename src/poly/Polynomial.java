package poly;

import java.util.*;

public class Polynomial {
    private List<Term> terms;

    public Polynomial() {
        terms = new ArrayList<>();
        
    }

    public Polynomial(String input) { //takes the input
        terms = new ArrayList<>(); //makes a term list
        parsePolynomial(input); //tajziye
    }
    public Polynomial(Term term) {
        terms = new ArrayList<>();
        if (term.getCoefficient() != 0) {
            terms.add(term);
        }
    }

    public List<Term> getTerms() {
        return terms;
    }

    public void parsePolynomial(String input) { //gets string and change it to a list of terms
    	input = input.replaceAll("\\s+", ""); //clear the spaces
        String[] parts = input.split("(?=[+-])"); 
        
      //split into smaller when finds +-
        for (String part : parts) { 
            if (part.isEmpty()) continue;

            double coefficient = 0;
            int exponent = 0;

            if (part.contains("x")) {
                String[] split = part.split("x");
                String coeffStr = split[0]; // if there is x splits the coefficient and exponent
                if (coeffStr.equals("+") || coeffStr.equals("")) { // x^2 term = 1
                    coefficient = 1;
                } else if (coeffStr.equals("-")) {
                    coefficient = -1;
                } else {
                    coefficient = Double.parseDouble(coeffStr); // another num chnages into int
                }
                if (part.contains("^")) {
                    exponent = Integer.parseInt(part.split("\\^")[1]);
                } else {
                    exponent = 1;
                }
            } else {
                coefficient = Double.parseDouble(part); //no x
                exponent = 0;
            }

            Term term = new Term(coefficient, exponent); //new term 
            terms.add(term); }
        }
    public void addTerm(Term newTerm) { //adding new term
        if (newTerm.getCoefficient() == 0) return; // if coefficient is zero 

        for (Term t : terms) {
            if (t.getExponent() == newTerm.getExponent()) { //looking for same exponents
                t.setCoefficient(t.getCoefficient() + newTerm.getCoefficient()); //adding the coefficients
                return;
            }
        }
        terms.add(newTerm);
    }
        public Polynomial add(Polynomial other) { // will get a Polynomial called other and return Polynomial
            Polynomial result = new Polynomial(); //will save here

            for (Term term : this.terms) {                            	
            	// first add all the terms into result
                result.terms.add(new Term(term.getCoefficient(), term.getExponent()));
            }

            for (Term term : other.getTerms()) {
                boolean merged = false;
                for (Term resTerm : result.terms) {
                    if (resTerm.getExponent() == term.getExponent()) { //check if same power could merge
                        double newCoeff = resTerm.getCoefficient() + term.getCoefficient(); // if exponents are same will add the same coeffs in result
                        resTerm.setCoefficient(newCoeff);
                        merged = true;
                        break;
                    }
                }
                if (!merged) {
                    

                    result.terms.add(new Term(term.getCoefficient(), term.getExponent()));
                }
            }
            
            
            List <Term> deletedItems = new ArrayList();
            for (Term t : result.terms) {
            	if (t.getCoefficient()==0) {
            		deletedItems.add(t);
            	}
            }
            
            for(Term t : deletedItems) {
            	result.terms.remove(t);
        	}
            

            return result;
        }
              public Polynomial subtract(Polynomial other) {
            Polynomial result = new Polynomial();

            for (Term term : this.terms) {
                result.terms.add(new Term(term.getCoefficient(), term.getExponent()));
            }

            for (Term term : other.getTerms()) {
                boolean merged = false;

                for (Term resTerm : result.terms) {
                    if (resTerm.getExponent() == term.getExponent()) {
                        double newCoeff = resTerm.getCoefficient() - term.getCoefficient();
                        resTerm.setCoefficient(newCoeff);
                        merged = true;
                        break;
                        
                    }
                    
                }

                if (!merged) {
                
                		result.terms.add(new Term(-term.getCoefficient(), term.getExponent()));
                }
            }
            
            List <Term> deletedItems = new ArrayList();
            for (Term t : result.terms) {
            	if (t.getCoefficient()==0) {
            		deletedItems.add(t);
            	}
            }
            
            for(Term t : deletedItems) {
            	result.terms.remove(t);
        	}
            
           
            return result;
        }
        public Polynomial multiply(Polynomial other) {
            Polynomial result = new Polynomial();

            for (Term term1 : this.terms) {
                for (Term term2 : other.getTerms()) {
                    double newCoeff = term1.getCoefficient() * term2.getCoefficient(); 
                    int newExp = term1.getExponent() + term2.getExponent();   //  Exponents law   
                    result.addTerm(new Term(newCoeff, newExp));                    
                }
            }
           
            return result;
        }
        public int getDegree() { //finding the biggest exponent
            int max = Integer.MIN_VALUE;
            for (Term t : terms) {
                if (t.getExponent() > max) {
                    max = t.getExponent();
                }
            }
            return max;
        }
        public Term getLeadingTerm() { //term with the biggest power
            if (terms.isEmpty()) return null;

            Term leading = terms.get(0);
            for (Term t : terms) {
                if (t.getExponent() > leading.getExponent()) {
                    leading = t;
                }
            }
            return leading;
        }
        public String toString() {
            StringBuilder sb = new StringBuilder();
            for (Term t : this.getTerms()) {
                double coeff = t.getCoefficient();
                int exp = t.getExponent();

                if (coeff >= 0 && sb.length() > 0)
                    sb.append("+");

                if (exp == 0) {
                    sb.append(coeff);
                } else if (exp == 1) {
                    sb.append(coeff + "x");
                } else {
                    sb.append(coeff + "x^" + exp);
                }
            }
            return sb.toString();
        }

        public Polynomial divide(Polynomial divisor) {
            Polynomial dividend = new Polynomial();
          
            for (Term t : this.terms) { //adding all the terms to dividend
                dividend.addTerm(new Term(t.getCoefficient(), t.getExponent()));
            }

            Polynomial quotient = new Polynomial(); // terms will save in quotient

            while (!dividend.terms.isEmpty() && dividend.getDegree() >= divisor.getDegree()) { //dividing will go on until dividend'degree is bigger
                Term leadDividend = dividend.getLeadingTerm();   
                //System.out.println("dividend: "+dividend); 
                //System.out.println("divisor"+divisor); 

                // finding the dividend and the divisor
                Term leadDivisor = divisor.getLeadingTerm(); 
               
               
                double coeffQuot = leadDividend.getCoefficient() / leadDivisor.getCoefficient();  
                int expQuot = leadDividend.getExponent() - leadDivisor.getExponent();       
                


                Term termQuot = new Term(coeffQuot, expQuot); //made a new term save in final answer
                //System.out.println("New Term:"+termQuot); 
                quotient.addTerm(termQuot); 
                //System.out.println("quotient:"+quotient);
                Polynomial temp = divisor.multiply(new Polynomial(termQuot));
                //System.out.println("temp"+temp); 

//multiply the new term - dividend
                dividend = dividend.subtract(temp);
                
                //System.out.println(divisor); 
                //System.out.println(dividend);
             //   break;

            }
            return quotient;
            
            }


        }
