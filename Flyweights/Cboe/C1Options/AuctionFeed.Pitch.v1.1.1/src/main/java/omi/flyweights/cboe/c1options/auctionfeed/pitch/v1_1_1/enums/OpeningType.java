package omi.flyweights.cboe.c1options.auctionfeed.pitch.v1_1_1.enums;

/**
 * Auction Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpeningType {

    /**
     * GTH Opening
     */
    GTH_OPENING('G'),

    /**
     * RTH Opening
     */
    RTH_OPENING('O'),

    /**
     * Halt Reopening
     */
    HALT_REOPENING('H'),

    /**
     * Volatility Opening
     */
    VOLATILITY_OPENING('V');

    private static final OpeningType[] BY_WIRE = new OpeningType[256];

    static {
        for (OpeningType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OpeningType(char wire) {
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
    public static OpeningType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
