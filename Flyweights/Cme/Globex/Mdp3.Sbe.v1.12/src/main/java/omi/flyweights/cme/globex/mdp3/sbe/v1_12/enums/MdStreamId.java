package omi.flyweights.cme.globex.mdp3.sbe.v1_12.enums;

/**
 * Source of the Clean Price
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MdStreamId {

    /**
     * Source of the Clean Price
     */
    NO_VALUE((short) 255),

    /**
     * Globex Market Surveillance team
     */
    MARKET_PLACE_ASSISTANT((short) 0),

    /**
     * Globex Trading Activity
     */
    GLOBEX((short) 1),

    /**
     * Refinitiv
     */
    REFINITIV((short) 2),

    /**
     * Icap Market Data Feed
     */
    ICAP((short) 3);

    private static final MdStreamId[] BY_WIRE = new MdStreamId[256];

    static {
        for (MdStreamId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MdStreamId(short wire) {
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
    public static MdStreamId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
