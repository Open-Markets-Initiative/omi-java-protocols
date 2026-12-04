package omi.gpw.wse.quotes.xdp.v6_8.enums;

import java.util.Optional;

/**
 * The type of this message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * A Quotes &amp; BBO5 message indicates the modification of one or more of the N best limits (N being the number of limits disseminated for the given exchange 1 ) for an instrument and, during the Pre-Opening phase, the modification of the "market summary" for the instrument
     */
    QUOTES_AND_BBO_5_MESSAGE(140, "A Quotes & BBO5 message indicates the modification of one or more of the N best limits (N being the number of limits disseminated for the given exchange 1 ) for an instrument and, during the Pre-Opening phase, the modification of the \"market summary\" for the instrument"),

    /**
     * The Indication of Interest message disseminates an indication of interest for a given instrument to all participants
     */
    INDICATION_OF_INTEREST_MESSAGE(142, "The Indication of Interest message disseminates an indication of interest for a given instrument to all participants");

    private final int wire;

    private final String description;

    MessageType(int wire, String description) {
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
    public static Optional<MessageType> fromWire(int wire) {
        return switch (wire) {
            case 140 -> Optional.of(QUOTES_AND_BBO_5_MESSAGE);
            case 142 -> Optional.of(INDICATION_OF_INTEREST_MESSAGE);
            default -> Optional.empty();
        };
    }
}
