package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Target party role filter selection field
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TargetPartyRole {

    /**
     * No filtering
     */
    NONE((short) 0),

    /**
     * Liquidity provider
     */
    LIQUIDITY_PROVIDER((short) 35),

    /**
     * Sender location
     */
    SENDER_LOCATION((short) 54),

    /**
     * Market maker
     */
    MARKET_MAKER((short) 66),

    /**
     * Client ID
     */
    CLIENT_ID((short) 3),

    /**
     * Executing trader
     */
    EXECUTING_TRADER((short) 12),

    /**
     * Investment decision maker
     */
    INVESTMENT_DECISION_MAKER((short) 122);

    private static final TargetPartyRole[] BY_WIRE = new TargetPartyRole[256];

    static {
        for (TargetPartyRole value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TargetPartyRole(short wire) {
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
    public static TargetPartyRole get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
