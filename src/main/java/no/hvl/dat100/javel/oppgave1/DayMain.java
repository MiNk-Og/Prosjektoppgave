package no.hvl.dat100.javel.oppgave1;

public class DayMain {

    public static void main(String[] args) {

        // test data
        double[] powerusage_day = DayPowerData.powerusage_day;

        double[] powerprices_day = DayPowerData.powerprices_day;

        System.out.println("==============");
        System.out.println("OPPGAVE 1 a");
        System.out.println("==============");
        DailyPower.printPowerPrices(DayPowerData.powerprices_day);

        System.out.println("==============");
        System.out.println("OPPGAVE 1 b");
        System.out.println("==============");
        DailyPower.printPowerUsage(powerusage_day);

        System.out.println("==============");
        System.out.println("OPPGAVE 1 c");
        System.out.println("==============");
        double totalUsage = DailyPower.computePowerUsage(powerusage_day);
        System.out.printf("Totalt forbruk denne dagen: %.2f kWh%n", totalUsage);

        System.out.println("==============");
        System.out.println("OPPGAVE 1 d");
        System.out.println("==============");
        double spotPrice = DailyPower.computeSpotPrice(powerusage_day, powerprices_day);
        System.out.printf("Spotpris for dagen: %.2f kr%n", spotPrice);

        System.out.println("==============");
        System.out.println("OPPGAVE 1 e");
        System.out.println("==============");
        double seventeenthHourSupport = DailyPower.computePowerSupport(
                new double[] { powerusage_day[16] },
                new double[] { powerprices_day[16] }
        );
        System.out.printf("Strømstøtte time 17: %.2f kr%n", seventeenthHourSupport);

        System.out.println("==============");
        System.out.println("OPPGAVE 1 f");
        System.out.println("==============");
        double dailySupport = DailyPower.computePowerSupport(powerusage_day, powerprices_day);
        System.out.printf("Total strømstøtte for dagen: %.2f kr%n", dailySupport);

        System.out.println("==============");
        System.out.println("OPPGAVE 1 g");
        System.out.println("==============");
        double norgesPrice = DailyPower.computeNorgesPrice(powerusage_day);
        System.out.printf("Norgespris for dagen: %.2f kr%n", norgesPrice);

        System.out.println("==============");
        System.out.println("OPPGAVE 1 h");
        System.out.println("==============");
        double peakUsage = DailyPower.findPeakUsage(powerusage_day);
        System.out.printf("Største timelige forbruk: %.2f kWh%n", peakUsage);



        System.out.println("==============");
        System.out.println("OPPGAVE 1 i");
        System.out.println("==============");
        double avgUsage = DailyPower.findAvgPower(powerusage_day);
        System.out.printf("Gjennomsnittlig forbruk per time: %.2f kWh%n", avgUsage);

    }
}