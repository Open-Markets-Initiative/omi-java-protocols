package omi.finra.trace.btds144a.dfi.v2_1.enums;

import java.util.Optional;

/**
 * Describes what event is happening on the specific security
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Action {

    /**
     * Trading Halt
     */
    TRADING_HALT('H', "Trading Halt"),

    /**
     * Trading Resumption
     */
    TRADING_RESUMPTION('R', "Trading Resumption");

    private final char wire;

    private final String description;

    Action(char wire, String description) {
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
    public static Optional<Action> fromWire(char wire) {
        return switch (wire) {
            case 'H' -> Optional.of(TRADING_HALT);
            case 'R' -> Optional.of(TRADING_RESUMPTION);
            default -> Optional.empty();
        };
    }
}
