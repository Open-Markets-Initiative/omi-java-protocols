package omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums;

import java.util.Optional;

/**
 * Trade report business sub type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TrdSubType {

    /**
     * Unrestricted Share Transfer Or Not Applicable
     */
    UNRESTRICTED_SHARE_TRANSFER_OR_NOT_APPLICABLE(0, "Unrestricted Share Transfer Or Not Applicable"),

    /**
     * Restricted Share Transfer
     */
    RESTRICTED_SHARE_TRANSFER(1, "Restricted Share Transfer"),

    /**
     * Rollover Keeping Counterparty
     */
    ROLLOVER_KEEPING_COUNTERPARTY(10, "Rollover Keeping Counterparty"),

    /**
     * Rollover Changing Counterparty
     */
    ROLLOVER_CHANGING_COUNTERPARTY(11, "Rollover Changing Counterparty");

    private final int wire;

    private final String description;

    TrdSubType(int wire, String description) {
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
    public static Optional<TrdSubType> fromWire(int wire) {
        return switch (wire) {
            case 0 -> Optional.of(UNRESTRICTED_SHARE_TRANSFER_OR_NOT_APPLICABLE);
            case 1 -> Optional.of(RESTRICTED_SHARE_TRANSFER);
            case 10 -> Optional.of(ROLLOVER_KEEPING_COUNTERPARTY);
            case 11 -> Optional.of(ROLLOVER_CHANGING_COUNTERPARTY);
            default -> Optional.empty();
        };
    }
}
