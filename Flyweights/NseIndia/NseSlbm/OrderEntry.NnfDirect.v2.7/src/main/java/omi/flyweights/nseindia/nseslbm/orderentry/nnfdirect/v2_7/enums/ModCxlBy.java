package omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums;

/**
 * Which person modified or cancelled the order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ModCxlBy {

    /**
     * Trader
     */
    TRADER('T'),

    /**
     * Branch manager
     */
    BRANCH_MANAGER('B'),

    /**
     * Corporate manager
     */
    CORPORATE_MANAGER('M'),

    /**
     * Control
     */
    CONTROL('C');

    private static final ModCxlBy[] BY_WIRE = new ModCxlBy[256];

    static {
        for (ModCxlBy value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ModCxlBy(char wire) {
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
    public static ModCxlBy get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
