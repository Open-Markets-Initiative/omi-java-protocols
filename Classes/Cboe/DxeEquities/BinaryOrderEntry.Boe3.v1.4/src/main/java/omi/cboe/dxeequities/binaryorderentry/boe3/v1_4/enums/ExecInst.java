package omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.enums;

import java.util.Optional;

/**
 * Execution instruction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecInst {

    /**
     * Peg buy to PBBO offer, peg sell to PBBO bid. Periodic Auction orders: far-touch peg, with offset specified in PegDifference
     */
    MARKET_PEG('P', "Peg buy to PBBO offer, peg sell to PBBO bid. Periodic Auction orders: far-touch peg, with offset specified in PegDifference"),

    /**
     * Peg buy to PBBO bid, peg sell to PBBO offer. Periodic Auction orders: near-touch peg, with offset specified in PegDifference
     */
    PRIMARY_PEG('R', "Peg buy to PBBO bid, peg sell to PBBO offer. Periodic Auction orders: near-touch peg, with offset specified in PegDifference"),

    /**
     * Peg to PBBO midpoint. Periodic Auction orders: peg to Cboe EBBO midpoint
     */
    MIDPOINT('M', "Peg to PBBO midpoint. Periodic Auction orders: peg to Cboe EBBO midpoint"),

    /**
     * Less aggressive of midpoint and 1 tick inside PBBO
     */
    ALTERNATE_MIDPOINT('L', "Less aggressive of midpoint and 1 tick inside PBBO"),

    /**
     * Periodic Auction orders: peg to Cboe EBBO midpoint but suspend order if primary market quote becomes one-sided or disappears
     */
    GUARDED_MIDPOINT('G', "Periodic Auction orders: peg to Cboe EBBO midpoint but suspend order if primary market quote becomes one-sided or disappears"),

    /**
     * NULL (0x00), no special handling
     */
    NO_SPECIAL_HANDLING('0', "NULL (0x00), no special handling");

    private final char wire;

    private final String description;

    ExecInst(char wire, String description) {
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
    public static Optional<ExecInst> fromWire(char wire) {
        return switch (wire) {
            case 'P' -> Optional.of(MARKET_PEG);
            case 'R' -> Optional.of(PRIMARY_PEG);
            case 'M' -> Optional.of(MIDPOINT);
            case 'L' -> Optional.of(ALTERNATE_MIDPOINT);
            case 'G' -> Optional.of(GUARDED_MIDPOINT);
            case '0' -> Optional.of(NO_SPECIAL_HANDLING);
            default -> Optional.empty();
        };
    }
}
