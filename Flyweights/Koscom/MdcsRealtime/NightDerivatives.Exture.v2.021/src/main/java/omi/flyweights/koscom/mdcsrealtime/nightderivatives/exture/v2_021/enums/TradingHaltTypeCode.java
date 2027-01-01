package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

/**
 * 1: Treasury Stock 2: Warrant 3: Right 4: Underlying Asset ELW 5: Issue ELW 6: Listed Company 7: Underlying Asset Applied Market 8: Index(not using) 9: Issue ETN D: Issue (New securities).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingHaltTypeCode {

    /**
     * Treasury Stock
     */
    TREASURY_STOCK('1'),

    /**
     * Warrant
     */
    WARRANT('2'),

    /**
     * Right
     */
    RIGHT('3'),

    /**
     * Underlying Asset Elw
     */
    UNDERLYING_ASSET_ELW('4'),

    /**
     * Issue Elw
     */
    ISSUE_ELW('5'),

    /**
     * Listed Company
     */
    LISTED_COMPANY('6'),

    /**
     * Underlying Asset Applied Market
     */
    UNDERLYING_ASSET_APPLIED_MARKET('7'),

    /**
     * Index(not using)
     */
    INDEX('8'),

    /**
     * Issue Etn
     */
    ISSUE_ETN('9'),

    /**
     * Issue (New securities)
     */
    ISSUE('D');

    private static final TradingHaltTypeCode[] BY_WIRE = new TradingHaltTypeCode[256];

    static {
        for (TradingHaltTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingHaltTypeCode(char wire) {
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
    public static TradingHaltTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
