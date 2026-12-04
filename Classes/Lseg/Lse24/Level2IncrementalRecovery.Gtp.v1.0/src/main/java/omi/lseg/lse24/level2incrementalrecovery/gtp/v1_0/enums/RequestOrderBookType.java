package omi.lseg.lse24.level2incrementalrecovery.gtp.v1_0.enums;

import java.util.Optional;

/**
 * Only considered if the Request Level is 0. If specified, only data related to the specified order book type is provided. If not specified, data for all available book types for the instrument are provided. For Recovery Type = 3 (Statistics) this has to be set to '0' = All.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RequestOrderBookType {

    /**
     * All Books
     */
    ALL_BOOKS((short) 0, "All Books"),

    /**
     * Firm Quote Book
     */
    FIRM_QUOTE_BOOK((short) 1, "Firm Quote Book"),

    /**
     * Off Book
     */
    OFF_BOOK((short) 2, "Off Book"),

    /**
     * Electronic Order Book
     */
    ELECTRONIC_ORDER_BOOK((short) 3, "Electronic Order Book"),

    /**
     * Private Rfq
     */
    PRIVATE_RFQ((short) 4, "Private Rfq");

    private final short wire;

    private final String description;

    RequestOrderBookType(short wire, String description) {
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
    public static Optional<RequestOrderBookType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(ALL_BOOKS);
            case 1 -> Optional.of(FIRM_QUOTE_BOOK);
            case 2 -> Optional.of(OFF_BOOK);
            case 3 -> Optional.of(ELECTRONIC_ORDER_BOOK);
            case 4 -> Optional.of(PRIVATE_RFQ);
            default -> Optional.empty();
        };
    }
}
