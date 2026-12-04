package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums;

/**
 * Provides the outcome reserved for the order that is the subject of the entry, modification, or cancellation: ‘ ’ = Put in the order book (having possibly been partially executed) A = Cancelled by the Trader C = Eliminated by the Circuit Breaker E = Order eliminated by the system F = Eliminated due to Wash Trade Prevention G = Cancelled by the Firm Supervisor (User Global Cancel) I = Eliminated on Participant disconnection M = Eliminated by MOD N = Eliminated due to Wash Trade Prevention in non-trading state Q = Eliminated due to Wash Trade Prevention against quote S = Put in the order book as Stop order T = Eliminated due to trade limit exceeded U = Eliminated due to unpriced leg W = Cancel pending X = Order executed in full (or partially and the remaining part could not be put in the order book) (FAK)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Status {

    /**
     * Put In The Order Book Having Possibly Been Partially Executed
     */
    PUT_IN_THE_ORDER_BOOK_HAVING_POSSIBLY_BEEN_PARTIALLY_EXECUTED(' '),

    /**
     * Cancelled By The Trader
     */
    CANCELLED_BY_THE_TRADER('A'),

    /**
     * Eliminated By The Circuit Breaker
     */
    ELIMINATED_BY_THE_CIRCUIT_BREAKER('C'),

    /**
     * Order Eliminated By The System
     */
    ORDER_ELIMINATED_BY_THE_SYSTEM('E'),

    /**
     * Eliminated Due To Wash Trade Prevention
     */
    ELIMINATED_DUE_TO_WASH_TRADE_PREVENTION('F'),

    /**
     * Cancelled By The Firm Supervisor User Global Cancel
     */
    CANCELLED_BY_THE_FIRM_SUPERVISOR_USER_GLOBAL_CANCEL('G'),

    /**
     * Eliminated On Participant Disconnection
     */
    ELIMINATED_ON_PARTICIPANT_DISCONNECTION('I'),

    /**
     * Eliminated By Mod
     */
    ELIMINATED_BY_MOD('M'),

    /**
     * Eliminated Due To Wash Trade Prevention In Non Trading State
     */
    ELIMINATED_DUE_TO_WASH_TRADE_PREVENTION_IN_NON_TRADING_STATE('N'),

    /**
     * Eliminated Due To Wash Trade Prevention Against Quote
     */
    ELIMINATED_DUE_TO_WASH_TRADE_PREVENTION_AGAINST_QUOTE('Q'),

    /**
     * Put In The Order Book As Stop Order
     */
    PUT_IN_THE_ORDER_BOOK_AS_STOP_ORDER('S'),

    /**
     * Eliminated Due To Trade Limit Exceeded
     */
    ELIMINATED_DUE_TO_TRADE_LIMIT_EXCEEDED('T'),

    /**
     * Eliminated Due To Unpriced Leg
     */
    ELIMINATED_DUE_TO_UNPRICED_LEG('U'),

    /**
     * Cancel Pending
     */
    CANCEL_PENDING('W'),

    /**
     * Order Executed In Full Or Partially And The Remaining Part Could Not Be Put In The Order Book Fak
     */
    ORDER_EXECUTED_IN_FULL_OR_PARTIALLY_AND_THE_REMAINING_PART_COULD_NOT_BE_PUT_IN_THE_ORDER_BOOK_FAK('X');

    private static final Status[] BY_WIRE = new Status[256];

    static {
        for (Status value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Status(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static Status get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
