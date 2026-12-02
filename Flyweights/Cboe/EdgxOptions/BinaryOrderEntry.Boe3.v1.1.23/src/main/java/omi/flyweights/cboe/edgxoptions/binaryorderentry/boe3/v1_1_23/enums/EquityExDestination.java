package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.enums;

/**
 * Valid when an equity symbol is present in the complex instrument
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EquityExDestination {

    /**
     * Td Securities Usa Llc Default
     */
    TD_SECURITIES_USA_LLC_DEFAULT('C'),

    /**
     * Penserra Via Nyse Chicago
     */
    PENSERRA_VIA_NYSE_CHICAGO('P'),

    /**
     * Fog Equities Via Nyse Chicago
     */
    FOG_EQUITIES_VIA_NYSE_CHICAGO('F'),

    /**
     * Libucki Via Nyse Chicago
     */
    LIBUCKI_VIA_NYSE_CHICAGO('L'),

    /**
     * Srt Securities Via Nyse Chicago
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
