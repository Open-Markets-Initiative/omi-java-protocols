package omi.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.enums;

import java.util.Optional;

/**
 * status
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InstrumentStatus {

    /**
     * PRE_OPEN
     */
    PRE_OPEN((short) 1, "PRE_OPEN"),

    /**
     * PRE_OPEN_NO_CANCEL
     */
    PRE_OPEN_NO_CANCEL((short) 2, "PRE_OPEN_NO_CANCEL"),

    /**
     * READY_TO_TRADE
     */
    READY_TO_TRADE((short) 3, "READY_TO_TRADE"),

    /**
     * TRADING_HALT
     */
    TRADING_HALT((short) 4, "TRADING_HALT"),

    /**
     * CLOSE
     */
    CLOSE((short) 5, "CLOSE"),

    /**
     * POST_CLOSE
     */
    POST_CLOSE((short) 6, "POST_CLOSE"),

    /**
     * TRADING_PAUSE
     */
    TRADING_PAUSE((short) 7, "TRADING_PAUSE");

    private final short wire;

    private final String description;

    InstrumentStatus(short wire, String description) {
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
    public static Optional<InstrumentStatus> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(PRE_OPEN);
            case 2 -> Optional.of(PRE_OPEN_NO_CANCEL);
            case 3 -> Optional.of(READY_TO_TRADE);
            case 4 -> Optional.of(TRADING_HALT);
            case 5 -> Optional.of(CLOSE);
            case 6 -> Optional.of(POST_CLOSE);
            case 7 -> Optional.of(TRADING_PAUSE);
            default -> Optional.empty();
        };
    }
}
