package omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_0_c.enums;

/**
 * Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StrategyCreationStatus {

    /**
     * Successful
     */
    SUCCESSFUL(' '),

    /**
     * Invalid Number Of Legs
     */
    INVALID_NUMBER_OF_LEGS('A'),

    /**
     * Invalid Not Allowed Strategy
     */
    INVALID_NOT_ALLOWED_STRATEGY('B'),

    /**
     * Invalid Leg Ratio
     */
    INVALID_LEG_RATIO('C'),

    /**
     * Legs From Different Products
     */
    LEGS_FROM_DIFFERENT_PRODUCTS('D'),

    /**
     * Repeating Instrument
     */
    REPEATING_INSTRUMENT('E'),

    /**
     * No More Strategies Can Be Created
     */
    NO_MORE_STRATEGIES_CAN_BE_CREATED('F'),

    /**
     * Not In Live Order Window
     */
    NOT_IN_LIVE_ORDER_WINDOW('G'),

    /**
     * Invalid Leg Instrument
     */
    INVALID_LEG_INSTRUMENT('H'),

    /**
     * Invalid Mpid
     */
    INVALID_MPID('I'),

    /**
     * Invalid Client Order Id
     */
    INVALID_CLIENT_ORDER_ID('O'),

    /**
     * Undefined
     */
    UNDEFINED('Z'),

    /**
     * Invalid Operator Id
     */
    INVALID_OPERATOR_ID('g'),

    /**
     * Invalid Operator Location
     */
    INVALID_OPERATOR_LOCATION('h'),

    /**
     * Downgraded For Older Version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*');

    private static final StrategyCreationStatus[] BY_WIRE = new StrategyCreationStatus[256];

    static {
        for (StrategyCreationStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StrategyCreationStatus(char wire) {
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
    public static StrategyCreationStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
