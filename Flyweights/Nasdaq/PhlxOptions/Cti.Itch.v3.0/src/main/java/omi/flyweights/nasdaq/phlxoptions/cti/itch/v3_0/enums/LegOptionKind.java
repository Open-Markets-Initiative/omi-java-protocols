package omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.enums;

/**
 * C = Call, P = Put, space = Stock leg
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LegOptionKind {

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

    private static final LegOptionKind[] BY_WIRE = new LegOptionKind[256];

    static {
        for (LegOptionKind value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LegOptionKind(char wire) {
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
    public static LegOptionKind get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
