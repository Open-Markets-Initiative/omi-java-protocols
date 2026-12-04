package omi.tmx.mx.solaorderentry.sail.v1_21.enums;

import java.util.Optional;

/**
 * Provides the outcome reserved for the order that is the subject of the entry, modification, or cancellation: ‘ ’ = Put in the order book (having possibly been partially executed) A = Cancelled by the Trader C = Eliminated by the Circuit Breaker E = Order eliminated by the system F = Eliminated due to Wash Trade Prevention G = Cancelled by the Firm Supervisor (User Global Cancel) I = Eliminated on Participant disconnection M = Eliminated by MOD N = Eliminated due to Wash Trade Prevention in non-trading state Q = Eliminated due to Wash Trade Prevention against quote S = Put in the order book as Stop order T = Eliminated due to trade limit exceeded U = Eliminated due to unpriced leg W = Cancel pending X = Order executed in full (or partially and the remaining part could not be put in the order book) (FAK)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Status {

    /**
     * Put In The Order Book Having Possibly Been Partially Executed
     */
    PUT_IN_THE_ORDER_BOOK_HAVING_POSSIBLY_BEEN_PARTIALLY_EXECUTED(' ', "Put In The Order Book Having Possibly Been Partially Executed"),

    /**
     * Cancelled By The Trader
     */
    CANCELLED_BY_THE_TRADER('A', "Cancelled By The Trader"),

    /**
     * Eliminated By The Circuit Breaker
     */
    ELIMINATED_BY_THE_CIRCUIT_BREAKER('C', "Eliminated By The Circuit Breaker"),

    /**
     * Order Eliminated By The System
     */
    ORDER_ELIMINATED_BY_THE_SYSTEM('E', "Order Eliminated By The System"),

    /**
     * Eliminated Due To Wash Trade Prevention
     */
    ELIMINATED_DUE_TO_WASH_TRADE_PREVENTION('F', "Eliminated Due To Wash Trade Prevention"),

    /**
     * Cancelled By The Firm Supervisor User Global Cancel
     */
    CANCELLED_BY_THE_FIRM_SUPERVISOR_USER_GLOBAL_CANCEL('G', "Cancelled By The Firm Supervisor User Global Cancel"),

    /**
     * Eliminated On Participant Disconnection
     */
    ELIMINATED_ON_PARTICIPANT_DISCONNECTION('I', "Eliminated On Participant Disconnection"),

    /**
     * Eliminated By Mod
     */
    ELIMINATED_BY_MOD('M', "Eliminated By Mod"),

    /**
     * Eliminated Due To Wash Trade Prevention In Non Trading State
     */
    ELIMINATED_DUE_TO_WASH_TRADE_PREVENTION_IN_NON_TRADING_STATE('N', "Eliminated Due To Wash Trade Prevention In Non Trading State"),

    /**
     * Eliminated Due To Wash Trade Prevention Against Quote
     */
    ELIMINATED_DUE_TO_WASH_TRADE_PREVENTION_AGAINST_QUOTE('Q', "Eliminated Due To Wash Trade Prevention Against Quote"),

    /**
     * Put In The Order Book As Stop Order
     */
    PUT_IN_THE_ORDER_BOOK_AS_STOP_ORDER('S', "Put In The Order Book As Stop Order"),

    /**
     * Eliminated Due To Trade Limit Exceeded
     */
    ELIMINATED_DUE_TO_TRADE_LIMIT_EXCEEDED('T', "Eliminated Due To Trade Limit Exceeded"),

    /**
     * Eliminated Due To Unpriced Leg
     */
    ELIMINATED_DUE_TO_UNPRICED_LEG('U', "Eliminated Due To Unpriced Leg"),

    /**
     * Cancel Pending
     */
    CANCEL_PENDING('W', "Cancel Pending"),

    /**
     * Order Executed In Full Or Partially And The Remaining Part Could Not Be Put In The Order Book Fak
     */
    ORDER_EXECUTED_IN_FULL_OR_PARTIALLY_AND_THE_REMAINING_PART_COULD_NOT_BE_PUT_IN_THE_ORDER_BOOK_FAK('X', "Order Executed In Full Or Partially And The Remaining Part Could Not Be Put In The Order Book Fak");

    private final char wire;

    private final String description;

    Status(char wire, String description) {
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
    public static Optional<Status> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(PUT_IN_THE_ORDER_BOOK_HAVING_POSSIBLY_BEEN_PARTIALLY_EXECUTED);
            case 'A' -> Optional.of(CANCELLED_BY_THE_TRADER);
            case 'C' -> Optional.of(ELIMINATED_BY_THE_CIRCUIT_BREAKER);
            case 'E' -> Optional.of(ORDER_ELIMINATED_BY_THE_SYSTEM);
            case 'F' -> Optional.of(ELIMINATED_DUE_TO_WASH_TRADE_PREVENTION);
            case 'G' -> Optional.of(CANCELLED_BY_THE_FIRM_SUPERVISOR_USER_GLOBAL_CANCEL);
            case 'I' -> Optional.of(ELIMINATED_ON_PARTICIPANT_DISCONNECTION);
            case 'M' -> Optional.of(ELIMINATED_BY_MOD);
            case 'N' -> Optional.of(ELIMINATED_DUE_TO_WASH_TRADE_PREVENTION_IN_NON_TRADING_STATE);
            case 'Q' -> Optional.of(ELIMINATED_DUE_TO_WASH_TRADE_PREVENTION_AGAINST_QUOTE);
            case 'S' -> Optional.of(PUT_IN_THE_ORDER_BOOK_AS_STOP_ORDER);
            case 'T' -> Optional.of(ELIMINATED_DUE_TO_TRADE_LIMIT_EXCEEDED);
            case 'U' -> Optional.of(ELIMINATED_DUE_TO_UNPRICED_LEG);
            case 'W' -> Optional.of(CANCEL_PENDING);
            case 'X' -> Optional.of(ORDER_EXECUTED_IN_FULL_OR_PARTIALLY_AND_THE_REMAINING_PART_COULD_NOT_BE_PUT_IN_THE_ORDER_BOOK_FAK);
            default -> Optional.empty();
        };
    }
}
