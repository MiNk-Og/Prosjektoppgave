package no.hvl.dat100.javel.oppgave1;

public class DailyPower {

    // a) print power prices during a day
    public static void printPowerPrices(double[] prices) {

        for (double price : prices) {
            System.out.printf("%.2f NOK ", price);
        }
        System.out.println();

    }

    // b) print power usage during a day
    public static void printPowerUsage(double[] usage) {

        for (double hourUsage : usage) {
            System.out.printf("%.2f kWh ", hourUsage);
        }
        System.out.println();

    }

    // c) compute power usage for a single day
    public static double computePowerUsage(double[] usage) {

        double used = 0;
        for (double hourUsage : usage) {
            used += hourUsage;
        }

        return used;
    }

    // d) compute spot price for a single day
    public static double computeSpotPrice(double[] usage, double[] prices) {

        double sum = 0;

        int hours = Math.min(usage.length, prices.length);

        for (int i = 0; i < hours; i++) {
            sum += usage[i] * prices[i];
        }
        return sum;
    }

    // e) compute power support for a given usage and price
    private static final double THRESHOLD = 0.9375;
    private static final double PERCENTAGE = 0.9;

    private static double getSupport(double usageHour, double priceHour) {

        if (priceHour <= THRESHOLD) {
            return 0;
        }

        double supportPerKwh = priceHour - THRESHOLD;
        double support = supportPerKwh * usageHour * PERCENTAGE;

        return support;
    }

    // f) compute power support for a single day
    public static double computePowerSupport(double[] usage, double[] prices) {

        double support = 0;

        int hours = Math.min(usage.length, prices.length);

        for(int i = 0; i < hours; i++){
            support += getSupport(usage[i], prices[i]);
        }

        return support;
    }

    private static final double NORGESPRIS_KWH = 0.5;

    // g) compute norges pris for a single day
    public static double computeNorgesPrice(double[] usage) {

        double price = 0;

        for (double hourUsage : usage) {
            price += hourUsage * NORGESPRIS_KWH;
        }

        return price;
    }

    // h) compute peak usage during a single day
    public static double findPeakUsage(double[] usage) {

        double temp_max = 0;

        if (usage.length == 0) {
            return temp_max;
        }

        temp_max = usage[0];
        for (int i = 1; i < usage.length; i++) {
            if (usage[i] > temp_max) {
                temp_max = usage[i];
            }
        }

        return temp_max;
    }
    // i)
    public static double findAvgPower(double[] usage) {

        double average = 0;

        if (usage.length == 0) {
            return average;
        }

        double sum = 0;
        for (double hourUsage : usage) {
            sum += hourUsage;
        }

        average = sum / usage.length;

        return average;
    }
}
