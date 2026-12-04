package omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_d.enums;

/**
 * Pertains to this side.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketMakerRole {

    /**
     * Plmm
     */
    PLMM('P'),

    /**
     * Lmm
     */
    LMM('L'),

    /**
     * Rmm
     */
    RMM('R'),

    /**
     * UMM (Unassigned MM for this Underlying)
     */
    UMM('U'),

    /**
     * ‘ ‘ (space) = other
     */
    OTHER(' ');

    private static final MarketMakerRole[] BY_WIRE = new MarketMakerRole[256];

    static {
        for (MarketMakerRole value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketMakerRole(char wire) {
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
    public static MarketMakerRole get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
