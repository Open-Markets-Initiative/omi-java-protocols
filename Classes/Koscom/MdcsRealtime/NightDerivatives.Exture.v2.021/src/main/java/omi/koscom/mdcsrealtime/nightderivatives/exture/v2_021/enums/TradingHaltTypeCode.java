package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * 1: Treasury Stock 2: Warrant 3: Right 4: Underlying Asset ELW 5: Issue ELW 6: Listed Company 7: Underlying Asset Applied Market 8: Index(not using) 9: Issue ETN D: Issue (New securities).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingHaltTypeCode {

    /**
     * Treasury Stock
     */
    TREASURY_STOCK('1', "Treasury Stock"),

    /**
     * Warrant
     */
    WARRANT('2', "Warrant"),

    /**
     * Right
     */
    RIGHT('3', "Right"),

    /**
     * Underlying Asset Elw
     */
    UNDERLYING_ASSET_ELW('4', "Underlying Asset Elw"),

    /**
     * Issue Elw
     */
    ISSUE_ELW('5', "Issue Elw"),

    /**
     * Listed Company
     */
    LISTED_COMPANY('6', "Listed Company"),

    /**
     * Underlying Asset Applied Market
     */
    UNDERLYING_ASSET_APPLIED_MARKET('7', "Underlying Asset Applied Market"),

    /**
     * Index(not using)
     */
    INDEX('8', "Index(not using)"),

    /**
     * Issue Etn
     */
    ISSUE_ETN('9', "Issue Etn"),

    /**
     * Issue (New securities)
     */
    ISSUE('D', "Issue (New securities)");

    private final char wire;

    private final String description;

    TradingHaltTypeCode(char wire, String description) {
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
    public static Optional<TradingHaltTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(TREASURY_STOCK);
            case '2' -> Optional.of(WARRANT);
            case '3' -> Optional.of(RIGHT);
            case '4' -> Optional.of(UNDERLYING_ASSET_ELW);
            case '5' -> Optional.of(ISSUE_ELW);
            case '6' -> Optional.of(LISTED_COMPANY);
            case '7' -> Optional.of(UNDERLYING_ASSET_APPLIED_MARKET);
            case '8' -> Optional.of(INDEX);
            case '9' -> Optional.of(ISSUE_ETN);
            case 'D' -> Optional.of(ISSUE);
            default -> Optional.empty();
        };
    }
}
