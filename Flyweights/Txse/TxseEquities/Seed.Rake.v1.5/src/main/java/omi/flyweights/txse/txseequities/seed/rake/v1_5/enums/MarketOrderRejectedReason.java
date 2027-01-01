package omi.flyweights.txse.txseequities.seed.rake.v1_5.enums;

/**
 * Enum MarketOrderRejectedReason.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum MarketOrderRejectedReason {

    /**
     * Client Order Id is invalid.
     */
    INVALID_CLIENT_ORDER_ID((byte) 1),

    /**
     * Client Order Id has already been used for the current session on this port.
     */
    DUPLICATE_CLIENT_ORDER_ID((byte) 2),

    /**
     * Attempt to modify or replace a client order that was not found for the current session on this port.
     */
    UNKNOWN_ORIGINAL_CLIENT_ORDER_ID((byte) 3),

    /**
     * Attempt to modify, replace, or cancel an order that has already canceled or fully executed.
     */
    NO_LONGER_ON_BOOK((byte) 4),

    /**
     * Symbol ID is not valid for the current session.
     */
    INVALID_SYMBOL((byte) 5),

    /**
     * Invalid limit price.
     */
    INVALID_PRICE((byte) 6),

    /**
     * Invalid order quantity.
     */
    INVALID_ORDER_QUANTITY((byte) 7),

    /**
     * Invalid reference price target related to the order attributes.
     */
    INVALID_REFERENCE_PRICE_TARGET((byte) 8),

    /**
     * Invalid 'Is Hidden' flag related to the order attributes.
     */
    INVALID_IS_HIDDEN_FLAG((byte) 9),

    /**
     * Invalid order type related to the order attributes.
     */
    INVALID_ORDER_TYPE((byte) 10),

    /**
     * Invalid side.
     */
    INVALID_SIDE((byte) 11),

    /**
     * Invalid max floor quantity related to the order attributes.
     */
    INVALID_MAX_FLOOR_QUANTITY((byte) 12),

    /**
     * Invalid maximum replenish quantity range.
     */
    INVALID_MAX_REPLENISH_QUANTITY_RANGE((byte) 13),

    /**
     * Invalid maximum replenish time range.
     */
    INVALID_MAX_REPLENISH_TIME_RANGE((byte) 14),

    /**
     * Invalid minimum quantity.
     */
    INVALID_MINIMUM_QUANTITY((byte) 15),

    /**
     * Invalid locate-required flag related to the order attributes.
     */
    INVALID_LOCATE_REQUIRED_FLAG((byte) 16),

    /**
     * Invalid time in force.
     */
    INVALID_TIME_IN_FORCE((byte) 17),

    /**
     * Order modification not permitted.
     */
    MODIFICATION_NOT_PERMITTED((byte) 18),

    /**
     * Invalid market participant identifier.
     */
    INVALID_MPID((byte) 19),

    /**
     * Invalid sender comp.
     */
    INVALID_SENDER_COMP((byte) 20),

    /**
     * Invalid 'Is Post Only' flag related to the order attributes.
     */
    INVALID_IS_POST_ONLY_FLAG((byte) 21),

    /**
     * Invalid expire time.
     */
    INVALID_EXPIRE_TIME((byte) 22),

    /**
     * Not permitted during the current trading session.
     */
    INVALID_FOR_TRADING_SESSION((byte) 23),

    /**
     * Not permitted during the current trading status.
     */
    INVALID_FOR_TRADING_STATUS((byte) 24),

    /**
     * Not permitted during the current symbol status.
     */
    INVALID_FOR_SYMBOL_STATUS((byte) 25),

    /**
     * Invalid 'Is ISO' flag related to the order attributes (ISO = Intermarket Sweep Order).
     */
    INVALID_IS_ISO_FLAG((byte) 26),

    /**
     * Trading is disabled for the MPID on this port based on port MPID settings configuration.
     */
    TRADING_DISABLED_FOR_MPID_ON_PORT((byte) 27),

    /**
     * Trading is restricted to test symbols only based on port settings configuration.
     */
    TRADING_DISABLED_FOR_NON_TEST_SYMBOLS((byte) 28),

    /**
     * Trading is disabled for the specified order capacity based on port settings configuration.
     */
    TRADING_DISABLED_FOR_ORDER_CAPACITY((byte) 29),

    /**
     * ISO (Intermarket Sweep Order) trading is disabled based on port settings configuration.
     */
    TRADING_DISABLED_FOR_ISO((byte) 30),

    /**
     * Order quantity exceeds the maximum shares limit configured in port settings.
     */
    MAXIMUM_ORDER_QUANTITY_BREACHED((byte) 31),

    /**
     * Limit price exceeds the maximum acceptable price for the Exchange.
     */
    MAXIMUM_PRICE_BREACHED((byte) 32),

    /**
     * Order notional value exceeds the maximum notional limit configured in port settings.
     */
    MAXIMUM_NOTIONAL_BREACHED((byte) 33),

    /**
     * Mass Cancel Request Id is invalid.
     */
    INVALID_MASS_CANCEL_REQUEST_ID((byte) 34),

    /**
     * Symbol is on the restricted list for this port/MPID based on port settings configuration.
     */
    SYMBOL_ON_RESTRICTED_LIST((byte) 35),

    /**
     * Order limit price is outside LULD (Limit Up-Limit Down) bands and port settings require rejection.
     */
    LULD_BAND_BREACHED((byte) 36),

    /**
     * Price does not conform to the minimum price variation (tick size).
     */
    INVALID_PRICE_INCREMENT((byte) 37),

    /**
     * Auction-Only orders for the Open and Close cannot be cancelled, modified, or replaced once the Band Window begins.
     */
    AUCTION_ORDER_NOT_CANCELABLE((byte) 38),

    /**
     * Order property is incompatible with an auction-classed order.
     */
    INVALID_FOR_AUCTION_ORDER((byte) 39),

    /**
     * A valid LULD price band is not available for the order's side; the order cannot be accepted.
     */
    INVALID_LULD((byte) 40);

    private static final MarketOrderRejectedReason[] BY_WIRE = new MarketOrderRejectedReason[256];

    static {
        for (MarketOrderRejectedReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    MarketOrderRejectedReason(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MarketOrderRejectedReason get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
