package omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.enums;

import java.util.Optional;

/**
 * Self-trade prevention setting applied to all quotes in the message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SelfTradeTypeU {

    /**
     * Use session configuration self-trade prevention setting
     */
    USE_SESSION_CONFIGURATION((short) 0, "Use session configuration self-trade prevention setting"),

    /**
     * No self-trade prevention
     */
    NO_SELF_TRADE_PREVENTION((short) 1, "No self-trade prevention"),

    /**
     * Cancel newest order
     */
    CANCEL_NEWEST((short) 2, "Cancel newest order"),

    /**
     * Cancel oldest order
     */
    CANCEL_OLDEST((short) 3, "Cancel oldest order"),

    /**
     * Cancel both orders
     */
    CANCEL_BOTH((short) 4, "Cancel both orders");

    private final short wire;

    private final String description;

    SelfTradeTypeU(short wire, String description) {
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
    public static Optional<SelfTradeTypeU> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(USE_SESSION_CONFIGURATION);
            case 1 -> Optional.of(NO_SELF_TRADE_PREVENTION);
            case 2 -> Optional.of(CANCEL_NEWEST);
            case 3 -> Optional.of(CANCEL_OLDEST);
            case 4 -> Optional.of(CANCEL_BOTH);
            default -> Optional.empty();
        };
    }
}
