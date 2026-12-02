package omi.flyweights.otcmarkets.linkats.referencedatanocusip.link.v4_10_4.enums;

/**
 * Current disclosure status of the issuer.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DisclosureStatus {

    /**
     * No Disclosure Status
     */
    NO_DISCLOSURE((short) 0),

    /**
     * Current Information
     */
    CURRENT_INFORMATION((short) 2),

    /**
     * Limited Information
     */
    LIMITED_INFORMATION((short) 3),

    /**
     * No Information
     */
    NO_INFORMATION((short) 4);

    private static final DisclosureStatus[] BY_WIRE = new DisclosureStatus[256];

    static {
        for (DisclosureStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    DisclosureStatus(short wire) {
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
    public static DisclosureStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
