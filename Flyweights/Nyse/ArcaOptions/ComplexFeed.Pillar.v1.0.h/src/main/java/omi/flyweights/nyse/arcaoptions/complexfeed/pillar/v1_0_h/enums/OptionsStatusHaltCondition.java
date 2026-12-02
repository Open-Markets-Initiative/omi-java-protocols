package omi.flyweights.nyse.arcaoptions.complexfeed.pillar.v1_0_h.enums;

/**
 * Halt condition for option series.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OptionsStatusHaltCondition {

    /**
     * Series Not Delayedhalted
     */
    SERIES_NOT_DELAYEDHALTED('~'),

    /**
     * Option Series Is Halted
     */
    OPTION_SERIES_IS_HALTED('h');

    private static final OptionsStatusHaltCondition[] BY_WIRE = new OptionsStatusHaltCondition[256];

    static {
        for (OptionsStatusHaltCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OptionsStatusHaltCondition(char wire) {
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
    public static OptionsStatusHaltCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
