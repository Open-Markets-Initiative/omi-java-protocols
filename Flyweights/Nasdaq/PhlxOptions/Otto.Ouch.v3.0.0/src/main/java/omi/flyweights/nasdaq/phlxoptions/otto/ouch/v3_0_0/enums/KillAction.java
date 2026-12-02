package omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums;

/**
 * A=Block Entry of new requests and delete all open orders
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum KillAction {

    /**
     * Block Entry of new requests and delete all open orders
     */
    BLOCK_AND_DELETE('A'),

    /**
     * Kill-switch block removed (by Exchange support personnel)
     */
    BLOCK_REMOVED('R'),

    /**
     * Block entry of new requests
     */
    BLOCK('B');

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
