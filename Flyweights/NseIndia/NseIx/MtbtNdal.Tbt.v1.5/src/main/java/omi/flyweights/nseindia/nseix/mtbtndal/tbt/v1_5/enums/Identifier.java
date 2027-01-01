package omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.enums;

/**
 * Whether the open price or the close price is being determined
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Identifier {

    /**
     * Indicative Open Price
     */
    INDICATIVE_OPEN_PRICE('O'),

    /**
     * Indicative Close Price
     */
    INDICATIVE_CLOSE_PRICE('C');

    private static final Identifier[] BY_WIRE = new Identifier[256];

    static {
        for (Identifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Identifier(char wire) {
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
    public static Identifier get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
