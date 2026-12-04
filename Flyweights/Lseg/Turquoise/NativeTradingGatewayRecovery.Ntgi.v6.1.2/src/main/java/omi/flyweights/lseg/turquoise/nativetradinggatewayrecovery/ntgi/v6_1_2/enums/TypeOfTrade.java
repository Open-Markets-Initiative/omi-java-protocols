package omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums;

/**
 * Indicates whether the executed portion of a passive order is visible or hidden.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum TypeOfTrade {

    /**
     * Visible
     */
    VISIBLE((byte) 0),

    /**
     * Hidden
     */
    HIDDEN((byte) 1),

    /**
     * Not Specified
     */
    NOT_SPECIFIED((byte) 2);

    private static final TypeOfTrade[] BY_WIRE = new TypeOfTrade[256];

    static {
        for (TypeOfTrade value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    TypeOfTrade(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TypeOfTrade get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
