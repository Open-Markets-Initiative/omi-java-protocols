package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Identifies the participant type.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ParticipantType {

    /**
     * Customer
     */
    CUSTOMER((short) 1),

    /**
     * Market Maker / LMM
     */
    MARKET_MAKER((short) 2),

    /**
     * Designated Market Maker
     */
    DMM((short) 3),

    /**
     * Supplemental Liquidity Provider
     */
    SLP((short) 4),

    /**
     * NYSE Floor Broker / NYSE Texas IB
     */
    FLOOR_BROKER((short) 5);

    private static final ParticipantType[] BY_WIRE = new ParticipantType[256];

    static {
        for (ParticipantType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ParticipantType(short wire) {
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
    public static ParticipantType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
