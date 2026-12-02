package omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.enums;

/**
 * The originating exchange of the quote.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExchangeId {

    /**
     * Nyse
     */
    NYSE('N'),

    /**
     * Nyse Arca
     */
    NYSE_ARCA('P');

    private static final ExchangeId[] BY_WIRE = new ExchangeId[256];

    static {
        for (ExchangeId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExchangeId(char wire) {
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
    public static ExchangeId get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
