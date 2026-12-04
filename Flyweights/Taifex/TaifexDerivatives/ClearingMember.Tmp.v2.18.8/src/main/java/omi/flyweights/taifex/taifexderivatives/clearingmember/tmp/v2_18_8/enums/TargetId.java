package omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.enums;

/**
 * Target ID, naming the report this message carries and the line it is sent on.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TargetId {

    /**
     * Execution Report Including Head Office And Branch Offices In R 02 Format
     */
    EXECUTION_REPORT_INCLUDING_HEAD_OFFICE_AND_BRANCH_OFFICES_IN_R02_FORMAT((short) 3),

    /**
     * Fcm
     */
    FCM((short) 4),

    /**
     * Drop Copy In R 02 Format
     */
    DROP_COPY_IN_R02_FORMAT((short) 7),

    /**
     * Clearing Member Order And Execution In R 02 Format
     */
    CLEARING_MEMBER_ORDER_AND_EXECUTION_IN_R02_FORMAT((short) 8),

    /**
     * Clearing Member Execution In R 02 Format
     */
    CLEARING_MEMBER_EXECUTION_IN_R02_FORMAT((short) 9),

    /**
     * Execution Report Including Head Office And Branch Offices In R 32 Format
     */
    EXECUTION_REPORT_INCLUDING_HEAD_OFFICE_AND_BRANCH_OFFICES_IN_R32_FORMAT((short) 13),

    /**
     * Drop Copy In R 32 Format
     */
    DROP_COPY_IN_R32_FORMAT((short) 17),

    /**
     * Clearing Member Order And Execution In R 32 Format
     */
    CLEARING_MEMBER_ORDER_AND_EXECUTION_IN_R32_FORMAT((short) 18),

    /**
     * Clearing Member Execution In R 32 Format
     */
    CLEARING_MEMBER_EXECUTION_IN_R32_FORMAT((short) 19),

    /**
     * Execution Report Including Head Office And Branch Offices In R 06 Format
     */
    EXECUTION_REPORT_INCLUDING_HEAD_OFFICE_AND_BRANCH_OFFICES_IN_R06_FORMAT((short) 23);

    private static final TargetId[] BY_WIRE = new TargetId[256];

    static {
        for (TargetId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TargetId(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TargetId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
