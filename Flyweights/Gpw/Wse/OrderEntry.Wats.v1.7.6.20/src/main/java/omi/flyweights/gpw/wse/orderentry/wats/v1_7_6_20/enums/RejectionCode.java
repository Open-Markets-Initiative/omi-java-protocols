package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Reason for rejecting the Market Maker command
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RejectionCode {

    /**
     * Other
     */
    OTHER(99),

    /**
     * Unknown Instrument
     */
    UNKNOWN_INSTRUMENT(1001),

    /**
     * Market Maker Command may be submitted only by firm that is a Market Maker for the instrument
     */
    FIRM_NOT_AUTHORIZED_FOR_MM_COMMAND(1304),

    /**
     * Attempt to knock-out an instrument that is already in knocked-out state
     */
    INSTRUMENT_ALREADY_KNOCKED_OUT(1313),

    /**
     * Market Maker's attempt to revoke Market Operation's knock-out on an instrument
     */
    MM_CANNOT_REVOKE_MARKET_OPERATION_KNOCK_OUT(1314),

    /**
     * Cannot knockout or revoke knockout for suspended instrument
     */
    KNOCK_OUT_OR_REVOKE_KNOCK_OUT_OPERATIONS_NOT_ALLOWED_DURING_INSTRUMENT_SUSPENSION(1315),

    /**
     * Revoke knockout cannot be submitted once knock-out barrier has been reached
     */
    REVOKE_KNOCK_OUT_OPERATIONS_NOT_ALLOWED_ONCE_BARRIER_IS_REACHED(1316),

    /**
     * Market maker command not allowed for selected market model
     */
    MM_COMMAND_NOT_ALLOWED_FOR_SELECTED_MARKET_MODEL(1317),

    /**
     * Revoke hybrid knockout command is not applicable for active instruments
     */
    REVOKE_KNOCK_OUT_OPERATIONS_NOT_ALLOWED_FOR_ACTIVE_INSTRUMENT(1318),

    /**
     * BLOCK instrument cannot be put in hybrid knockout
     */
    REQUEST_NOT_ALLOWED_FOR_BLOCK_INSTRUMENT(2026),

    /**
     * CLOB instrument cannot be put in hybrid knockout
     */
    REQUEST_NOT_ALLOWED_FOR_CLOB_INSTRUMENT(2027),

    /**
     * CROSS instrument cannot be put in hybrid knockout
     */
    REQUEST_NOT_ALLOWED_FOR_CROSS_INSTRUMENT(2028),

    /**
     * Exchange Closed
     */
    EXCHANGE_CLOSED(3002),

    /**
     * Firm Not Authorized To Quote Instrument
     */
    FIRM_NOT_AUTHORIZED_TO_QUOTE_INSTRUMENT(3009),

    /**
     * Command Not Allowed In Current State
     */
    COMMAND_NOT_ALLOWED_IN_CURRENT_STATE(3020);

    private static final RejectionCode[] VALUES = values();

    private final int wire;

    RejectionCode(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RejectionCode get(int wire) {
        for (RejectionCode value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
