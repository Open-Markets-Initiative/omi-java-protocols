package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums;

/**
 * Defines the MatchType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MatchType {

    /**
     * Auto Match Incoming
     */
    AUTO_MATCH_INCOMING((short) 4),

    /**
     * Call Auction
     */
    CALL_AUCTION((short) 7),

    /**
     * Auto Match Resting
     */
    AUTO_MATCH_RESTING((short) 11),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final MatchType[] BY_WIRE = new MatchType[256];

    static {
        for (MatchType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MatchType(short wire) {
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
    public static MatchType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
