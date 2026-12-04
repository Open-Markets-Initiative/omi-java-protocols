package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Reason for rejecting the Market Maker command
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RejectionCode {

    /**
     * Other
     */
    OTHER(99, "Other"),

    /**
     * Unknown Instrument
     */
    UNKNOWN_INSTRUMENT(1001, "Unknown Instrument"),

    /**
     * Market Maker Command may be submitted only by firm that is a Market Maker for the instrument
     */
    FIRM_NOT_AUTHORIZED_FOR_MM_COMMAND(1304, "Market Maker Command may be submitted only by firm that is a Market Maker for the instrument"),

    /**
     * Attempt to knock-out an instrument that is already in knocked-out state
     */
    INSTRUMENT_ALREADY_KNOCKED_OUT(1313, "Attempt to knock-out an instrument that is already in knocked-out state"),

    /**
     * Market Maker's attempt to revoke Market Operation's knock-out on an instrument
     */
    MM_CANNOT_REVOKE_MARKET_OPERATION_KNOCK_OUT(1314, "Market Maker's attempt to revoke Market Operation's knock-out on an instrument"),

    /**
     * Cannot knockout or revoke knockout for suspended instrument
     */
    KNOCK_OUT_OR_REVOKE_KNOCK_OUT_OPERATIONS_NOT_ALLOWED_DURING_INSTRUMENT_SUSPENSION(1315, "Cannot knockout or revoke knockout for suspended instrument"),

    /**
     * Revoke knockout cannot be submitted once knock-out barrier has been reached
     */
    REVOKE_KNOCK_OUT_OPERATIONS_NOT_ALLOWED_ONCE_BARRIER_IS_REACHED(1316, "Revoke knockout cannot be submitted once knock-out barrier has been reached"),

    /**
     * Market maker command not allowed for selected market model
     */
    MM_COMMAND_NOT_ALLOWED_FOR_SELECTED_MARKET_MODEL(1317, "Market maker command not allowed for selected market model"),

    /**
     * Revoke hybrid knockout command is not applicable for active instruments
     */
    REVOKE_KNOCK_OUT_OPERATIONS_NOT_ALLOWED_FOR_ACTIVE_INSTRUMENT(1318, "Revoke hybrid knockout command is not applicable for active instruments"),

    /**
     * BLOCK instrument cannot be put in hybrid knockout
     */
    REQUEST_NOT_ALLOWED_FOR_BLOCK_INSTRUMENT(2026, "BLOCK instrument cannot be put in hybrid knockout"),

    /**
     * CLOB instrument cannot be put in hybrid knockout
     */
    REQUEST_NOT_ALLOWED_FOR_CLOB_INSTRUMENT(2027, "CLOB instrument cannot be put in hybrid knockout"),

    /**
     * CROSS instrument cannot be put in hybrid knockout
     */
    REQUEST_NOT_ALLOWED_FOR_CROSS_INSTRUMENT(2028, "CROSS instrument cannot be put in hybrid knockout"),

    /**
     * Exchange Closed
     */
    EXCHANGE_CLOSED(3002, "Exchange Closed"),

    /**
     * Firm Not Authorized To Quote Instrument
     */
    FIRM_NOT_AUTHORIZED_TO_QUOTE_INSTRUMENT(3009, "Firm Not Authorized To Quote Instrument"),

    /**
     * Command Not Allowed In Current State
     */
    COMMAND_NOT_ALLOWED_IN_CURRENT_STATE(3020, "Command Not Allowed In Current State");

    private final int wire;

    private final String description;

    RejectionCode(int wire, String description) {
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
    public static Optional<RejectionCode> fromWire(int wire) {
        return switch (wire) {
            case 99 -> Optional.of(OTHER);
            case 1001 -> Optional.of(UNKNOWN_INSTRUMENT);
            case 1304 -> Optional.of(FIRM_NOT_AUTHORIZED_FOR_MM_COMMAND);
            case 1313 -> Optional.of(INSTRUMENT_ALREADY_KNOCKED_OUT);
            case 1314 -> Optional.of(MM_CANNOT_REVOKE_MARKET_OPERATION_KNOCK_OUT);
            case 1315 -> Optional.of(KNOCK_OUT_OR_REVOKE_KNOCK_OUT_OPERATIONS_NOT_ALLOWED_DURING_INSTRUMENT_SUSPENSION);
            case 1316 -> Optional.of(REVOKE_KNOCK_OUT_OPERATIONS_NOT_ALLOWED_ONCE_BARRIER_IS_REACHED);
            case 1317 -> Optional.of(MM_COMMAND_NOT_ALLOWED_FOR_SELECTED_MARKET_MODEL);
            case 1318 -> Optional.of(REVOKE_KNOCK_OUT_OPERATIONS_NOT_ALLOWED_FOR_ACTIVE_INSTRUMENT);
            case 2026 -> Optional.of(REQUEST_NOT_ALLOWED_FOR_BLOCK_INSTRUMENT);
            case 2027 -> Optional.of(REQUEST_NOT_ALLOWED_FOR_CLOB_INSTRUMENT);
            case 2028 -> Optional.of(REQUEST_NOT_ALLOWED_FOR_CROSS_INSTRUMENT);
            case 3002 -> Optional.of(EXCHANGE_CLOSED);
            case 3009 -> Optional.of(FIRM_NOT_AUTHORIZED_TO_QUOTE_INSTRUMENT);
            case 3020 -> Optional.of(COMMAND_NOT_ALLOWED_IN_CURRENT_STATE);
            default -> Optional.empty();
        };
    }
}
