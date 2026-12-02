package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums;

/**
 * Price Tick rules for security
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceTickRule {

    /**
     * 1/10^Numdeci
     */
    TICK_RULE_1((short) 1),

    /**
     * P &lt; 50: 1/10^Numdeci; P &gt;= 50: 5/10^Numdeci
     */
    TICK_RULE_2((short) 2),

    /**
     * 5/10^Numdeci
     */
    TICK_RULE_3((short) 3),

    /**
     * P &lt; 10: 1/10^Numdeci; 10 &lt;= P &gt; 50: 5/10^Numdeci; 50 &lt;= P &gt; 100: 1/10^(Numdeci-1); P &gt;= 100: 5/10^(Numdeci-1)
     */
    TICK_RULE_4((short) 4),

    /**
     * According Tick Size Table in ESMA RTS-11. Tick size depends on Average daily number of transactions (ADNT)
     */
    TICK_RULE_5((short) 5),

    /**
     * According Tick Size Table in ESMA RTS-11. ADNT is assumed to be always 0.
     */
    TICK_RULE_6((short) 6),

    /**
     * According Tick Size Table in ESMA RTS-11. ADNT is assumed to be always above 9000
     */
    TICK_RULE_7((short) 7);

    private static final PriceTickRule[] BY_WIRE = new PriceTickRule[256];

    static {
        for (PriceTickRule value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PriceTickRule(short wire) {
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
    public static PriceTickRule get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
