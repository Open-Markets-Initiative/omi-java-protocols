package omi.flyweights.nyse.nyseequities.imbalancesfeed.pillar.v2_2_h.enums;

/**
 * Indicates whether the auction will run
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AuctionStatus {

    /**
     * Will run as always for Open and Close
     */
    WILL_RUN_OPEN_CLOSE((short) 0),

    /**
     * Will run, interest exists inside or at the collars or is fully paired off
     */
    WILL_RUN_INTEREST((short) 1),

    /**
     * Will not run because there is an imbalance through the collars
     */
    WILL_NOT_RUN_IMBALANCE((short) 2),

    /**
     * Will not run, will transition to the Closing auction instead
     */
    WILL_NOT_RUN_TRANSITION_TO_CLOSING((short) 3);

    private static final AuctionStatus[] BY_WIRE = new AuctionStatus[256];

    static {
        for (AuctionStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AuctionStatus(short wire) {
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
    public static AuctionStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
