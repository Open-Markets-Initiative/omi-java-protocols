package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_18.enums;

/**
 * Indicates if the legs on the created complex strat- egy have been reordered from the original re- quest. If the legs were reordered, the order of the Open- Close fields on a NewComplexOrder must be the order returned by the exchange, not the order from the original request. 1 = Legs were not reordered 2 = Legs were reordered
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RevisedLegs {

    /**
     * Legs were not reordered
     */
    LEGS_WERE_NOT_REORDERED('1'),

    /**
     * Legs were reordered
     */
    LEGS_WERE_REORDERED('2');

    private static final RevisedLegs[] BY_WIRE = new RevisedLegs[256];

    static {
        for (RevisedLegs value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RevisedLegs(char wire) {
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
    public static RevisedLegs get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
