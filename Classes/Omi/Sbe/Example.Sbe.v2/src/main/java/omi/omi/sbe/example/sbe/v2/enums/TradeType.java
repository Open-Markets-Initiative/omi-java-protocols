package omi.omi.sbe.example.sbe.v2.enums;

import java.util.Optional;

/**
 * tradeType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeType {

    /**
     * The venue publishes no trade type (US consolidated tapes: see saleConditions).
     */
    UNSPECIFIED((short) 0, "The venue publishes no trade type (US consolidated tapes: see saleConditions)."),

    /**
     * Matched on the exchange's order book (HKEX 0, Automatch normal, Public Trade Type space).
     */
    REGULAR((short) 1, "Matched on the exchange's order book (HKEX 0, Automatch normal, Public Trade Type space)."),

    /**
     * Matched on the order book between orders of one broker (HKEX 100, Automatch internalized, Y).
     */
    INTERNALIZED((short) 2, "Matched on the order book between orders of one broker (HKEX 100, Automatch internalized, Y)."),

    /**
     * Matched in an auction (HKEX 103, Auction trade, U).
     */
    AUCTION((short) 3, "Matched in an auction (HKEX 103, Auction trade, U)."),

    /**
     * An odd-lot trade (HKEX 102, Odd-lot trade, D).
     */
    ODD_LOT((short) 4, "An odd-lot trade (HKEX 102, Odd-lot trade, D)."),

    /**
     * Reported off-exchange trade, both sides one broker (HKEX 101, Direct off-exchange, X).
     */
    OFF_EXCHANGE_DIRECT((short) 5, "Reported off-exchange trade, both sides one broker (HKEX 101, Direct off-exchange, X)."),

    /**
     * Reported off-exchange trade between two brokers (HKEX 22, Non-direct off-exchange, M).
     */
    OFF_EXCHANGE_NONDIRECT((short) 6, "Reported off-exchange trade between two brokers (HKEX 22, Non-direct off-exchange, M)."),

    /**
     * An off-exchange trade of a previous day reported late (HKEX 4, Late trade, P).
     */
    LATE_OFF_EXCHANGE((short) 7, "An off-exchange trade of a previous day reported late (HKEX 4, Late trade, P)."),

    /**
     * A trade made overseas (HKEX 104, Overseas trade).
     */
    OVERSEAS((short) 8, "A trade made overseas (HKEX 104, Overseas trade).");

    private final short wire;

    private final String description;

    TradeType(short wire, String description) {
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
    public static Optional<TradeType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(UNSPECIFIED);
            case 1 -> Optional.of(REGULAR);
            case 2 -> Optional.of(INTERNALIZED);
            case 3 -> Optional.of(AUCTION);
            case 4 -> Optional.of(ODD_LOT);
            case 5 -> Optional.of(OFF_EXCHANGE_DIRECT);
            case 6 -> Optional.of(OFF_EXCHANGE_NONDIRECT);
            case 7 -> Optional.of(LATE_OFF_EXCHANGE);
            case 8 -> Optional.of(OVERSEAS);
            default -> Optional.empty();
        };
    }
}
