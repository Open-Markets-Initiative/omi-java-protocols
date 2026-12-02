package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums;

/**
 * Specifies the scope of the OrderMassStatusRequest within the context of working orders only. Status will be returned for all orders matching the criteria specified here for Session and Firm
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassStatusReqType {

    /**
     * Instrument
     */
    INSTRUMENT((short) 1),

    /**
     * Instrument Group
     */
    INSTRUMENT_GROUP((short) 3),

    /**
     * All Orders
     */
    ALL_ORDERS((short) 7),

    /**
     * Market Segment
     */
    MARKET_SEGMENT((short) 100);

    private static final MassStatusReqType[] BY_WIRE = new MassStatusReqType[256];

    static {
        for (MassStatusReqType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MassStatusReqType(short wire) {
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
    public static MassStatusReqType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
