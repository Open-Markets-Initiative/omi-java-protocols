package omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.enums;

import java.util.Optional;

/**
 * Target ID, naming the report this message carries and the line it is sent on.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TargetId {

    /**
     * Execution Report Including Head Office And Branch Offices In R 02 Format
     */
    EXECUTION_REPORT_INCLUDING_HEAD_OFFICE_AND_BRANCH_OFFICES_IN_R02_FORMAT((short) 3, "Execution Report Including Head Office And Branch Offices In R 02 Format"),

    /**
     * Fcm
     */
    FCM((short) 4, "Fcm"),

    /**
     * Drop Copy In R 02 Format
     */
    DROP_COPY_IN_R02_FORMAT((short) 7, "Drop Copy In R 02 Format"),

    /**
     * Clearing Member Order And Execution In R 02 Format
     */
    CLEARING_MEMBER_ORDER_AND_EXECUTION_IN_R02_FORMAT((short) 8, "Clearing Member Order And Execution In R 02 Format"),

    /**
     * Clearing Member Execution In R 02 Format
     */
    CLEARING_MEMBER_EXECUTION_IN_R02_FORMAT((short) 9, "Clearing Member Execution In R 02 Format"),

    /**
     * Execution Report Including Head Office And Branch Offices In R 32 Format
     */
    EXECUTION_REPORT_INCLUDING_HEAD_OFFICE_AND_BRANCH_OFFICES_IN_R32_FORMAT((short) 13, "Execution Report Including Head Office And Branch Offices In R 32 Format"),

    /**
     * Drop Copy In R 32 Format
     */
    DROP_COPY_IN_R32_FORMAT((short) 17, "Drop Copy In R 32 Format"),

    /**
     * Clearing Member Order And Execution In R 32 Format
     */
    CLEARING_MEMBER_ORDER_AND_EXECUTION_IN_R32_FORMAT((short) 18, "Clearing Member Order And Execution In R 32 Format"),

    /**
     * Clearing Member Execution In R 32 Format
     */
    CLEARING_MEMBER_EXECUTION_IN_R32_FORMAT((short) 19, "Clearing Member Execution In R 32 Format"),

    /**
     * Execution Report Including Head Office And Branch Offices In R 06 Format
     */
    EXECUTION_REPORT_INCLUDING_HEAD_OFFICE_AND_BRANCH_OFFICES_IN_R06_FORMAT((short) 23, "Execution Report Including Head Office And Branch Offices In R 06 Format");

    private final short wire;

    private final String description;

    TargetId(short wire, String description) {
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
    public static Optional<TargetId> fromWire(short wire) {
        return switch (wire) {
            case 3 -> Optional.of(EXECUTION_REPORT_INCLUDING_HEAD_OFFICE_AND_BRANCH_OFFICES_IN_R02_FORMAT);
            case 4 -> Optional.of(FCM);
            case 7 -> Optional.of(DROP_COPY_IN_R02_FORMAT);
            case 8 -> Optional.of(CLEARING_MEMBER_ORDER_AND_EXECUTION_IN_R02_FORMAT);
            case 9 -> Optional.of(CLEARING_MEMBER_EXECUTION_IN_R02_FORMAT);
            case 13 -> Optional.of(EXECUTION_REPORT_INCLUDING_HEAD_OFFICE_AND_BRANCH_OFFICES_IN_R32_FORMAT);
            case 17 -> Optional.of(DROP_COPY_IN_R32_FORMAT);
            case 18 -> Optional.of(CLEARING_MEMBER_ORDER_AND_EXECUTION_IN_R32_FORMAT);
            case 19 -> Optional.of(CLEARING_MEMBER_EXECUTION_IN_R32_FORMAT);
            case 23 -> Optional.of(EXECUTION_REPORT_INCLUDING_HEAD_OFFICE_AND_BRANCH_OFFICES_IN_R06_FORMAT);
            default -> Optional.empty();
        };
    }
}
