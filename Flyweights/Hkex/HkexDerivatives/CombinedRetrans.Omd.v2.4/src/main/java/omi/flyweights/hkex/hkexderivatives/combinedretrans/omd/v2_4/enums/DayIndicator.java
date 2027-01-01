package omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_4.enums;

/**
 * Session indicator used to distinguish between the previous and current business days for Settlement, GrossOI and NetOI
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum DayIndicator {

    /**
     * Current Business Day
     */
    CURRENT_BUSINESS_DAY(0),

    /**
     * Previous Business Day
     */
    PREVIOUS_BUSINESS_DAY(1);

    private static final DayIndicator[] VALUES = values();

    private final int wire;

    DayIndicator(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static DayIndicator get(int wire) {
        for (DayIndicator value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
