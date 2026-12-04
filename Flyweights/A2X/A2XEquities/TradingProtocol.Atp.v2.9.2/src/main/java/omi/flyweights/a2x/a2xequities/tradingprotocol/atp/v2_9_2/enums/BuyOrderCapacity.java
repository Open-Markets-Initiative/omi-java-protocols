package omi.flyweights.a2x.a2xequities.tradingprotocol.atp.v2_9_2.enums;

/**
 * Order capacity of the buy side
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BuyOrderCapacity {

    /**
     * Agency
     */
    AGENCY((short) 1),

    /**
     * Principal
     */
    PRINCIPAL((short) 2);

    private static final BuyOrderCapacity[] BY_WIRE = new BuyOrderCapacity[256];

    static {
        for (BuyOrderCapacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    BuyOrderCapacity(short wire) {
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
    public static BuyOrderCapacity get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
