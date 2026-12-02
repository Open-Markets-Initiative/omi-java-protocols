package omi.flyweights.cme.globex.mdp3.sbe.v1_12.enums;

/**
 * Identifies the trading status applicable to the instrument or Security Group
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityTradingStatus {

    /**
     * Identifies the trading status applicable to the instrument or Security Group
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
    UNKNOWNOR_INVALID((short) 20),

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
    NO_CHANGE((short) 103),

    /**
     * Private Workup
     */
    PRIVATE_WORKUP((short) 201),

    /**
     * Public Workup
     */
    PUBLIC_WORKUP((short) 202);

    private static final SecurityTradingStatus[] BY_WIRE = new SecurityTradingStatus[256];

    static {
        for (SecurityTradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SecurityTradingStatus(short wire) {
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
    public static SecurityTradingStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
