package omi.flyweights.siac.cts.output.cta.v2_10.enums;

/**
 * Prior Day message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriorDayMessageType {

    /**
     * Prior Day Trade Correction Message
     */
    PRIOR_DAY_TRADE_CORRECTION_MESSAGE('C'),

    /**
     * Fractional Prior Day Trade Correction Message
     */
    FRACTIONAL_PRIOR_DAY_TRADE_CORRECTION_MESSAGE('O'),

    /**
     * Prior Day Trade Message
     */
    PRIOR_DAY_TRADE_MESSAGE('T'),

    /**
     * Fractional Prior Day Trade Message
     */
    FRACTIONAL_PRIOR_DAY_TRADE_MESSAGE('R'),

    /**
     * Prior Day Trade Cancel Error Message
     */
    PRIOR_DAY_TRADE_CANCEL_ERROR_MESSAGE('X'),

    /**
     * Fractional Prior Day Trade Cancel Error Message
     */
    FRACTIONAL_PRIOR_DAY_TRADE_CANCEL_ERROR_MESSAGE('E');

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
