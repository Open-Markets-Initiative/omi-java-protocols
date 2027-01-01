package omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_2_a.enums;

/**
 * Restricted option
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RestrictedOption {

    /**
     * Sapphire Will Accept Position Closing Orders Only
     */
    SAPPHIRE_WILL_ACCEPT_POSITION_CLOSING_ORDERS_ONLY('Y'),

    /**
     * Sapphire Will Accept Open And Close Positions
     */
    SAPPHIRE_WILL_ACCEPT_OPEN_AND_CLOSE_POSITIONS('N');

    private static final RestrictedOption[] BY_WIRE = new RestrictedOption[256];

    static {
        for (RestrictedOption value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RestrictedOption(char wire) {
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
    public static RestrictedOption get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
