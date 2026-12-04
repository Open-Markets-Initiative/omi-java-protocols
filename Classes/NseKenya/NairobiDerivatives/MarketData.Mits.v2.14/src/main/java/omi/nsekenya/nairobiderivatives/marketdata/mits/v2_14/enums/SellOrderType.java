package omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

import java.util.Optional;

/**
 * Order Type (Table 8.3.3).
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SellOrderType {

    /**
     * Normal
     */
    NORMAL(0, "Normal"),

    /**
     * Take Or Kill
     */
    TAKE_OR_KILL(1, "Take Or Kill"),

    /**
     * Fill Or Kill
     */
    FILL_OR_KILL(2, "Fill Or Kill"),

    /**
     * Iceberg
     */
    ICEBERG(4, "Iceberg"),

    /**
     * Stop Order
     */
    STOP_ORDER(8, "Stop Order"),

    /**
     * At Best
     */
    AT_BEST(16, "At Best"),

    /**
     * All Or Nothing
     */
    ALL_OR_NOTHING(32, "All Or Nothing"),

    /**
     * Rebid
     */
    REBID(64, "Rebid"),

    /**
     * Close Order
     */
    CLOSE_ORDER(128, "Close Order"),

    /**
     * Reverse Take Or Kill
     */
    REVERSE_TAKE_OR_KILL(256, "Reverse Take Or Kill"),

    /**
     * Market Order Fill Or Kill
     */
    MARKET_ORDER_FILL_OR_KILL(512, "Market Order Fill Or Kill"),

    /**
     * Run Order
     */
    RUN_ORDER(1024, "Run Order"),

    /**
     * Cover Order
     */
    COVER_ORDER(2048, "Cover Order"),

    /**
     * Market Order Take Or Kill
     */
    MARKET_ORDER_TAKE_OR_KILL(4096, "Market Order Take Or Kill"),

    /**
     * Suspend Order
     */
    SUSPEND_ORDER(16384, "Suspend Order"),

    /**
     * Good Till Cancelled Order
     */
    GOOD_TILL_CANCELLED_ORDER(32768, "Good Till Cancelled Order");

    private final int wire;

    private final String description;

    SellOrderType(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<SellOrderType> fromWire(int wire) {
        return switch (wire) {
            case 0 -> Optional.of(NORMAL);
            case 1 -> Optional.of(TAKE_OR_KILL);
            case 2 -> Optional.of(FILL_OR_KILL);
            case 4 -> Optional.of(ICEBERG);
            case 8 -> Optional.of(STOP_ORDER);
            case 16 -> Optional.of(AT_BEST);
            case 32 -> Optional.of(ALL_OR_NOTHING);
            case 64 -> Optional.of(REBID);
            case 128 -> Optional.of(CLOSE_ORDER);
            case 256 -> Optional.of(REVERSE_TAKE_OR_KILL);
            case 512 -> Optional.of(MARKET_ORDER_FILL_OR_KILL);
            case 1024 -> Optional.of(RUN_ORDER);
            case 2048 -> Optional.of(COVER_ORDER);
            case 4096 -> Optional.of(MARKET_ORDER_TAKE_OR_KILL);
            case 16384 -> Optional.of(SUSPEND_ORDER);
            case 32768 -> Optional.of(GOOD_TILL_CANCELLED_ORDER);
            default -> Optional.empty();
        };
    }
}
