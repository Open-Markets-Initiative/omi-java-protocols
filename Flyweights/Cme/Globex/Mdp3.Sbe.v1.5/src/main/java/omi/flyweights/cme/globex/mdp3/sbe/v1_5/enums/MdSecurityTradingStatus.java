package omi.flyweights.cme.globex.mdp3.sbe.v1_5.enums;

/**
 * Identifies the current state of the instrument. In Security Definition message this tag is available in the Instrument Replay feed only
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MdSecurityTradingStatus {

    /**
     * Identifies the current state of the instrument. In Security Definition message this tag is available in the Instrument Replay feed only
     */
    NO_VALUE((short) 255),

    /**
     * Trading Halt
     */
    TRADING_HALT((short) 2),

    /**
     * Close
     */
    CLOSE((short) 4),

    /**
     * New Price Indication
     */
    NEW_PRICE_INDICATION((short) 15),

    /**
     * Ready To Trade
     */
    READY_TO_TRADE((short) 17),

    /**
     * Not Available For Trading
     */
    NOT_AVAILABLE_FOR_TRADING((short) 18),

    /**
     * Unknown or Invalid
     */
    UNKNOWN_OR_INVALID((short) 20),

    /**
     * Pre Open
     */
    PRE_OPEN((short) 21),

    /**
     * Pre Cross
     */
    PRE_CROSS((short) 24),

    /**
     * Cross
     */
    CROSS((short) 25),

    /**
     * Post Close
     */
    POST_CLOSE((short) 26),

    /**
     * No Change
     */
    NO_CHANGE((short) 103);

    private static final MdSecurityTradingStatus[] BY_WIRE = new MdSecurityTradingStatus[256];

    static {
        for (MdSecurityTradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MdSecurityTradingStatus(short wire) {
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
    public static MdSecurityTradingStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
