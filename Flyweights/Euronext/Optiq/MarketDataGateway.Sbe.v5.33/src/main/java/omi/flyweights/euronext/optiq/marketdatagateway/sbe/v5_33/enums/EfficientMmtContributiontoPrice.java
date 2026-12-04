package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_33.enums;

/**
 * efficientMMTContributiontoPrice
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EfficientMmtContributiontoPrice {

    /**
     * TNCP
     */
    TNCP('J'),

    /**
     * PNDG
     */
    PNDG('N'),

    /**
     * Plain_Vanilla_Trade
     */
    PLAIN_VANILLA_TRADE('P'),

    /**
     * NPFT
     */
    NPFT('T'),

    /**
     * efficientMMTContributiontoPrice
     */
    NO_VALUE('0');

    private static final EfficientMmtContributiontoPrice[] BY_WIRE = new EfficientMmtContributiontoPrice[256];

    static {
        for (EfficientMmtContributiontoPrice value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EfficientMmtContributiontoPrice(char wire) {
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
    public static EfficientMmtContributiontoPrice get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
