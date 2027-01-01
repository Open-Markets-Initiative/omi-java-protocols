package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * Y/N to change of base price due to par-value change or increase of capital.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BasePriceChange {

    /**
     * Yes
     */
    YES('Y'),

    /**
     * No
     */
    NO('N');

    private static final BasePriceChange[] BY_WIRE = new BasePriceChange[256];

    static {
        for (BasePriceChange value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BasePriceChange(char wire) {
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
    public static BasePriceChange get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
