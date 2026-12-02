package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Imbalance side enum
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ImbalanceSide {

    /**
     * No Imbalance
     */
    NO_IMBALANCE((short) 0),

    /**
     * Buy Imbalance
     */
    BUY_IMBALANCE((short) 1),

    /**
     * Sell Imbalance
     */
    SELL_IMBALANCE((short) 2);

    private static final ImbalanceSide[] BY_WIRE = new ImbalanceSide[256];

    static {
        for (ImbalanceSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ImbalanceSide(short wire) {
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
    public static ImbalanceSide get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
