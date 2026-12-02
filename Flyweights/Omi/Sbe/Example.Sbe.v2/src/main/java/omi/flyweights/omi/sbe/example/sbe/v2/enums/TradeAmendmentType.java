package omi.flyweights.omi.sbe.example.sbe.v2.enums;

/**
 * TradeAmendmentType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeAmendmentType {

    /**
     * Fresh trade — no amendment.
     */
    NONE((short) 0),

    /**
     * Same-day trade correction (CTS Trade Correction / UTDF Trade Correction).
     */
    CORRECTION((short) 1),

    /**
     * Same-day cancellation (CTS Cancel Error Action='Cancel' / UTDF Trade Cancellation Type='Cancel').
     */
    CANCEL((short) 2),

    /**
     * Same-day error (CTS Cancel Error Action='Error' / UTDF Trade Cancellation Type='Error').
     */
    ERROR((short) 3),

    /**
     * CTS Prior Day Trade — a prior-day trade entered today.
     */
    PRIOR_DAY_TRADE((short) 4),

    /**
     * CTS Prior Day Trade Correction.
     */
    PRIOR_DAY_CORRECTION((short) 5),

    /**
     * CTS Prior Day Trade Cancel Error with action='Cancel'.
     */
    PRIOR_DAY_CANCEL((short) 6),

    /**
     * CTS Prior Day Trade Cancel Error with action='Error'.
     */
    PRIOR_DAY_ERROR((short) 7),

    /**
     * UTDF Prior Day As Of Trade with action='A' (addition).
     */
    AS_OF_TRADE_ADDITION((short) 8),

    /**
     * UTDF Prior Day As Of Trade with action='C' (cancel).
     */
    AS_OF_TRADE_CANCEL((short) 9);

    private static final TradeAmendmentType[] BY_WIRE = new TradeAmendmentType[256];

    static {
        for (TradeAmendmentType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradeAmendmentType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TradeAmendmentType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
