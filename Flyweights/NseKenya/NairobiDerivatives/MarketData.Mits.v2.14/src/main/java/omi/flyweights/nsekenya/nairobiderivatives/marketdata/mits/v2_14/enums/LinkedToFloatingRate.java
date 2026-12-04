package omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

/**
 * Indicates if this bond is linked to a floating rate.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LinkedToFloatingRate {

    /**
     * None
     */
    NONE('N'),

    /**
     * Cpi Index
     */
    CPI_INDEX('C');

    private static final LinkedToFloatingRate[] BY_WIRE = new LinkedToFloatingRate[256];

    static {
        for (LinkedToFloatingRate value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LinkedToFloatingRate(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static LinkedToFloatingRate get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
