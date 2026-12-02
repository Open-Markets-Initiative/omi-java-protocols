package omi.flyweights.cme.globex.mdp3.sbe.v1_10.enums;

/**
 * Identifies the trading status applicable to the instrument
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum WorkupTradingStatus {

    /**
     * Ready To Trade
     */
    READY_TO_TRADE((short) 17),

    /**
     * Not Available For Trading
     */
    NOT_AVAILABLE_FOR_TRADING((short) 18),

    /**
     * Private Workup
     */
    PRIVATE_WORKUP((short) 201),

    /**
     * Public Workup
     */
    PUBLIC_WORKUP((short) 202);

    private static final WorkupTradingStatus[] BY_WIRE = new WorkupTradingStatus[256];

    static {
        for (WorkupTradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    WorkupTradingStatus(short wire) {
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
    public static WorkupTradingStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
