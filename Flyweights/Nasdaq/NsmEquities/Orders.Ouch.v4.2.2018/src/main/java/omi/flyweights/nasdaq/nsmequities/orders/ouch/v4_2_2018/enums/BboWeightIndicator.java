package omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.enums;

/**
 * Defines the BboWeightIndicator values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BboWeightIndicator {

    /**
     * 0-0.2%
     */
    LESS_THAN_POINT_TWO_PERCENT('0'),

    /**
     * 0.2%-1%
     */
    LESS_THAN_ONE_PERCENT('1'),

    /**
     * 1%-2%
     */
    LESS_THAN_TWO_PERCENT('2'),

    /**
     * greater than 2%
     */
    GREATER_THAN_TWO_PERCENT('3'),

    /**
     * unspecified
     */
    UNSPECIFIED(' '),

    /**
     * Sets the QBBO while joining the NBBO
     */
    SETS_THE_QBBO('S'),

    /**
     * Improves the NBBO upon entry
     */
    IMPROVES_THE_NBBO_UPON_ENTRY('N');

    private static final BboWeightIndicator[] BY_WIRE = new BboWeightIndicator[256];

    static {
        for (BboWeightIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BboWeightIndicator(char wire) {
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
    public static BboWeightIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
