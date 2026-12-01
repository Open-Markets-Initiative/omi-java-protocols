package omi.ice.icefutures.bgw.sbe.v7_0.enums;

import java.util.Optional;

/**
 * allocHandlInst
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AllocHandlInst {

    /**
     * Average price transaction
     */
    APT('A', "Average price transaction"),

    /**
     * Give up
     */
    G('G', "Give up"),

    /**
     * allocHandlInst
     */
    NO_VALUE('0', "allocHandlInst");

    private final char wire;

    private final String description;

    AllocHandlInst(char wire, String description) {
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
    public static Optional<AllocHandlInst> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(APT);
            case 'G' -> Optional.of(G);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
