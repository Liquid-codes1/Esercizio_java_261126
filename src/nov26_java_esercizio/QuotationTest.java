package nov26_java_esercizio;

public class QuotationTest {
	public static void main (String args[]) {
		
		Quotation myQuotation = new Quotation(); // istanzio,,,
		
		myQuotation.quote = "So programmare in Java!";
		myQuotation.display(); // invoco il metodo dell'istanza
	}
}