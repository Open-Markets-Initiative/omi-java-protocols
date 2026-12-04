package omi.flyweights.siac.cts.output.cta.v2_11_hft.enums;

/**
 * Identifies the Consolidated High/Low/Last Price applicable to the trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ConsolidatedHighLowLastIndicator {

    /**
     * None
     */
    NONE('A'),

    /**
     * High
     */
    HIGH('B'),

    /**
     * Low
     */
    LOW('C'),

    /**
     * Last
     */
    LAST('D'),

    /**
     * High Last
     */
    HIGH_LAST('E'),

    /**
     * Low Last
     */
    LOW_LAST('F'),

    /**
     * High Low Last
     */
    HIGH_LOW_LAST('G'),

    /**
     * High Low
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
