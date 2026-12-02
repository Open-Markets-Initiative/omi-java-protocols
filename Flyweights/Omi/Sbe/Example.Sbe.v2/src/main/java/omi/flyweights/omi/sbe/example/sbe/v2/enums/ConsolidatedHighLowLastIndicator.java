package omi.flyweights.omi.sbe.example.sbe.v2.enums;

/**
 * consolidatedHighLowLastIndicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ConsolidatedHighLowLastIndicator {

    /**
     * NONE
     */
    NONE('A'),

    /**
     * HIGH
     */
    HIGH('B'),

    /**
     * LOW
     */
    LOW('C'),

    /**
     * LAST
     */
    LAST('D'),

    /**
     * HIGH_LAST
     */
    HIGH_LAST('E'),

    /**
     * LOW_LAST
     */
    LOW_LAST('F'),

    /**
     * HIGH_LOW_LAST
     */
    HIGH_LOW_LAST('G'),

    /**
     * HIGH_LOW
     */
    HIGH_LOW('H');

    private static final ConsolidatedHighLowLastIndicator[] BY_WIRE = new ConsolidatedHighLowLastIndicator[256];

    static {
        for (ConsolidatedHighLowLastIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ConsolidatedHighLowLastIndicator(char wire) {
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
    public static ConsolidatedHighLowLastIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
