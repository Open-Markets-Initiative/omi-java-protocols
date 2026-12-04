package omi.flyweights.bmv.bmvmarketdata.product25.intra.v1_1.enums;

/**
 * Exchange where the value was listed. M-BMV I-BIVA (Document label: Registered Values)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Exchange {

    /**
     * Bmv
     */
    BMV('M'),

    /**
     * Biva
     */
    BIVA('I');

    private static final Exchange[] BY_WIRE = new Exchange[256];

    static {
        for (Exchange value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Exchange(char wire) {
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
    public static Exchange get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
