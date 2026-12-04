package omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums;

/**
 * Type of Mass Cancellation.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassCancelRequestType {

    /**
     * All Firm Orders Of An Instrument
     */
    ALL_FIRM_ORDERS_OF_AN_INSTRUMENT((short) 3);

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
