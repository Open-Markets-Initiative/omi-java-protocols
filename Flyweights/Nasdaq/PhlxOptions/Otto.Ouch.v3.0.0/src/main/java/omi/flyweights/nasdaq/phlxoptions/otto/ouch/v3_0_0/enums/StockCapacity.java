package omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums;

/**
 * P=Principal, A=Agency, R=Riskless Principal, space=Not Applicable
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StockCapacity {

    /**
     * Principal
     */
    PRINCIPAL('P'),

    /**
     * Agency
     */
    AGENCY('A'),

    /**
     * Riskless Principal
     */
    RISKLESS_PRINCIPAL('R'),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' ');

    private static final StockCapacity[] BY_WIRE = new StockCapacity[256];

    static {
        for (StockCapacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StockCapacity(char wire) {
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
    public static StockCapacity get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
