package omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.enums;

/**
 * Deal source code equivalent to the OMNet deal_source indicating how the execution occurred.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DealSource {

    /**
     * Matched by the system automatically.
     */
    SYSTEM_MATCHED((short) 1),

    /**
     * Combination order matched against another combination order when matched electronically by the Exchange.
     */
    COMBINATION_MATCHED((short) 7),

    /**
     * Deal made at the end of an auction.
     */
    AUCTION_END_DEAL((short) 20);

    private static final DealSource[] BY_WIRE = new DealSource[256];

    static {
        for (DealSource value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    DealSource(short wire) {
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
    public static DealSource get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
