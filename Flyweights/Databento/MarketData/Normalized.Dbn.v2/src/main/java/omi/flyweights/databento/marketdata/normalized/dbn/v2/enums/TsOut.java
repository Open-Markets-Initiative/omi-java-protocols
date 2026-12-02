package omi.flyweights.databento.marketdata.normalized.dbn.v2.enums;

/**
 * Whether every record carries a ts_out trailer, the live gateway send timestamp
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TsOut {

    /**
     * No
     */
    NO((short) 0),

    /**
     * Yes
     */
    YES((short) 1);

    private static final TsOut[] BY_WIRE = new TsOut[256];

    static {
        for (TsOut value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TsOut(short wire) {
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
    public static TsOut get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
