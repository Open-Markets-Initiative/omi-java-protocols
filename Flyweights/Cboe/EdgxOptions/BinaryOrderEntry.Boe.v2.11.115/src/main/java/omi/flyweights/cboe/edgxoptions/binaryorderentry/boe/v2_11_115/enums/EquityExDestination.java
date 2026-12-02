package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * Defines the EquityExDestination values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EquityExDestination {

    /**
     * TD Securities (USA) LLC (default)
     */
    TD_SECURITIES('C'),

    /**
     * Penserra via NYSE Chicago
     */
    PENSERRA_VIA_NYSE_CHICAGO('P'),

    /**
     * FOG Equities via NYSE Chicago
     */
    FOG_EQUITIES_VIA_NYSE_CHICAGO('F'),

    /**
     * Libucki &amp; Co. via NYSE Chicago
     */
    LIBUCKI_CO('L'),

    /**
     * SRT Securities via NYSE Chicago If buyer and seller do not provide matching venues, the equity match will be reported to TD Securities (USA) LLC.
     */
    SRT_SECURITIES_VIA_NYSE_CHICAGO('S');

    private static final EquityExDestination[] BY_WIRE = new EquityExDestination[256];

    static {
        for (EquityExDestination value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EquityExDestination(char wire) {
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
    public static EquityExDestination get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
