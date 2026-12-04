package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_64.enums;

/**
 * instrumentState
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InstrumentState {

    /**
     * Scheduled
     */
    SCHEDULED((short) 1),

    /**
     * Suspended_due_to_Underlying
     */
    SUSPENDEDDUETO_UNDERLYING((short) 2),

    /**
     * Suspended_KOBI
     */
    SUSPENDED_KOBI((short) 3),

    /**
     * Suspended_KOBE
     */
    SUSPENDED_KOBE((short) 4),

    /**
     * Suspended_New_Listing
     */
    SUSPENDED_NEW_LISTING((short) 5),

    /**
     * Suspended_by_MO
     */
    SUSPENDEDBY_MO((short) 6),

    /**
     * Suspended_Technical
     */
    SUSPENDED_TECHNICAL((short) 7),

    /**
     * Reserved_Dynamic_Collars
     */
    RESERVED_DYNAMIC_COLLARS((short) 8),

    /**
     * Reserved_Static_Collars
     */
    RESERVED_STATIC_COLLARS((short) 9),

    /**
     * Reserved_Waiting_For_LP
     */
    RESERVED_WAITING_FOR_LP((short) 10),

    /**
     * Reserved_LP_Limit
     */
    RESERVED_LP_LIMIT((short) 11),

    /**
     * Instrument_Deletion
     */
    INSTRUMENT_DELETION((short) 12),

    /**
     * Suspended_Waiting_for_BBO
     */
    SUSPENDED_WAITINGFOR_BBO((short) 13),

    /**
     * Suspended_Waiting_for_Tradable_State
     */
    SUSPENDED_WAITINGFOR_TRADABLE_STATE((short) 14),

    /**
     * Random_Uncrossing_Period
     */
    RANDOM_UNCROSSING_PERIOD((short) 15),

    /**
     * Expired
     */
    EXPIRED((short) 16),

    /**
     * Uncrossing
     */
    UNCROSSING((short) 17),

    /**
     * Reserved_due_to_Leg
     */
    RESERVEDDUETO_LEG((short) 18),

    /**
     * Suspended_due_to_Leg
     */
    SUSPENDEDDUETO_LEG((short) 19),

    /**
     * Reserved_Waiting_for_Valid_Assigned_Broker_Price
     */
    RESERVED_WAITINGFOR_VALID_ASSIGNED_BROKER_PRICE((short) 20),

    /**
     * Reserved_Future_Limit_Interruption_Protection
     */
    RESERVED_FUTURE_LIMIT_INTERRUPTION_PROTECTION((short) 21),

    /**
     * Suspended_Waiting_For_Market_Operations
     */
    SUSPENDED_WAITING_FOR_MARKET_OPERATIONS((short) 22),

    /**
     * Trading_Ended
     */
    TRADING_ENDED((short) 23),

    /**
     * Reserved_Waiting_for_Assigned_Broker
     */
    RESERVED_WAITINGFOR_ASSIGNED_BROKER((short) 24),

    /**
     * Reserved_Waiting_Number_of_Securities_is_Fulfilled
     */
    RESERVED_WAITING_NUMBEROF_SECURITIESIS_FULFILLED((short) 25),

    /**
     * Suspended_due_to_Failover
     */
    SUSPENDEDDUETO_FAILOVER((short) 26),

    /**
     * Closed_due_to_Restricted_Session
     */
    CLOSEDDUETO_RESTRICTED_SESSION((short) 27),

    /**
     * instrumentState
     */
    NO_VALUE((short) 255);

    private static final InstrumentState[] BY_WIRE = new InstrumentState[256];

    static {
        for (InstrumentState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    InstrumentState(short wire) {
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
    public static InstrumentState get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
