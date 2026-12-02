package omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.enums;

/**
 * The type of the reference price.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReferencePriceType {

    /**
     * &lt;blank&gt; = not applicable
     */
    NOT_APPLICABLE(' '),

    /**
     * I = Intraday Indicative Value
     */
    INTRADAY_INDICATIVE_VALUE('I');

    private static final ReferencePriceType[] BY_WIRE = new ReferencePriceType[256];

    static {
        for (ReferencePriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ReferencePriceType(char wire) {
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
    public static ReferencePriceType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
