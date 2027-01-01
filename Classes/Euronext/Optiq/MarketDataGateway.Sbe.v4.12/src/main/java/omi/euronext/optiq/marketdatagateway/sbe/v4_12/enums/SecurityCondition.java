package omi.euronext.optiq.marketdatagateway.sbe.v4_12.enums;

import java.util.Optional;

/**
 * securityCondition
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityCondition {

    /**
     * Normal
     */
    NORMAL('O', "Normal"),

    /**
     * Ex_Dividend
     */
    EX_DIVIDEND('D', "Ex_Dividend"),

    /**
     * Ex_Cap
     */
    EX_CAP('C', "Ex_Cap"),

    /**
     * Ex_Rights
     */
    EX_RIGHTS('R', "Ex_Rights"),

    /**
     * Ex_Entitlement
     */
    EX_ENTITLEMENT('E', "Ex_Entitlement"),

    /**
     * Dealings_temporarily_suspended
     */
    DEALINGS_TEMPORARILY_SUSPENDED('S', "Dealings_temporarily_suspended"),

    /**
     * Not_Listed
     */
    NOT_LISTED('N', "Not_Listed"),

    /**
     * securityCondition
     */
    NO_VALUE('0', "securityCondition");

    private final char wire;

    private final String description;

    SecurityCondition(char wire, String description) {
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
    public static Optional<SecurityCondition> fromWire(char wire) {
        return switch (wire) {
            case 'O' -> Optional.of(NORMAL);
            case 'D' -> Optional.of(EX_DIVIDEND);
            case 'C' -> Optional.of(EX_CAP);
            case 'R' -> Optional.of(EX_RIGHTS);
            case 'E' -> Optional.of(EX_ENTITLEMENT);
            case 'S' -> Optional.of(DEALINGS_TEMPORARILY_SUSPENDED);
            case 'N' -> Optional.of(NOT_LISTED);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
