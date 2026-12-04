package omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.enums;

import java.util.Optional;

/**
 * Application system code, naming the line the session joins.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ApCode {

    /**
     * Fcm Order Transaction
     */
    FCM_ORDER_TRANSACTION((short) 4, "Fcm Order Transaction"),

    /**
     * Fcm Condensed Version Order Transaction
     */
    FCM_CONDENSED_VERSION_ORDER_TRANSACTION((short) 6, "Fcm Condensed Version Order Transaction"),

    /**
     * Tmpdc Session
     */
    TMPDC_SESSION((short) 7, "Tmpdc Session"),

    /**
     * Clearing Member Order Transaction Report
     */
    CLEARING_MEMBER_ORDER_TRANSACTION_REPORT((short) 8, "Clearing Member Order Transaction Report");

    private final short wire;

    private final String description;

    ApCode(short wire, String description) {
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
    public static Optional<ApCode> fromWire(short wire) {
        return switch (wire) {
            case 4 -> Optional.of(FCM_ORDER_TRANSACTION);
            case 6 -> Optional.of(FCM_CONDENSED_VERSION_ORDER_TRANSACTION);
            case 7 -> Optional.of(TMPDC_SESSION);
            case 8 -> Optional.of(CLEARING_MEMBER_ORDER_TRANSACTION_REPORT);
            default -> Optional.empty();
        };
    }
}
