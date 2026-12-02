package omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.enums;

/**
 * Status of the instrument. This field will contain a space if the instrument is active.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SymbolStatus {

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Suspended
     */
    SUSPENDED('S'),

    /**
     * Inactive
     */
    INACTIVE('a'),

    /**
     * Active
     */
    ACTIVE(' ');

    private static final SymbolStatus[] BY_WIRE = new SymbolStatus[256];

    static {
        for (SymbolStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SymbolStatus(char wire) {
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
    public static SymbolStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
