package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * Y/N (whether an issue is a constituent of KRX BBIG Index).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum KrxBbigIndex {

    /**
     * Yes
     */
    YES('Y'),

    /**
     * No
     */
    NO('N');

    private static final KrxBbigIndex[] BY_WIRE = new KrxBbigIndex[256];

    static {
        for (KrxBbigIndex value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    KrxBbigIndex(char wire) {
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
    public static KrxBbigIndex get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
