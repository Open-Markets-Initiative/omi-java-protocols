package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

/**
 * 0: An issue which is not designated as a subject to the LP until the effective date. 1: An issues which is designated as a subject to the LP on the effective date 2: An issues which had been designate.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeOfLiquidityProvidingLp {

    /**
     * An issue which is not designated as a subject to the LP until the effective date.
     */
    NOT_DESIGNATED('0'),

    /**
     * An issues which is designated as a subject to the LP on the effective date
     */
    DESIGNATED('1'),

    /**
     * An issues which had been designated as a subject to the LP in the past.
     */
    DESIGNATED_IN_THE_PAST('2');

    private static final TypeOfLiquidityProvidingLp[] BY_WIRE = new TypeOfLiquidityProvidingLp[256];

    static {
        for (TypeOfLiquidityProvidingLp value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TypeOfLiquidityProvidingLp(char wire) {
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
    public static TypeOfLiquidityProvidingLp get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
