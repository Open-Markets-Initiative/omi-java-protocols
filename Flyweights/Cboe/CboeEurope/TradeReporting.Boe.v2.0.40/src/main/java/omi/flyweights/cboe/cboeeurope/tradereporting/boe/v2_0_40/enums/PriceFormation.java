package omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_40.enums;

/**
 * Defines the PriceFormation values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceFormation {

    /**
     * Trade Not Contributing to the Price Discovery Process (TNCP) (Invalid for EU APA).
     */
    TRADE_NOT_CONTRIBUTING_TO_THE_PRICE_DISCOVERY_PROCESS('J'),

    /**
     * Price is Pending (PNDG)
     */
    PRICE_IS_PENDING('N');

    private static final PriceFormation[] BY_WIRE = new PriceFormation[256];

    static {
        for (PriceFormation value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceFormation(char wire) {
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
    public static PriceFormation get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
