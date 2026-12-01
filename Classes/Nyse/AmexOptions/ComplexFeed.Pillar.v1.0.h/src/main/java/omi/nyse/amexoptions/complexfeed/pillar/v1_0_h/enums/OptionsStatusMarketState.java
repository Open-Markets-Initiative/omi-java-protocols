package omi.nyse.amexoptions.complexfeed.pillar.v1_0_h.enums;

import java.util.Optional;

/**
 * The current Market State.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OptionsStatusMarketState {

    /**
     * Pre Opening
     */
    PRE_OPENING('P', "Pre Opening"),

    /**
     * Core Session
     */
    CORE_SESSION('O', "Core Session"),

    /**
     * Closed
     */
    CLOSED('X', "Closed"),

    /**
     * Early Session Eth Eligible Only
     */
    EARLY_SESSION_ETH_ELIGIBLE_ONLY('E', "Early Session Eth Eligible Only"),

    /**
     * Late Session Eth Eligible Only
     */
    LATE_SESSION_ETH_ELIGIBLE_ONLY('L', "Late Session Eth Eligible Only");

    private final char wire;

    private final String description;

    OptionsStatusMarketState(char wire, String description) {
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
    public static Optional<OptionsStatusMarketState> fromWire(char wire) {
        return switch (wire) {
            case 'P' -> Optional.of(PRE_OPENING);
            case 'O' -> Optional.of(CORE_SESSION);
            case 'X' -> Optional.of(CLOSED);
            case 'E' -> Optional.of(EARLY_SESSION_ETH_ELIGIBLE_ONLY);
            case 'L' -> Optional.of(LATE_SESSION_ETH_ELIGIBLE_ONLY);
            default -> Optional.empty();
        };
    }
}
