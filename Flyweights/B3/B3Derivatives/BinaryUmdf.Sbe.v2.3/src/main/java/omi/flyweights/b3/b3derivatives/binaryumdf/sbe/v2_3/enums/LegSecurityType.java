package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums;

/**
 * Leg's security type.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LegSecurityType {

    /**
     * Rights, etc.
     */
    CASH((short) 1),

    /**
     * Corporate Fixed Income.
     */
    CORP((short) 2),

    /**
     * Common Stock.
     */
    CS((short) 3),

    /**
     * Derivative Forward or 'Termo'.
     */
    DTERM((short) 4),

    /**
     * Exchange Traded Fund.
     */
    ETF((short) 5),

    /**
     * Future Options.
     */
    FOPT((short) 6),

    /**
     * Equity Forward or 'Termo'.
     */
    FORWARD((short) 7),

    /**
     * Futures.
     */
    FUT((short) 8),

    /**
     * Non-Tradable index.
     */
    INDEX((short) 9),

    /**
     * INDEXOPT
     */
    INDEXOPT((short) 10),

    /**
     * Multileg Instrument.
     */
    MLEG((short) 11),

    /**
     * Option.
     */
    OPT((short) 12),

    /**
     * Option Exercise.
     */
    OPTEXER((short) 13),

    /**
     * Preferred Stock.
     */
    PS((short) 14),

    /**
     * SECLOAN
     */
    SECLOAN((short) 15),

    /**
     * Spot Options.
     */
    SOPT((short) 16),

    /**
     * Spot Market.
     */
    SPOT((short) 17);

    private static final LegSecurityType[] BY_WIRE = new LegSecurityType[256];

    static {
        for (LegSecurityType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LegSecurityType(short wire) {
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
    public static LegSecurityType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
