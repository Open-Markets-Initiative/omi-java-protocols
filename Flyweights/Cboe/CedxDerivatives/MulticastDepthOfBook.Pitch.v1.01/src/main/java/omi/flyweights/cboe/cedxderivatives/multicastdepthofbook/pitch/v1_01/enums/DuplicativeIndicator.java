package omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.enums;

/**
 * MMT Level 5
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DuplicativeIndicator {

    /**
     * Duplicative Trade Report
     */
    DUPLICATIVE_TRADE_REPORT('1'),

    /**
     * Unique Trade Report
     */
    UNIQUE_TRADE_REPORT('-');

    private static final DuplicativeIndicator[] BY_WIRE = new DuplicativeIndicator[256];

    static {
        for (DuplicativeIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DuplicativeIndicator(char wire) {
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
    public static DuplicativeIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
