package omi.moex.spectra.orderentry.twime.v9_12_0.enums;

import java.util.Optional;

/**
 * TradSesEvent
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradSesEvent {

    /**
     * SessionDataReady
     */
    SESSION_DATA_READY((short) 101, "SessionDataReady"),

    /**
     * ClearingStarted
     */
    CLEARING_STARTED((short) 105, "ClearingStarted"),

    /**
     * ExtensionOfLimitsFinished
     */
    EXTENSION_OF_LIMITS_FINISHED((short) 106, "ExtensionOfLimitsFinished"),

    /**
     * BrokerRecalcFinished
     */
    BROKER_RECALC_FINISHED((short) 108, "BrokerRecalcFinished"),

    /**
     * AuctionFinished
     */
    AUCTION_FINISHED((short) 122, "AuctionFinished"),

    /**
     * AuctionCollectOrderStarted
     */
    AUCTION_COLLECT_ORDER_STARTED((short) 123, "AuctionCollectOrderStarted"),

    /**
     * AuctionCollectOrderFinished
     */
    AUCTION_COLLECT_ORDER_FINISHED((short) 124, "AuctionCollectOrderFinished");

    private final short wire;

    private final String description;

    TradSesEvent(short wire, String description) {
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
    public static Optional<TradSesEvent> fromWire(short wire) {
        return switch (wire) {
            case 101 -> Optional.of(SESSION_DATA_READY);
            case 105 -> Optional.of(CLEARING_STARTED);
            case 106 -> Optional.of(EXTENSION_OF_LIMITS_FINISHED);
            case 108 -> Optional.of(BROKER_RECALC_FINISHED);
            case 122 -> Optional.of(AUCTION_FINISHED);
            case 123 -> Optional.of(AUCTION_COLLECT_ORDER_STARTED);
            case 124 -> Optional.of(AUCTION_COLLECT_ORDER_FINISHED);
            default -> Optional.empty();
        };
    }
}
