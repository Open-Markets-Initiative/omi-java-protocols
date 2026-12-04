package omi.athex.athexderivatives.realtime.ids.v5_2.enums;

import java.util.Optional;

/**
 * The Instrument's trading phase
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PhaseId {

    /**
     * Start Phase, sent when an instrument cannot enter any of the listed trading phases
     */
    START_PHASE(' ', "Start Phase, sent when an instrument cannot enter any of the listed trading phases"),

    /**
     * Pre-Call
     */
    PRE_CALL('P', "Pre-Call"),

    /**
     * Continuous
     */
    CONTINUOUS('T', "Continuous"),

    /**
     * Phase where the ATC Orders are released in Order Book
     */
    ATC_ORDERS_RELEASED('A', "Phase where the ATC Orders are released in Order Book"),

    /**
     * Closing Price Trading
     */
    CLOSING_PRICE_TRADING('C', "Closing Price Trading"),

    /**
     * Stop, which applies only to instruments traded through Call-Auctions and signals the conclusion of the Auction's opening
     */
    STOP('S', "Stop, which applies only to instruments traded through Call-Auctions and signals the conclusion of the Auction's opening");

    private final char wire;

    private final String description;

    PhaseId(char wire, String description) {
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
    public static Optional<PhaseId> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(START_PHASE);
            case 'P' -> Optional.of(PRE_CALL);
            case 'T' -> Optional.of(CONTINUOUS);
            case 'A' -> Optional.of(ATC_ORDERS_RELEASED);
            case 'C' -> Optional.of(CLOSING_PRICE_TRADING);
            case 'S' -> Optional.of(STOP);
            default -> Optional.empty();
        };
    }
}
