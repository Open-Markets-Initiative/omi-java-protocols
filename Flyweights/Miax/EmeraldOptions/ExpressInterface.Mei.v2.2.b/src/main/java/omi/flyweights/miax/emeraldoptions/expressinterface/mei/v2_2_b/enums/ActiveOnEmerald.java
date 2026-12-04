package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_b.enums;

/**
 * Indicates if this symbol is tradable on Emerald in the current session
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ActiveOnEmerald {

    /**
     * Active Tradable On Emerald
     */
    ACTIVE_TRADABLE_ON_EMERALD('A'),

    /**
     * Inactive Not Tradable On Emerald
     */
    INACTIVE_NOT_TRADABLE_ON_EMERALD('I');

    private static final ActiveOnEmerald[] BY_WIRE = new ActiveOnEmerald[256];

    static {
        for (ActiveOnEmerald value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ActiveOnEmerald(char wire) {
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
    public static ActiveOnEmerald get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
