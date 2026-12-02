package omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.enums;

/**
 * C = Call, P = Put
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OptionKind {

    /**
     * Call
     */
    CALL('C'),

    /**
     * Put
     */
    PUT('P'),

    /**
     * Stock leg
     */
    STOCK_LEG(' ');

    private static final OptionKind[] BY_WIRE = new OptionKind[256];

    static {
        for (OptionKind value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OptionKind(char wire) {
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
    public static OptionKind get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
