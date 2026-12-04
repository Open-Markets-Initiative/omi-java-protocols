package omi.box.boxoptions.solaorderentry.sail.v2_25.enums;

import java.util.Optional;

/**
 * A: Auction or Kill D: Order is Valid until GTD date (GTD) E: Immediate order, cannot be booked (FAK) F: Valid until instrument expiration (GTC) J: Valid for the current Day only (Day) W: Valid for the current session order only
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DurationType {

    /**
     * Auction Or Kill
     */
    AUCTION_OR_KILL('A', "Auction Or Kill"),

    /**
     * Order Is Valid Until Gtd Date Gtd
     */
    ORDER_IS_VALID_UNTIL_GTD_DATE_GTD('D', "Order Is Valid Until Gtd Date Gtd"),

    /**
     * Immediate Order Cannot Be Booked Fak
     */
    IMMEDIATE_ORDER_CANNOT_BE_BOOKED_FAK('E', "Immediate Order Cannot Be Booked Fak"),

    /**
     * Valid Until Instrument Expiration Gtc
     */
    VALID_UNTIL_INSTRUMENT_EXPIRATION_GTC('F', "Valid Until Instrument Expiration Gtc"),

    /**
     * Valid For The Current Day Only Day
     */
    VALID_FOR_THE_CURRENT_DAY_ONLY_DAY('J', "Valid For The Current Day Only Day"),

    /**
     * Valid For The Current Session Order Only
     */
    VALID_FOR_THE_CURRENT_SESSION_ORDER_ONLY('W', "Valid For The Current Session Order Only");

    private final char wire;

    private final String description;

    DurationType(char wire, String description) {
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
    public static Optional<DurationType> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(AUCTION_OR_KILL);
            case 'D' -> Optional.of(ORDER_IS_VALID_UNTIL_GTD_DATE_GTD);
            case 'E' -> Optional.of(IMMEDIATE_ORDER_CANNOT_BE_BOOKED_FAK);
            case 'F' -> Optional.of(VALID_UNTIL_INSTRUMENT_EXPIRATION_GTC);
            case 'J' -> Optional.of(VALID_FOR_THE_CURRENT_DAY_ONLY_DAY);
            case 'W' -> Optional.of(VALID_FOR_THE_CURRENT_SESSION_ORDER_ONLY);
            default -> Optional.empty();
        };
    }
}
