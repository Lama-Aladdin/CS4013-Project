package model;

/**
 * The award classifications for a degree and the minimum cumulative QCA
 * needed for each, as set out in the UL Handbook of Academic Regulations
 * 2026/27 (MS 2.6.2).
 * 
 * @author Lama
 */
public enum AwardClass {

    FIRST(3.30, "First class honours"),
    TWO_ONE(2.90, "Second class honours grade 1"),
    TWO_TWO(2.50, "Second class honours grade 2"),
    THIRD(2.00, "Third class honours"),
    NONE(0.0, "No award");

    private final double minQCA;
    private final String displayName;
    
    /**
     * Creates an award class with its minimum QCA and display name
     * 
     * @param minQCA    the lowest cumulative QCA needed for this class
     * 
     * @param displayName   the full name of the class, used when printing
     */
    AwardClass(double minQCA, String displayName) {
        this.minQCA = minQCA;
        this.displayName = displayName;
    }

    /**
     * Finds the award classification for a final cumulative QCA.
     * Classes are checked from highest to lowest, and the first one
     * whose minimum QCA is met is returned.
     * @param q    the student's final cumulative QCA
     * 
     * @return    the matching award class, or NONE if q is below 2.00
     */
    public static AwardClass fromQCA(double q) {
        for(AwardClass v: AwardClass.values()){
            if(q >= v.getMinQCA())
                return v;
        }
        return NONE;
    }

    /**
     * Gets the minimum cumulative QCA needed for this class
     * 
     * @return the minimum QCA, e.g. 3.30 for FIRST
     */
    public double getMinQCA() {
        return minQCA;
    }

    /**
     * Gets the full nameof this class for display
     * 
     * @return the display name, e.g. "First class honours"
     */
    public String getDisplayName() {
        return displayName;
    }
}