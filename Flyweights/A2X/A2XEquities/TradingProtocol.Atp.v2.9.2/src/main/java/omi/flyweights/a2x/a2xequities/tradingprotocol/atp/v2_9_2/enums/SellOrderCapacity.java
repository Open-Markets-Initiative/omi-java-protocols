package omi.flyweights.a2x.a2xequities.tradingprotocol.atp.v2_9_2.enums;

/**
 * Order capacity of the sell side
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SellOrderCapacity {

    /**
     * Agency
     */
    AGENCY((short) 1),

    /**
     * Principal
     */
    PRINCIPAL((short) 2);

    private static final SellOrderCapacity[] BY_WIRE = new SellOrderCapacity[256];

    static {
        for (SellOrderCapacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SellOrderCapacity(short wire) {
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
    public static SellOrderCapacity get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
