package omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.enums;

/**
 * Specifies the scope of the OrderMassStatusRequest within the context of MassStatusRequestType (585) if present. Absence of this field is interpreted as Day &amp; GTC &amp; GTD. FAK is excluded since scope is limited to working orders only
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassStatusTif {

    /**
     * Specifies the scope of the OrderMassStatusRequest within the context of MassStatusRequestType (585) if present. Absence of this field is interpreted as Day &amp; GTC &amp; GTD. FAK is excluded since scope is limited to working orders only
     */
    NO_VALUE((short) 255),

    /**
     * Day
     */
    DAY((short) 0),

    /**
     * GTC
     */
    GTC((short) 1),

    /**
     * GTD
     */
    GTD((short) 6),

    /**
     * GFS
     */
    GFS((short) 99);

    private static final MassStatusTif[] BY_WIRE = new MassStatusTif[256];

    static {
        for (MassStatusTif value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MassStatusTif(short wire) {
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
    public static MassStatusTif get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
