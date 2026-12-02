package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums;

/**
 * Identifies status of order as trade cancellation or correction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrdStatusTrdCxl {

    /**
     * Trade Correction
     */
    TRADE_CORRECTION('G'),

    /**
     * Trade Cancel
     */
    TRADE_CANCEL('H');

    private static final OrdStatusTrdCxl[] BY_WIRE = new OrdStatusTrdCxl[256];

    static {
        for (OrdStatusTrdCxl value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrdStatusTrdCxl(char wire) {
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
    public static OrdStatusTrdCxl get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
