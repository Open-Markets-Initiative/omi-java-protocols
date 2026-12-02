package omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v27_2_2.enums;

/**
 * Agency cross indicator short code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AgencyCrossIndicator {

    /**
     * Agency Cross Trade
     */
    AGENCY_CROSS_TRADE('X'),

    /**
     * Matched Principal Trade
     */
    MATCHED_PRINCIPAL_TRADE('M'),

    /**
     * No Agency Cross Trade
     */
    NO_AGENCY_CROSS_TRADE('-');

    private static final AgencyCrossIndicator[] BY_WIRE = new AgencyCrossIndicator[256];

    static {
        for (AgencyCrossIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AgencyCrossIndicator(char wire) {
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
    public static AgencyCrossIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
