package omi.euronext.optiq.marketdatagateway.sbe.v5_39.enums;

import java.util.Optional;

/**
 * underlyingType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnderlyingType {

    /**
     * Basket_with_Commodity
     */
    BASKET_WITH_COMMODITY('A', "Basket_with_Commodity"),

    /**
     * Basket
     */
    BASKET('B', "Basket"),

    /**
     * Commodity
     */
    COMMODITY('C', "Commodity"),

    /**
     * Depositary_Receipt
     */
    DEPOSITARY_RECEIPT('D', "Depositary_Receipt"),

    /**
     * Future
     */
    FUTURE('F', "Future"),

    /**
     * Currency_Leveraged_Index
     */
    CURRENCY_LEVERAGED_INDEX('G', "Currency_Leveraged_Index"),

    /**
     * Other
     */
    OTHER('H', "Other"),

    /**
     * Index
     */
    INDEX('I', "Index"),

    /**
     * Bonds
     */
    BONDS('J', "Bonds"),

    /**
     * Stock_Dividend
     */
    STOCK_DIVIDEND('K', "Stock_Dividend"),

    /**
     * Leveraged_Index
     */
    LEVERAGED_INDEX('L', "Leveraged_Index"),

    /**
     * Interest_Rate
     */
    INTEREST_RATE('N', "Interest_Rate"),

    /**
     * Other_Derivative
     */
    OTHER_DERIVATIVE('O', "Other_Derivative"),

    /**
     * Commodity_Index
     */
    COMMODITY_INDEX('P', "Commodity_Index"),

    /**
     * Commodity_Leveraged_Index
     */
    COMMODITY_LEVERAGED_INDEX('Q', "Commodity_Leveraged_Index"),

    /**
     * Right
     */
    RIGHT('R', "Right"),

    /**
     * Stock
     */
    STOCK('S', "Stock"),

    /**
     * Credit
     */
    CREDIT('T', "Credit"),

    /**
     * Fund
     */
    FUND('U', "Fund"),

    /**
     * Currency
     */
    CURRENCY('V', "Currency"),

    /**
     * Stock_Warrant
     */
    STOCK_WARRANT('W', "Stock_Warrant"),

    /**
     * Exchange_Rate
     */
    EXCHANGE_RATE('X', "Exchange_Rate"),

    /**
     * Security_Leveraged_Index
     */
    SECURITY_LEVERAGED_INDEX('Z', "Security_Leveraged_Index");

    private final char wire;

    private final String description;

    UnderlyingType(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<UnderlyingType> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(BASKET_WITH_COMMODITY);
            case 'B' -> Optional.of(BASKET);
            case 'C' -> Optional.of(COMMODITY);
            case 'D' -> Optional.of(DEPOSITARY_RECEIPT);
            case 'F' -> Optional.of(FUTURE);
            case 'G' -> Optional.of(CURRENCY_LEVERAGED_INDEX);
            case 'H' -> Optional.of(OTHER);
            case 'I' -> Optional.of(INDEX);
            case 'J' -> Optional.of(BONDS);
            case 'K' -> Optional.of(STOCK_DIVIDEND);
            case 'L' -> Optional.of(LEVERAGED_INDEX);
            case 'N' -> Optional.of(INTEREST_RATE);
            case 'O' -> Optional.of(OTHER_DERIVATIVE);
            case 'P' -> Optional.of(COMMODITY_INDEX);
            case 'Q' -> Optional.of(COMMODITY_LEVERAGED_INDEX);
            case 'R' -> Optional.of(RIGHT);
            case 'S' -> Optional.of(STOCK);
            case 'T' -> Optional.of(CREDIT);
            case 'U' -> Optional.of(FUND);
            case 'V' -> Optional.of(CURRENCY);
            case 'W' -> Optional.of(STOCK_WARRANT);
            case 'X' -> Optional.of(EXCHANGE_RATE);
            case 'Z' -> Optional.of(SECURITY_LEVERAGED_INDEX);
            default -> Optional.empty();
        };
    }
}
