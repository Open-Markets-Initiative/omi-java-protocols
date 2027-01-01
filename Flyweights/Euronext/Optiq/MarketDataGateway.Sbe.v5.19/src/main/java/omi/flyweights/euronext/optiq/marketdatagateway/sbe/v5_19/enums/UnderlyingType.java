package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_19.enums;

/**
 * underlyingType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnderlyingType {

    /**
     * Basket_with_Commodity
     */
    BASKET_WITH_COMMODITY('A'),

    /**
     * Basket
     */
    BASKET('B'),

    /**
     * Commodity
     */
    COMMODITY('C'),

    /**
     * Depositary_Receipt
     */
    DEPOSITARY_RECEIPT('D'),

    /**
     * Future
     */
    FUTURE('F'),

    /**
     * Currency_Leveraged_Index
     */
    CURRENCY_LEVERAGED_INDEX('G'),

    /**
     * Other
     */
    OTHER('H'),

    /**
     * Index
     */
    INDEX('I'),

    /**
     * Bonds
     */
    BONDS('J'),

    /**
     * Stock_Dividend
     */
    STOCK_DIVIDEND('K'),

    /**
     * Leveraged_Index
     */
    LEVERAGED_INDEX('L'),

    /**
     * Interest_Rate
     */
    INTEREST_RATE('N'),

    /**
     * Other_Derivative
     */
    OTHER_DERIVATIVE('O'),

    /**
     * Commodity_Index
     */
    COMMODITY_INDEX('P'),

    /**
     * Commodity_Leveraged_Index
     */
    COMMODITY_LEVERAGED_INDEX('Q'),

    /**
     * Right
     */
    RIGHT('R'),

    /**
     * Stock
     */
    STOCK('S'),

    /**
     * Credit
     */
    CREDIT('T'),

    /**
     * Fund
     */
    FUND('U'),

    /**
     * Currency
     */
    CURRENCY('V'),

    /**
     * Stock_Warrant
     */
    STOCK_WARRANT('W'),

    /**
     * Exchange_Rate
     */
    EXCHANGE_RATE('X'),

    /**
     * Security_Leveraged_Index
     */
    SECURITY_LEVERAGED_INDEX('Z');

    private static final UnderlyingType[] BY_WIRE = new UnderlyingType[256];

    static {
        for (UnderlyingType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UnderlyingType(char wire) {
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
    public static UnderlyingType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
