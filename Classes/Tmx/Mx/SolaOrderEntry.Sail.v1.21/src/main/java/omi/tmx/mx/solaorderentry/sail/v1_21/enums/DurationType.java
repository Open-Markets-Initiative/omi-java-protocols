package omi.tmx.mx.solaorderentry.sail.v1_21.enums;

import java.util.Optional;

/**
 * Indicates the order validity duration: D = Valid until GTD date (GTD) E = Immediate order, cannot be booked (FAK) F = Valid until Instrument expiration (GTC) J = Valid for the current Day only (Day) P = Valid during current pre-opening W = While Connected
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DurationType {

    /**
     * Valid Until Gtd Date Gtd
     */
    GOOD_TILL_DATE('D', "Valid Until Gtd Date Gtd"),

    /**
     * Immediate Order Cannot Be Booked Fak
     */
    FILL_AND_KILL('E', "Immediate Order Cannot Be Booked Fak"),

    /**
     * Valid Until Instrument Expiration Gtc
     */
    GOOD_TILL_CANCEL('F', "Valid Until Instrument Expiration Gtc"),

    /**
     * Valid For The Current Day Only Day
     */
    DAY('J', "Valid For The Current Day Only Day"),

    /**
     * Valid During Current Pre Opening
     */
    PRE_OPENING('P', "Valid During Current Pre Opening"),

    /**
     * While Connected
     */
    WHILE_CONNECTED('W', "While Connected");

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
            case 'D' -> Optional.of(GOOD_TILL_DATE);
            case 'E' -> Optional.of(FILL_AND_KILL);
            case 'F' -> Optional.of(GOOD_TILL_CANCEL);
            case 'J' -> Optional.of(DAY);
            case 'P' -> Optional.of(PRE_OPENING);
            case 'W' -> Optional.of(WHILE_CONNECTED);
            default -> Optional.empty();
        };
    }
}
