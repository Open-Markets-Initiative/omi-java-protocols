package omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums;

/**
 * "S" Start of Spin or "E" End of Spin. Field renamed from "Status" in the PDF to disambiguate from sibling Status fields.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EnhancedSpinStatus {

    /**
     * "S" - Start of Spin.
     */
    START_OF_SPIN((short) 83),

    /**
     * "E" - End of Spin.
     */
    END_OF_SPIN((short) 69);

    private static final EnhancedSpinStatus[] BY_WIRE = new EnhancedSpinStatus[256];

    static {
        for (EnhancedSpinStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    EnhancedSpinStatus(short wire) {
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
    public static EnhancedSpinStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
