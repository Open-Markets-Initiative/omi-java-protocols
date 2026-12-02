package omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_m.enums;

/**
 * Indicates whether trade is included in total volume.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PrintableFlag {

    /**
     * Trade Not Included In Total Volume
     */
    TRADE_NOT_INCLUDED_IN_TOTAL_VOLUME((short) 0),

    /**
     * Trade Included In Total Volume
     */
    TRADE_INCLUDED_IN_TOTAL_VOLUME((short) 1);

    private static final PrintableFlag[] BY_WIRE = new PrintableFlag[256];

    static {
        for (PrintableFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PrintableFlag(short wire) {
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
    public static PrintableFlag get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
