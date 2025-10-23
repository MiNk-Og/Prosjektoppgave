package no.hvl.dat100.javel.oppgave2;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class MonthMain {
    public static void main(String[] args) {

        // test data
        double[][] power_prices_month = MonthPowerData.powerprices_month;

        double[][] power_usage_month = MonthPowerData.powerusage_month;

        System.out.println("==============");
        System.out.println("OPPGAVE 2 a");
        System.out.println("==============");
        MonthlyPower.print_PowerUsage(power_usage_month);

        System.out.println("==============");
        System.out.println("OPPGAVE 2 b");
        System.out.println("==============");
        MonthlyPower.print_PowerPrices(power_prices_month);

        System.out.println("==============");
        System.out.println("OPPGAVE 2 c");
        System.out.println("==============");
        double totalUsage = MonthlyPower.computePowerUsage(power_usage_month);
        System.out.printf("Totalt forbruk denne måneden: %.2f kWh%n", totalUsage);

        System.out.println("==============");
        System.out.println("OPPGAVE 2 d");
        System.out.println("==============");
        double threshold = 500.0;
        boolean exceeded = MonthlyPower.exceedThreshold(power_usage_month, threshold);
        System.out.printf("Har forbruket passert %.2f kWh? %b%n", threshold, exceeded);

        System.out.println("==============");
        System.out.println("OPPGAVE 2 e");
        System.out.println("==============");
        double spotPrice = MonthlyPower.computeSpotPrice(power_usage_month, power_prices_month);
        System.out.printf("Spotpris for måneden: %.2f kr%n", spotPrice);

        System.out.println("==============");
        System.out.println("OPPGAVE 2 f");
        System.out.println("==============");
        double support = MonthlyPower.computePowerSupport(power_usage_month, power_prices_month);
        System.out.printf("Strømstøtte for måneden: %.2f kr%n", support);

        System.out.println("==============");
        System.out.println("OPPGAVE 2 g");
        System.out.println("==============");
        double norgesPrice = MonthlyPower.computeNorgesPrice(power_usage_month);
        System.out.printf("Norgespris for måneden: %.2f kr%n", norgesPrice);

    }
}
