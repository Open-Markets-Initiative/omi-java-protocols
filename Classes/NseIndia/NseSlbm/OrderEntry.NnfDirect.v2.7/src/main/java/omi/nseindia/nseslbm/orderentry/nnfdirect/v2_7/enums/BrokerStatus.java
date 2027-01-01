package omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums;

import java.util.Optional;

/**
 * Set to blank
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BrokerStatus {

    /**
     * Set to blank in the logon request
     */
    BLANK(' ', "Set to blank in the logon request"),

    /**
     * Suspended
     */
    SUSPENDED('S', "Suspended"),

    /**
     * Active
     */
    ACTIVE('A', "Active"),

    /**
     * Deactivated
     */
    DEACTIVATED('D', "Deactivated"),

    /**
     * Closeout
     */
    CLOSEOUT('C', "Closeout");

    private final char wire;

    private final String description;

    BrokerStatus(char wire, String description) {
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
    public static Optional<BrokerStatus> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(BLANK);
            case 'S' -> Optional.of(SUSPENDED);
            case 'A' -> Optional.of(ACTIVE);
            case 'D' -> Optional.of(DEACTIVATED);
            case 'C' -> Optional.of(CLOSEOUT);
            default -> Optional.empty();
        };
    }
}
