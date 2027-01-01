package omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_2_a.enums;

/**
 * Indicates if this symbol is tradable on Sapphire in the current session
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ActiveOnSapphire {

    /**
     * Active Tradable On Sapphire
     */
    ACTIVE_TRADABLE_ON_SAPPHIRE('A'),

    /**
     * Inactive Not Tradable On Sapphire
     */
    INACTIVE_NOT_TRADABLE_ON_SAPPHIRE('I');

    private static final ActiveOnSapphire[] BY_WIRE = new ActiveOnSapphire[256];

    static {
        for (ActiveOnSapphire value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ActiveOnSapphire(char wire) {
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
    public static ActiveOnSapphire get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
