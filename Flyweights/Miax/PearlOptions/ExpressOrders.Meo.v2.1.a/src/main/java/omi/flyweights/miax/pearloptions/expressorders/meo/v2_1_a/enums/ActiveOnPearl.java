package omi.flyweights.miax.pearloptions.expressorders.meo.v2_1_a.enums;

/**
 * Indicates if this symbol is tradable on Pearl in the current session
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ActiveOnPearl {

    /**
     * Active Tradable On Pearl
     */
    ACTIVE_TRADABLE_ON_PEARL('A'),

    /**
     * Inactive Not Tradable On Pearl
     */
    INACTIVE_NOT_TRADABLE_ON_PEARL('I');

    private static final ActiveOnPearl[] BY_WIRE = new ActiveOnPearl[256];

    static {
        for (ActiveOnPearl value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ActiveOnPearl(char wire) {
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
    public static ActiveOnPearl get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
