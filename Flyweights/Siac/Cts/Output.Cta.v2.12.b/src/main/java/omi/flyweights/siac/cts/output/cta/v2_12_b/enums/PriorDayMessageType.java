package omi.flyweights.siac.cts.output.cta.v2_12_b.enums;

/**
 * Identifies the type of Prior Day message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriorDayMessageType {

    /**
     * Fractional Prior Day Trade Correction
     */
    FRACTIONAL_PRIOR_DAY_TRADE_CORRECTION('O'),

    /**
     * Fractional Prior Day Trade
     */
    FRACTIONAL_PRIOR_DAY_TRADE('R'),

    /**
     * Fractional Prior Day Trade Cancel Error
     */
    FRACTIONAL_PRIOR_DAY_TRADE_CANCEL_ERROR('E');

    private static final PriorDayMessageType[] BY_WIRE = new PriorDayMessageType[256];

    static {
        for (PriorDayMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriorDayMessageType(char wire) {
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
    public static PriorDayMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
