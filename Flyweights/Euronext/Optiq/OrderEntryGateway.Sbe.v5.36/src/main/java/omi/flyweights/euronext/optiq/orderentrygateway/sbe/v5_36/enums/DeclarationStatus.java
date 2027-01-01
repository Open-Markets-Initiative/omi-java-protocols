package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_36.enums;

/**
 * declarationStatus
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DeclarationStatus {

    /**
     * New_Waiting_for_Counterparty_Confirmation
     */
    NEW_WAITING_FOR_COUNTERPARTY_CONFIRMATION((short) 1),

    /**
     * Confirmed_by_Counterparty
     */
    CONFIRMED_BY_COUNTERPARTY((short) 2),

    /**
     * Refused_by_Counterparty
     */
    REFUSED_BY_COUNTERPARTY((short) 3),

    /**
     * Pending_Cancellation
     */
    PENDING_CANCELLATION((short) 4),

    /**
     * Cancelled
     */
    CANCELLED((short) 5),

    /**
     * Time_Out
     */
    TIME_OUT((short) 6),

    /**
     * Filled
     */
    FILLED((short) 7),

    /**
     * Restated
     */
    RESTATED((short) 8),

    /**
     * Expiration_of_a_pending_declaration
     */
    EXPIRATION_OF_A_PENDING_DECLARATION((short) 9),

    /**
     * Elimination_of_a_pending_declaration
     */
    ELIMINATION_OF_A_PENDING_DECLARATION((short) 10),

    /**
     * Elimination_of_a_prematched_declaration_following_a_CE
     */
    ELIMINATION_OF_A_PREMATCHED_DECLARATION_FOLLOWING_A_CE((short) 11),

    /**
     * Elimination_of_a_prematched_declaration_by_MOC
     */
    ELIMINATION_OF_A_PREMATCHED_DECLARATION_BY_MOC((short) 12),

    /**
     * Pre_Matched
     */
    PRE_MATCHED((short) 13);

    private static final DeclarationStatus[] BY_WIRE = new DeclarationStatus[256];

    static {
        for (DeclarationStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    DeclarationStatus(short wire) {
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
    public static DeclarationStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
