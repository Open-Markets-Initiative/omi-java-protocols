package omi.miax.onyxfutures.expressinterface.fei.v1_3_a.enums;

import java.util.Optional;

/**
 * CTI Code values
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CtiCode {

    /**
     * Transactions initiated and executed by an individual Market Participant for his/her own account, for an account he/she controls, or for an account in which he/she has ownership or financial interest.
     */
    CTI_1('1', "Transactions initiated and executed by an individual Market Participant for his/her own account, for an account he/she controls, or for an account in which he/she has ownership or financial interest."),

    /**
     * Transactions executed for the proprietary account of a Clearing Member.
     */
    CTI_2('2', "Transactions executed for the proprietary account of a Clearing Member."),

    /**
     * Transactions where a Market Participant executes for the personal account of another Market Participant, for an account the other Market Participant controls or for an account in which the other Market Participant has ownership or financial interest.
     */
    CTI_3('3', "Transactions where a Market Participant executes for the personal account of another Market Participant, for an account the other Market Participant controls or for an account in which the other Market Participant has ownership or financial interest."),

    /**
     * Any transaction not meeting the definition of CTI 1, 2 or 3.
     */
    CTI_4('4', "Any transaction not meeting the definition of CTI 1, 2 or 3.");

    private final char wire;

    private final String description;

    CtiCode(char wire, String description) {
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
    public static Optional<CtiCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(CTI_1);
            case '2' -> Optional.of(CTI_2);
            case '3' -> Optional.of(CTI_3);
            case '4' -> Optional.of(CTI_4);
            default -> Optional.empty();
        };
    }
}
