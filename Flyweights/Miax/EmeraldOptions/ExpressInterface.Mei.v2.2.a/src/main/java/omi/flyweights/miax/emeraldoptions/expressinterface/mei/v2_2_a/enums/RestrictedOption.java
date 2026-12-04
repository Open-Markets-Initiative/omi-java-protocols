package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_a.enums;

/**
 * Restricted Option
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RestrictedOption {

    /**
     * Emerald Will Accept Position Closing Orders Only
     */
    EMERALD_WILL_ACCEPT_POSITION_CLOSING_ORDERS_ONLY('Y'),

    /**
     * Emerald Will Accept Open And Close Positions
     */
    EMERALD_WILL_ACCEPT_OPEN_AND_CLOSE_POSITIONS('N');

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
