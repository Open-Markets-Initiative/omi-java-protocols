package omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums;

/**
 * Pertains to this side only if this side belongs to a market maker.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MmPriorityIndicator {

    /**
     * Yes
     */
    YES('Y'),

    /**
     * No
     */
    NO('N'),

    /**
     * ‘ ’ (space) = N/A (Not applicable)
     */
    NOT_APPLICABLE(' ');

    private static final MmPriorityIndicator[] BY_WIRE = new MmPriorityIndicator[256];

    static {
        for (MmPriorityIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MmPriorityIndicator(char wire) {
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
    public static MmPriorityIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
