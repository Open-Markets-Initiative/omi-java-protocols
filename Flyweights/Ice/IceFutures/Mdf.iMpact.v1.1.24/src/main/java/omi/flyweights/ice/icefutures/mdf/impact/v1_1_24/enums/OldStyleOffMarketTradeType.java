package omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.enums;

/**
 * Only for off market trade. The value is ‘ ‘ when it is a regular trade. See Appendix B for the codes and descriptions.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OldStyleOffMarketTradeType {

    /**
     * Regular
     */
    REGULAR(' '),

    /**
     * Block
     */
    BLOCK('K'),

    /**
     * EFS
     */
    EFS('S'),

    /**
     * EFP
     */
    EFP('E'),

    /**
     * EFP/EFS
     */
    EFP_EFS('O'),

    /**
     * EOO
     */
    EOO('Q'),

    /**
     * EFM
     */
    EFM('I'),

    /**
     * Guaranteed Cross
     */
    GUARANTEED_CROSS('5'),

    /**
     * Basis
     */
    BASIS('4'),

    /**
     * Bilateral Off-Exchange Trade
     */
    BILATERAL_OFF_EXCHANGE_TRADE('V');

    private static final OldStyleOffMarketTradeType[] BY_WIRE = new OldStyleOffMarketTradeType[256];

    static {
        for (OldStyleOffMarketTradeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OldStyleOffMarketTradeType(char wire) {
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
    public static OldStyleOffMarketTradeType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
