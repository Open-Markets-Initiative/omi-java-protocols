package omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.enums;

/**
 * orpEnablement
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum OrpEnablement {

    /**
     * ORPProtectionEnabled
     */
    ORP_PROTECTION_ENABLED((byte) 0),

    /**
     * ORPProtectionDisabled
     */
    ORP_PROTECTION_DISABLED((byte) 1);

    private static final OrpEnablement[] BY_WIRE = new OrpEnablement[256];

    static {
        for (OrpEnablement value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    OrpEnablement(byte wire) {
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
    public static OrpEnablement get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
