package omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.enums;

/**
 * Scope of the mass cancel request
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassCancelRequestType {

    /**
     * All Firm Orders For Instrument
     */
    ALL_FIRM_ORDERS_FOR_INSTRUMENT((short) 3),

    /**
     * All Firm Orders For Segment
     */
    ALL_FIRM_ORDERS_FOR_SEGMENT((short) 4),

    /**
     * All Orders For Client Interface User Id
     */
    ALL_ORDERS_FOR_CLIENT_INTERFACE_USER_ID((short) 7),

    /**
     * All Orders For Firm
     */
    ALL_ORDERS_FOR_FIRM((short) 8),

    /**
     * Client Interface User Id Orders For Instrument
     */
    CLIENT_INTERFACE_USER_ID_ORDERS_FOR_INSTRUMENT((short) 9),

    /**
     * Client Interest For Underlying
     */
    CLIENT_INTEREST_FOR_UNDERLYING((short) 14),

    /**
     * Client Interface User Id Orders For Segment
     */
    CLIENT_INTERFACE_USER_ID_ORDERS_FOR_SEGMENT((short) 15),

    /**
     * Firm Interest For Underlying
     */
    FIRM_INTEREST_FOR_UNDERLYING((short) 22);

    private static final MassCancelRequestType[] BY_WIRE = new MassCancelRequestType[256];

    static {
        for (MassCancelRequestType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MassCancelRequestType(short wire) {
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
    public static MassCancelRequestType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
