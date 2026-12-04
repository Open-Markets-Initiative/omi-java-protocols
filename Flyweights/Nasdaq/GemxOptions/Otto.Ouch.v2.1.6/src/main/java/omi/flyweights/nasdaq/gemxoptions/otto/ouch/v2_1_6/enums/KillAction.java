package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums;

/**
 * Defines the KillAction values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum KillAction {

    /**
     * Block Entry of new requests and delete all open orders
     */
    BLOCK_ENTRY_OF_NEW_REQUESTS_AND_DELETE_ALL_OPEN_ORDERS('A'),

    /**
     * Kill-switch block removed (by Exchange)
     */
    KILL_SWITCH_BLOCK_REMOVED_BY_EXCHANGE('R'),

    /**
     * Block entry of new requests
     */
    BLOCK_ENTRY_OF_NEW_REQUESTS('B');

    private static final KillAction[] BY_WIRE = new KillAction[256];

    static {
        for (KillAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    KillAction(char wire) {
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
    public static KillAction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
