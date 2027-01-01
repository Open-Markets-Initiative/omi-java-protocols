package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * Perpetual Bond_Maturity Structure Status Y: Applicable N: Not Applicable.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PerpetualBondMaturityStructureStatus {

    /**
     * Applicable
     */
    APPLICABLE('Y'),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('N');

    private static final PerpetualBondMaturityStructureStatus[] BY_WIRE = new PerpetualBondMaturityStructureStatus[256];

    static {
        for (PerpetualBondMaturityStructureStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PerpetualBondMaturityStructureStatus(char wire) {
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
    public static PerpetualBondMaturityStructureStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
