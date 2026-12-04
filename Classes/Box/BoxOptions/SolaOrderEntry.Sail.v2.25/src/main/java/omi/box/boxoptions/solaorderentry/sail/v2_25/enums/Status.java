package omi.box.boxoptions.solaorderentry.sail.v2_25.enums;

import java.util.Optional;

/**
 * Provides the Participant with the outcome reserved for the order that is the subject of the entry, modification, or cancellation. " ": Order put in the Order Book (having possibly been partially executed) A: Order cancelled by the trader or at the end of the exposition phase B: Order has been eliminated by the trading system due to invalid out of limits price D: The order is a 'Directed/Routed Order' and has been received by ExecutingParticipant E: The order has been eliminated by the trading system G: Cancelled By Supervisor I: Session Order has been cancelled when the Participant closes or loses his connection to the SOLA trading system J: Eliminated Due To Maximum Nb Triggers Limit Exceeded K: Eliminated Due To Trade Activity Limit Exceeded L: Order has been sent to the away exchange M: Cancelled by the BOX Market Operations Center (MOC) O: Eliminated Due To Drill Through Protection P: Order is being exposed R: Order is eliminated due to trading restriction T: Eliminated Due To Trade Limit Exceeded W: Cancel Pending X: Order executed in full (or partially and the remaining part could not be put in the Order Book) (Fill &amp; Kill) The guide states no width for this type. One character is inferred from the values it states, each of which is one character wide.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Status {

    /**
     * Order Cancelled By The Trader Or At The End Of The Exposition Phase
     */
    ORDER_CANCELLED_BY_THE_TRADER_OR_AT_THE_END_OF_THE_EXPOSITION_PHASE('A', "Order Cancelled By The Trader Or At The End Of The Exposition Phase"),

    /**
     * Order Has Been Eliminated By The Trading System Due To Invalid Out Of Limits Price
     */
    ORDER_HAS_BEEN_ELIMINATED_BY_THE_TRADING_SYSTEM_DUE_TO_INVALID_OUT_OF_LIMITS_PRICE('B', "Order Has Been Eliminated By The Trading System Due To Invalid Out Of Limits Price"),

    /**
     * The Order Is A Directed Routed Order And Has Been Received By Executing Participant
     */
    THE_ORDER_IS_A_DIRECTED_ROUTED_ORDER_AND_HAS_BEEN_RECEIVED_BY_EXECUTING_PARTICIPANT('D', "The Order Is A Directed Routed Order And Has Been Received By Executing Participant"),

    /**
     * The Order Has Been Eliminated By The Trading System
     */
    THE_ORDER_HAS_BEEN_ELIMINATED_BY_THE_TRADING_SYSTEM('E', "The Order Has Been Eliminated By The Trading System"),

    /**
     * Cancelled By Supervisor
     */
    CANCELLED_BY_SUPERVISOR('G', "Cancelled By Supervisor"),

    /**
     * Session Order Has Been Cancelled When The Participant Closes Or Loses His Connection To The Sola Trading System
     */
    SESSION_ORDER_HAS_BEEN_CANCELLED_WHEN_THE_PARTICIPANT_CLOSES_OR_LOSES_HIS_CONNECTION_TO_THE_SOLA_TRADING_SYSTEM('I', "Session Order Has Been Cancelled When The Participant Closes Or Loses His Connection To The Sola Trading System"),

    /**
     * Eliminated Due To Maximum Nb Triggers Limit Exceeded
     */
    ELIMINATED_DUE_TO_MAXIMUM_NB_TRIGGERS_LIMIT_EXCEEDED('J', "Eliminated Due To Maximum Nb Triggers Limit Exceeded"),

    /**
     * Eliminated Due To Trade Activity Limit Exceeded
     */
    ELIMINATED_DUE_TO_TRADE_ACTIVITY_LIMIT_EXCEEDED('K', "Eliminated Due To Trade Activity Limit Exceeded"),

    /**
     * Order Has Been Sent To The Away Exchange
     */
    ORDER_HAS_BEEN_SENT_TO_THE_AWAY_EXCHANGE('L', "Order Has Been Sent To The Away Exchange"),

    /**
     * Cancelled By The Box Market Operations Center Moc
     */
    CANCELLED_BY_THE_BOX_MARKET_OPERATIONS_CENTER_MOC('M', "Cancelled By The Box Market Operations Center Moc"),

    /**
     * Eliminated Due To Drill Through Protection
     */
    ELIMINATED_DUE_TO_DRILL_THROUGH_PROTECTION('O', "Eliminated Due To Drill Through Protection"),

    /**
     * Order Is Being Exposed
     */
    ORDER_IS_BEING_EXPOSED('P', "Order Is Being Exposed"),

    /**
     * Order Is Eliminated Due To Trading Restriction
     */
    ORDER_IS_ELIMINATED_DUE_TO_TRADING_RESTRICTION('R', "Order Is Eliminated Due To Trading Restriction"),

    /**
     * Eliminated Due To Trade Limit Exceeded
     */
    ELIMINATED_DUE_TO_TRADE_LIMIT_EXCEEDED('T', "Eliminated Due To Trade Limit Exceeded"),

    /**
     * Cancel Pending
     */
    CANCEL_PENDING('W', "Cancel Pending"),

    /**
     * Order Executed In Full Or Partially And The Remaining Part Could Not Be Put In The Order Book Fill Kill The Guide States No Width For This Type One Character Is Inferred From The Values It States Each Of Which Is One Character Wide
     */
    ORDER_EXECUTED_IN_FULL_OR_PARTIALLY_AND_THE_REMAINING_PART_COULD_NOT_BE_PUT_IN_THE_ORDER_BOOK_FILL_KILL_THE_GUIDE_STATES_NO_WIDTH_FOR_THIS_TYPE_ONE_CHARACTER_IS_INFERRED_FROM_THE_VALUES_IT_STATES_EACH_OF_WHICH_IS_ONE_CHARACTER_WIDE('X', "Order Executed In Full Or Partially And The Remaining Part Could Not Be Put In The Order Book Fill Kill The Guide States No Width For This Type One Character Is Inferred From The Values It States Each Of Which Is One Character Wide");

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
            case 'A' -> Optional.of(ORDER_CANCELLED_BY_THE_TRADER_OR_AT_THE_END_OF_THE_EXPOSITION_PHASE);
            case 'B' -> Optional.of(ORDER_HAS_BEEN_ELIMINATED_BY_THE_TRADING_SYSTEM_DUE_TO_INVALID_OUT_OF_LIMITS_PRICE);
            case 'D' -> Optional.of(THE_ORDER_IS_A_DIRECTED_ROUTED_ORDER_AND_HAS_BEEN_RECEIVED_BY_EXECUTING_PARTICIPANT);
            case 'E' -> Optional.of(THE_ORDER_HAS_BEEN_ELIMINATED_BY_THE_TRADING_SYSTEM);
            case 'G' -> Optional.of(CANCELLED_BY_SUPERVISOR);
            case 'I' -> Optional.of(SESSION_ORDER_HAS_BEEN_CANCELLED_WHEN_THE_PARTICIPANT_CLOSES_OR_LOSES_HIS_CONNECTION_TO_THE_SOLA_TRADING_SYSTEM);
            case 'J' -> Optional.of(ELIMINATED_DUE_TO_MAXIMUM_NB_TRIGGERS_LIMIT_EXCEEDED);
            case 'K' -> Optional.of(ELIMINATED_DUE_TO_TRADE_ACTIVITY_LIMIT_EXCEEDED);
            case 'L' -> Optional.of(ORDER_HAS_BEEN_SENT_TO_THE_AWAY_EXCHANGE);
            case 'M' -> Optional.of(CANCELLED_BY_THE_BOX_MARKET_OPERATIONS_CENTER_MOC);
            case 'O' -> Optional.of(ELIMINATED_DUE_TO_DRILL_THROUGH_PROTECTION);
            case 'P' -> Optional.of(ORDER_IS_BEING_EXPOSED);
            case 'R' -> Optional.of(ORDER_IS_ELIMINATED_DUE_TO_TRADING_RESTRICTION);
            case 'T' -> Optional.of(ELIMINATED_DUE_TO_TRADE_LIMIT_EXCEEDED);
            case 'W' -> Optional.of(CANCEL_PENDING);
            case 'X' -> Optional.of(ORDER_EXECUTED_IN_FULL_OR_PARTIALLY_AND_THE_REMAINING_PART_COULD_NOT_BE_PUT_IN_THE_ORDER_BOOK_FILL_KILL_THE_GUIDE_STATES_NO_WIDTH_FOR_THIS_TYPE_ONE_CHARACTER_IS_INFERRED_FROM_THE_VALUES_IT_STATES_EACH_OF_WHICH_IS_ONE_CHARACTER_WIDE);
            default -> Optional.empty();
        };
    }
}
