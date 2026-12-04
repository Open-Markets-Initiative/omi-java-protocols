package omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b.enums;

/**
 * Current Opening Condition
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpeningCondition {

    /**
     * Need Quote
     */
    NEED_QUOTE('Q'),

    /**
     * Crossed Quote
     */
    CROSSED_QUOTE('C'),

    /**
     * Crossed Away Quote
     */
    CROSSED_AWAY_QUOTE('A'),

    /**
     * When Imbalance Side = 'A'
     */
    NEED_BUYERS('B'),

    /**
     * When Imbalance Side = 'B'
     */
    NEED_SELLERS('S'),

    /**
     * Would Open
     */
    WOULD_OPEN('O'),

    /**
     * Open With No Final Srp
     */
    OPEN_WITH_NO_FINAL_SRP('N'),

    /**
     * Open With Final Srp
     */
    OPEN_WITH_FINAL_SRP('R');

    private static final OpeningCondition[] BY_WIRE = new OpeningCondition[256];

    static {
        for (OpeningCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OpeningCondition(char wire) {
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
    public static OpeningCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
