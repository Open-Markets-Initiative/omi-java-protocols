package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * Y/N to Unfaithful Disclosure.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnfaithfulDisclosure {

    /**
     * Yes
     */
    YES('Y'),

    /**
     * No
     */
    NO('N');

    private static final UnfaithfulDisclosure[] BY_WIRE = new UnfaithfulDisclosure[256];

    static {
        for (UnfaithfulDisclosure value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UnfaithfulDisclosure(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static UnfaithfulDisclosure get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
