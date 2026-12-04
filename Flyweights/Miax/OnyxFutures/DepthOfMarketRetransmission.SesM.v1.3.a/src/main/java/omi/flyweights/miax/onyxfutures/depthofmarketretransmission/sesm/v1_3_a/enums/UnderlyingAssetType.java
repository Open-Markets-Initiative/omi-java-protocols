package omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums;

/**
 * Underlying Asset Type of this instrument:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnderlyingAssetType {

    /**
     * Equity Index
     */
    EQUITY_INDEX('E'),

    /**
     * Commodity Agriculture
     */
    COMMODITY_AGRICULTURE('A'),

    /**
     * Futures Contract
     */
    FUTURES_CONTRACT('F'),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('N');

    private static final UnderlyingAssetType[] BY_WIRE = new UnderlyingAssetType[256];

    static {
        for (UnderlyingAssetType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UnderlyingAssetType(char wire) {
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
    public static UnderlyingAssetType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
