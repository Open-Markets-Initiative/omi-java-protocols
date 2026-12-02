package omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.enums;

/**
 * Status response for the Mass Cancel Request from the Matching Engine
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MatchingEngineStatus {

    /**
     * Successful
     */
    SUCCESSFUL(' '),

    /**
     * Invalid Mpid
     */
    INVALID_MPID('I'),

    /**
     * Mpid Not Permitted
     */
    MPID_NOT_PERMITTED('X'),

    /**
     * Request Is Not Permitted For This Session
     */
    REQUEST_IS_NOT_PERMITTED_FOR_THIS_SESSION('P'),

    /**
     * Invalid Scope
     */
    INVALID_SCOPE('R'),

    /**
     * Invalid Action
     */
    INVALID_ACTION('A'),

    /**
     * Matching Engine Not Available
     */
    MATCHING_ENGINE_NOT_AVAILABLE('C'),

    /**
     * State Of The Request For This Matching Engine Is Unknown
     */
    STATE_OF_THE_REQUEST_FOR_THIS_MATCHING_ENGINE_IS_UNKNOWN('U'),

    /**
     * Invalid Client Order Id
     */
    INVALID_CLIENT_ORDER_ID('O'),

    /**
     * Undefined Reason
     */
    UNDEFINED_REASON('Z'),

    /**
     * Invalid Purge Group Specified
     */
    INVALID_PURGE_GROUP_SPECIFIED('6'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

    private static final MatchingEngineStatus[] BY_WIRE = new MatchingEngineStatus[256];

    static {
        for (MatchingEngineStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MatchingEngineStatus(char wire) {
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
    public static MatchingEngineStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
