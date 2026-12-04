package omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v28_2_1.enums;

/**
 * Type sent by the venue.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum VenueType {

    /**
     * Unspecified
     */
    UNSPECIFIED((short) 0),

    /**
     * Mtf
     */
    MTF((short) 1),

    /**
     * Otf
     */
    OTF((short) 2),

    /**
     * Regulated Market
     */
    REGULATED_MARKET((short) 3);

    private static final VenueType[] BY_WIRE = new VenueType[256];

    static {
        for (VenueType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    VenueType(short wire) {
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
    public static VenueType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
