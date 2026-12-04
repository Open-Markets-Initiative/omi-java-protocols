package omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.enums;

/**
 * For a TaR, indicates whether the price is differential or substituted. Defaults to space, meaning not applicable.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeAtReferencePriceType {

    /**
     * Differential
     */
    DIFFERENTIAL('D'),

    /**
     * Substituted
     */
    SUBSTITUTED('S'),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' ');

    private static final TradeAtReferencePriceType[] BY_WIRE = new TradeAtReferencePriceType[256];

    static {
        for (TradeAtReferencePriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeAtReferencePriceType(char wire) {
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
    public static TradeAtReferencePriceType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
