package omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v1_0.enums;

/**
 * Indicates how the price was formed.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceFormationIndicator {

    /**
     * Plain Vanilla Trade
     */
    PLAIN_VANILLA_TRADE('P');

    private static final PriceFormationIndicator[] BY_WIRE = new PriceFormationIndicator[256];

    static {
        for (PriceFormationIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceFormationIndicator(char wire) {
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
    public static PriceFormationIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
