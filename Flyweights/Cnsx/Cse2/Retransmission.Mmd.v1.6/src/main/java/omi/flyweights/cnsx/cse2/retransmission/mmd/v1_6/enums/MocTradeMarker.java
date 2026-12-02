package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums;

/**
 * To indicate which trades are MOC or LOC trades. "Y" = MOC or LOC trade, "N" = Not MOC or LOC trade.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MocTradeMarker {

    /**
     * Moc Or Loc Trade
     */
    MOC_OR_LOC_TRADE('Y'),

    /**
     * Not Moc Or Loc Trade
     */
    NOT_MOC_OR_LOC_TRADE('N');

    private static final MocTradeMarker[] BY_WIRE = new MocTradeMarker[256];

    static {
        for (MocTradeMarker value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MocTradeMarker(char wire) {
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
    public static MocTradeMarker get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
