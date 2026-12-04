package omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

import java.util.Optional;

/**
 * File identifier requested.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DataType {

    /**
     * Market Display Data
     */
    MARKET_DISPLAY_DATA((short) 1, "Market Display Data"),

    /**
     * Instruments Data
     */
    INSTRUMENTS_DATA((short) 2, "Instruments Data"),

    /**
     * Contract Dates
     */
    CONTRACT_DATES((short) 3, "Contract Dates"),

    /**
     * Strike Data
     */
    STRIKE_DATA((short) 4, "Strike Data"),

    /**
     * Member Data
     */
    MEMBER_DATA((short) 15, "Member Data"),

    /**
     * Mtm Data
     */
    MTM_DATA((short) 16, "Mtm Data"),

    /**
     * Holiday
     */
    HOLIDAY((short) 18, "Holiday"),

    /**
     * Clearing Member Data
     */
    CLEARING_MEMBER_DATA((short) 65, "Clearing Member Data"),

    /**
     * Exchange Announcements
     */
    EXCHANGE_ANNOUNCEMENTS((short) 89, "Exchange Announcements"),

    /**
     * News
     */
    NEWS((short) 129, "News"),

    /**
     * Coupon Information
     */
    COUPON_INFORMATION((short) 131, "Coupon Information"),

    /**
     * Trading Sessions
     */
    TRADING_SESSIONS((short) 136, "Trading Sessions"),

    /**
     * Indices
     */
    INDICES((short) 138, "Indices"),

    /**
     * Indices Data
     */
    INDICES_DATA((short) 139, "Indices Data"),

    /**
     * Instrument Types
     */
    INSTRUMENT_TYPES((short) 39, "Instrument Types"),

    /**
     * Indices Price Data
     */
    INDICES_PRICE_DATA((short) 137, "Indices Price Data"),

    /**
     * Shares In Issue Data
     */
    SHARES_IN_ISSUE_DATA((short) 141, "Shares In Issue Data"),

    /**
     * Index Data
     */
    INDEX_DATA((short) 146, "Index Data"),

    /**
     * Index Constituents Data
     */
    INDEX_CONSTITUENTS_DATA((short) 147, "Index Constituents Data");

    private final short wire;

    private final String description;

    DataType(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<DataType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(MARKET_DISPLAY_DATA);
            case 2 -> Optional.of(INSTRUMENTS_DATA);
            case 3 -> Optional.of(CONTRACT_DATES);
            case 4 -> Optional.of(STRIKE_DATA);
            case 15 -> Optional.of(MEMBER_DATA);
            case 16 -> Optional.of(MTM_DATA);
            case 18 -> Optional.of(HOLIDAY);
            case 65 -> Optional.of(CLEARING_MEMBER_DATA);
            case 89 -> Optional.of(EXCHANGE_ANNOUNCEMENTS);
            case 129 -> Optional.of(NEWS);
            case 131 -> Optional.of(COUPON_INFORMATION);
            case 136 -> Optional.of(TRADING_SESSIONS);
            case 138 -> Optional.of(INDICES);
            case 139 -> Optional.of(INDICES_DATA);
            case 39 -> Optional.of(INSTRUMENT_TYPES);
            case 137 -> Optional.of(INDICES_PRICE_DATA);
            case 141 -> Optional.of(SHARES_IN_ISSUE_DATA);
            case 146 -> Optional.of(INDEX_DATA);
            case 147 -> Optional.of(INDEX_CONSTITUENTS_DATA);
            default -> Optional.empty();
        };
    }
}
