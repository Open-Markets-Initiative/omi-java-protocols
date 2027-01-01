package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.enums;

/**
 * cCPID
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Ccpid {

    /**
     * LCH_SA
     */
    LCH_SA((short) 1),

    /**
     * Bilateral_Settlement
     */
    BILATERAL_SETTLEMENT((short) 2),

    /**
     * LCH_Limited
     */
    LCH_LIMITED((short) 3),

    /**
     * SIX_X_Clear
     */
    SIX_X_CLEAR((short) 5),

    /**
     * EuroCCP
     */
    EURO_CCP((short) 6),

    /**
     * Bilateral_Gross_Settlement
     */
    BILATERAL_GROSS_SETTLEMENT((short) 7),

    /**
     * Euronext_Clearing
     */
    EURONEXT_CLEARING((short) 9),

    /**
     * Euronext_Clearing_Athens
     */
    EURONEXT_CLEARING_ATHENS((short) 4),

    /**
     * cCPID
     */
    NO_VALUE((short) 255);

    private static final Ccpid[] BY_WIRE = new Ccpid[256];

    static {
        for (Ccpid value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Ccpid(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static Ccpid get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
