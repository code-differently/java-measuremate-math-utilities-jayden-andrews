class TipTaxCalculator {
    // Calculates and returns the tax for the bill
    public static double calculateTax(double billAmount, double taxRate) {
        return (billAmount * (taxRate / 100));
    }

    // Calculates and returns the tip for the bill
    public static double calculateTip(double billAmount, double tipRate) {
        return (billAmount * (tipRate / 100));
    }

    // Calculates the total bill, including tip and tax
    public static double calculateTotal(double billAmount, double tip, double tax) {
        return billAmount + tip + tax;
    }

    // Rounds the total bill
    public static long roundTotal(double total) {
        return Math.round(total);
    }
}