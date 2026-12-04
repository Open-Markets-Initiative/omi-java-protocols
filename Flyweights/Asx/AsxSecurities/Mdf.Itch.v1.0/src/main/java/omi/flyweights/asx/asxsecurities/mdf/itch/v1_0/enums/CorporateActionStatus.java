package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * Corporate action status
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CorporateActionStatus {

    /**
     * CA Active
     */
    CA_ACTIVE((short) 1),

    /**
     * CA Inactive
     */
    CA_INACTIVE((short) 2);

    private static final CorporateActionStatus[] BY_WIRE = new CorporateActionStatus[256];

    static {
        for (CorporateActionStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CorporateActionStatus(short wire) {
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
    public static CorporateActionStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
