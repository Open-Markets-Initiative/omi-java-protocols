package omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_021.enums;

/**
 * Y/N to the possibility of early redemption.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EtnEarlyRedemptionPossibility {

    /**
     * Yes
     */
    YES('Y'),

    /**
     * No
     */
    NO('N');

    private static final EtnEarlyRedemptionPossibility[] BY_WIRE = new EtnEarlyRedemptionPossibility[256];

    static {
        for (EtnEarlyRedemptionPossibility value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EtnEarlyRedemptionPossibility(char wire) {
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
    public static EtnEarlyRedemptionPossibility get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
