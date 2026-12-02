package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.enums;

/**
 * shortCodeRole
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ShortCodeRole {

    /**
     * Executing_Firm
     */
    EXECUTING_FIRM((short) 1),

    /**
     * Client_ID
     */
    CLIENT_ID((short) 3),

    /**
     * Executing_Trader
     */
    EXECUTING_TRADER((short) 12),

    /**
     * Contra_Firm
     */
    CONTRA_FIRM((short) 17),

    /**
     * Correspondent_Broker
     */
    CORRESPONDENT_BROKER((short) 26),

    /**
     * Investment_Decision_Maker
     */
    INVESTMENT_DECISION_MAKER((short) 122),

    /**
     * shortCodeRole
     */
    NO_VALUE((short) 255);

    private static final ShortCodeRole[] BY_WIRE = new ShortCodeRole[256];

    static {
        for (ShortCodeRole value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ShortCodeRole(short wire) {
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
    public static ShortCodeRole get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
