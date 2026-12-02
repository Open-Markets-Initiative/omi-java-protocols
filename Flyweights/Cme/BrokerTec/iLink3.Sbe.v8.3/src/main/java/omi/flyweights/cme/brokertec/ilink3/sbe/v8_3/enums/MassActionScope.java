package omi.flyweights.cme.brokertec.ilink3.sbe.v8_3.enums;

/**
 * Specifies the scope of the action
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassActionScope {

    /**
     * Instrument
     */
    INSTRUMENT((short) 1),

    /**
     * All
     */
    ALL((short) 7),

    /**
     * Market Segment ID
     */
    MARKET_SEGMENT_ID((short) 9),

    /**
     * Instrument Group
     */
    INSTRUMENT_GROUP((short) 10),

    /**
     * Quote Set ID
     */
    QUOTE_SET_ID((short) 100);

    private static final MassActionScope[] BY_WIRE = new MassActionScope[256];

    static {
        for (MassActionScope value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MassActionScope(short wire) {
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
    public static MassActionScope get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
