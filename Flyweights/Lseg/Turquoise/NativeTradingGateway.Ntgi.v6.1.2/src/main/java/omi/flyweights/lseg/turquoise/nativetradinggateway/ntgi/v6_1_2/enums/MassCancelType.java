package omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums;

/**
 * Type of Mass Cancellation.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum MassCancelType {

    /**
     * All Firm Orders For An Instrument
     */
    ALL_FIRM_ORDERS_FOR_AN_INSTRUMENT((byte) 3),

    /**
     * All Firm Orders In A Segment
     */
    ALL_FIRM_ORDERS_IN_A_SEGMENT((byte) 4),

    /**
     * All Orders Submitted By The Comp Id
     */
    ALL_ORDERS_SUBMITTED_BY_THE_COMP_ID((byte) 7),

    /**
     * All Firm Orders
     */
    ALL_FIRM_ORDERS((byte) 8),

    /**
     * All Orders Submitted By The Comp Id For An Instrument
     */
    ALL_ORDERS_SUBMITTED_BY_THE_COMP_ID_FOR_AN_INSTRUMENT((byte) 9),

    /**
     * All Orders Submitted By The Comp Id For A Segment
     */
    ALL_ORDERS_SUBMITTED_BY_THE_COMP_ID_FOR_A_SEGMENT((byte) 15);

    private static final MassCancelType[] BY_WIRE = new MassCancelType[256];

    static {
        for (MassCancelType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    MassCancelType(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MassCancelType get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
