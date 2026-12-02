package omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums;

/**
 * P=Principal, A=Agency, R=Riskless Principal, space=Not Applicable
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PrimaryStockCapacity {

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

    private static final PrimaryStockCapacity[] BY_WIRE = new PrimaryStockCapacity[256];

    static {
        for (PrimaryStockCapacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PrimaryStockCapacity(char wire) {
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
    public static PrimaryStockCapacity get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
