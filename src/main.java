public static void main() {
    // Opens to prepare for input collection.
    Scanner sc = new Scanner(System.in);

    // Collects input for the bill amount and stores it in a variable.
    System.out.print("Enter bill amount: ");
    double billAmount = sc.nextDouble();

    // Collects input for the tax rate and stores it in a variable.
    System.out.print("Enter tax rate (%):  ");
    double taxRate = sc.nextDouble();

    // Collects input for the tip rate and stores it in a variable.
    System.out.print("Enter tip rate (%): ");
    double tipRate = sc.nextDouble();

    sc.close();

    // Calculates tax, tip, and total and stores them in their respective variables.
    double tax = TipTaxCalculator.calculateTax(billAmount, taxRate);
    double tip = TipTaxCalculator.calculateTip(billAmount, tipRate);
    double total = TipTaxCalculator.calculateTotal(billAmount, tax, tip);

    // Prints out relevant information to the console.
    System.out.println("\nBill amount: " + billAmount);
    System.out.println("Tax amount " + tax);
    System.out.println("Tip amount " + tip);
    System.out.println("Total (raw): " + total);
    System.out.println("Total (rounded): " + TipTaxCalculator.roundTotal(total));
}
