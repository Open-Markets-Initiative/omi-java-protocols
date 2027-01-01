package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_31.enums;

/**
 * Session Eligibility
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SessionEligibility {

    /**
     * Order Participates In Regular Trading Hours
     */
    ORDER_PARTICIPATES_IN_REGULAR_TRADING_HOURS('R'),

    /**
     * Order Participates In Both Global And Regular Trading Hours Also Allows For Participation In Curb Trading Session
     */
    ORDER_PARTICIPATES_IN_BOTH_GLOBAL_AND_REGULAR_TRADING_HOURS_ALSO_ALLOWS_FOR_PARTICIPATION_IN_CURB_TRADING_SESSION('A'),

    /**
     * Order Participates In Both Rth And Curb Session
     */
    ORDER_PARTICIPATES_IN_BOTH_RTH_AND_CURB_SESSION('B'),

    /**
     * Order Participates In Global Trading Hours Only
     */
    ORDER_PARTICIPATES_IN_GLOBAL_TRADING_HOURS_ONLY('G'),

    /**
     * Order Participates In Both Global Trading Hours And Regular Trading Hours
     */
    ORDER_PARTICIPATES_IN_BOTH_GLOBAL_TRADING_HOURS_AND_REGULAR_TRADING_HOURS('H');

    private static final SessionEligibility[] BY_WIRE = new SessionEligibility[256];

    static {
        for (SessionEligibility value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SessionEligibility(char wire) {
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
    public static SessionEligibility get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
