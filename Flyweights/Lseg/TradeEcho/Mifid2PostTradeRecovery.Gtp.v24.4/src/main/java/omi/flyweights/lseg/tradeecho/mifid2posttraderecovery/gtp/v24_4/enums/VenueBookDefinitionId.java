package omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums;

/**
 * Book Definition ID sent by the venue.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum VenueBookDefinitionId {

    /**
     * Unspecified
     */
    UNSPECIFIED((short) 0),

    /**
     * Off Book
     */
    OFF_BOOK((short) 1);

    private static final VenueBookDefinitionId[] BY_WIRE = new VenueBookDefinitionId[256];

    static {
        for (VenueBookDefinitionId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    VenueBookDefinitionId(short wire) {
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
    public static VenueBookDefinitionId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
