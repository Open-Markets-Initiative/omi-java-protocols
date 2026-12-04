package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * Deal source
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DealSource {

    /**
     * Not set or not disseminated.
     */
    NOT_SET((short) 0),

    /**
     * Matched by system automatically.
     */
    MATCHED_BY_SYSTEM_AUTOMATICALLY((short) 1),

    /**
     * Matched outside exchange, different brokers, trade report.
     */
    MATCHED_OUTSIDE_EXCHANGE_DIFFERENT_BROKERS((short) 3),

    /**
     * Matched outside exchange, one broker, trade report, crossing.
     */
    MATCHED_OUTSIDE_EXCHANGE_ONE_BROKER((short) 5),

    /**
     * Standard Combination order matched against another combination order or against a single order by the exchange electronically.
     */
    STANDARD_COMBINATION_MATCHED((short) 7),

    /**
     * Trade matched in an auction.
     */
    TRADE_MATCHED_IN_AN_AUCTION((short) 20),

    /**
     * TMC order matched against another combination order or against a single order by the exchange electronically.
     */
    TMC_ORDER_MATCHED((short) 36),

    /**
     * Booked transaction, resulting from Unintentional Crossing Prevention.
     */
    BOOKED_UNINTENTIONAL_CROSSING_PREVENTION((short) 44),

    /**
     * Booked transaction, resulting from Unintentional Crossing Prevention during an auction.
     */
    BOOKED_UNINTENTIONAL_CROSSING_PREVENTION_AUCTION((short) 45),

    /**
     * Centre Point Preference Matching.
     */
    CENTRE_POINT_PREFERENCE_MATCHING((short) 46),

    /**
     * Executions in Centre Point.
     */
    EXECUTIONS_IN_CENTRE_POINT((short) 47),

    /**
     * Booked transaction in Centre Point, resulting from Unintentional Crossing Prevention.
     */
    BOOKED_CENTRE_POINT_UNINTENTIONAL_CROSSING_PREVENTION((short) 48),

    /**
     * Centre Point Any Price Block Trade.
     */
    CENTRE_POINT_ANY_PRICE_BLOCK_TRADE((short) 50),

    /**
     * Preference Centre Point Any Price Block Trade
     */
    PREFERENCE_CENTRE_POINT_ANY_PRICE_BLOCK_TRADE((short) 51),

    /**
     * Post Close Auto
     */
    POST_CLOSE_AUTO((short) 90),

    /**
     * Post Close Booked Transaction
     */
    POST_CLOSE_BOOKED_TRANSACTION((short) 91);

    private static final DealSource[] BY_WIRE = new DealSource[256];

    static {
        for (DealSource value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    DealSource(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static DealSource get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
