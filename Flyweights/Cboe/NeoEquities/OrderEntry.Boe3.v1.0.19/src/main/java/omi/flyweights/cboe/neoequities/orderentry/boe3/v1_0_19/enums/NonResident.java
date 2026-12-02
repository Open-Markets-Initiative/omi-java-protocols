package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

/**
 * Identifies an order as Non-Resident
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NonResident {

    /**
     * Yes
     */
    YES('Y'),

    /**
     * No
     */
    NO('N');

    private static final NonResident[] BY_WIRE = new NonResident[256];

    static {
        for (NonResident value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    NonResident(char wire) {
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
    public static NonResident get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
