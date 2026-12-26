/**
 * Author: Zachary Gunn
 * Project: Trip Cost Estimator
 * Date: February 2026
 * Description: Immutable class that stores normalized trip data and
 *              computes the total trip cost.
 */

public final class TripCost {

    // Conversion constants
    public static final double KILOMETERS_PER_MILE = 1.609347;
    public static final double LITERS_PER_GALLON = 3.78541178;
    public static final double KM_PER_LITER_TO_MPG = LITERS_PER_GALLON / KILOMETERS_PER_MILE;

    // Immutable fields (all values already converted to Imperial units)
    private final double distanceMiles;
    private final double gasMileageMPG;
    private final double gasPricePerGallon;
    private final double hotelCost;
    private final double foodCost;
    private final int numberOfDays;
    private final double attractionsCost;

    /**
     * Constructs a TripCost object with all values already converted
     * into miles, mpg, and dollars per gallon.
     */
    public TripCost(double distanceMiles,
                    double gasMileageMPG,
                    double gasPricePerGallon,
                    double hotelCost,
                    double foodCost,
                    int numberOfDays,
                    double attractionsCost) {

        this.distanceMiles = distanceMiles;
        this.gasMileageMPG = gasMileageMPG;
        this.gasPricePerGallon = gasPricePerGallon;
        this.hotelCost = hotelCost;
        this.foodCost = foodCost;
        this.numberOfDays = numberOfDays;
        this.attractionsCost = attractionsCost;
    }

    /**
     * Computes and returns the total trip cost.
     */
    public double getTotalCost() {
        double gasolineCost = (distanceMiles / gasMileageMPG) * gasPricePerGallon;
        double dailyCost = (hotelCost + foodCost) * numberOfDays;
        return gasolineCost + dailyCost + attractionsCost;
    }
}