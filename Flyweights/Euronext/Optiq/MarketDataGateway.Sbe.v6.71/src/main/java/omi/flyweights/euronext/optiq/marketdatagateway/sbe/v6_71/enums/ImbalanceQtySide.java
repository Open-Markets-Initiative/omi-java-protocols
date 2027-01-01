package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_71.enums;

/**
 * imbalanceQtySide
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ImbalanceQtySide {

    /**
     * No_imbalance
     */
    NO_IMBALANCE((short) 0),

    /**
     * Buy
     */
    BUY((short) 1),

    /**
     * Sell
     */
    SELL((short) 2),

    /**
     * imbalanceQtySide
     */
    NO_VALUE((short) 255);

    private static final ImbalanceQtySide[] BY_WIRE = new ImbalanceQtySide[256];

    static {
        for (ImbalanceQtySide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ImbalanceQtySide(short wire) {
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
    public static ImbalanceQtySide get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
