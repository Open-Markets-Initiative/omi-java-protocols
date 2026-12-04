package omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

import java.util.Optional;

/**
 * Contra FIX Liquidity Role
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContraFixLiquidityRole {

    /**
     * Single Order
     */
    SINGLE_ORDER('R', "Single Order"),

    /**
     * Qcc Agency Order
     */
    QCC_AGENCY_ORDER('Q', "Qcc Agency Order"),

    /**
     * Qcc Contra Order
     */
    QCC_CONTRA_ORDER('Z', "Qcc Contra Order"),

    /**
     * Multileg Order
     */
    MULTILEG_ORDER('@', "Multileg Order"),

    /**
     * C Qcc Agency Order
     */
    C_QCC_AGENCY_ORDER('F', "C Qcc Agency Order"),

    /**
     * C Qcc Contra Order
     */
    C_QCC_CONTRA_ORDER('G', "C Qcc Contra Order"),

    /**
     * Qfo Initiator Order
     */
    QFO_INITIATOR_ORDER('A', "Qfo Initiator Order"),

    /**
     * Qfo Contra Order
     */
    QFO_CONTRA_ORDER('B', "Qfo Contra Order"),

    /**
     * C Qfo Initiator Order
     */
    C_QFO_INITIATOR_ORDER('C', "C Qfo Initiator Order"),

    /**
     * C Qfo Contra Order
     */
    C_QFO_CONTRA_ORDER('D', "C Qfo Contra Order"),

    /**
     * C 2 C Initiator Order
     */
    C2C_INITIATOR_ORDER('H', "C 2 C Initiator Order"),

    /**
     * C 2 C Contra Order
     */
    C2C_CONTRA_ORDER('I', "C 2 C Contra Order"),

    /**
     * C C 2 C Initiator Order
     */
    CC2C_INITIATOR_ORDER('J', "C C 2 C Initiator Order"),

    /**
     * C C 2 C Contra Order
     */
    CC2C_CONTRA_ORDER('K', "C C 2 C Contra Order"),

    /**
     * ‘ ‘ (space) – Not Applicable
     */
    NOT_APPLICABLE(' ', "\u2018 \u2018 (space) \u2013 Not Applicable"),

    /**
     * ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*', "\u2018*\u2019 (asterisk) = downgraded for older version");

    private final char wire;

    private final String description;

    ContraFixLiquidityRole(char wire, String description) {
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
    public static Optional<ContraFixLiquidityRole> fromWire(char wire) {
        return switch (wire) {
            case 'R' -> Optional.of(SINGLE_ORDER);
            case 'Q' -> Optional.of(QCC_AGENCY_ORDER);
            case 'Z' -> Optional.of(QCC_CONTRA_ORDER);
            case '@' -> Optional.of(MULTILEG_ORDER);
            case 'F' -> Optional.of(C_QCC_AGENCY_ORDER);
            case 'G' -> Optional.of(C_QCC_CONTRA_ORDER);
            case 'A' -> Optional.of(QFO_INITIATOR_ORDER);
            case 'B' -> Optional.of(QFO_CONTRA_ORDER);
            case 'C' -> Optional.of(C_QFO_INITIATOR_ORDER);
            case 'D' -> Optional.of(C_QFO_CONTRA_ORDER);
            case 'H' -> Optional.of(C2C_INITIATOR_ORDER);
            case 'I' -> Optional.of(C2C_CONTRA_ORDER);
            case 'J' -> Optional.of(CC2C_INITIATOR_ORDER);
            case 'K' -> Optional.of(CC2C_CONTRA_ORDER);
            case ' ' -> Optional.of(NOT_APPLICABLE);
            case '*' -> Optional.of(DOWNGRADED_FOR_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
