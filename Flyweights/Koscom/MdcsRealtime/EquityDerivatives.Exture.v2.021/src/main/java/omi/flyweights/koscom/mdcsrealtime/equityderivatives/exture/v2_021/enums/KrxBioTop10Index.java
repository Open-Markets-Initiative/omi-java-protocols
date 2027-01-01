package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * Y/N (whether an issue is a constituent of KRX Bio TOP 10 Index).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum KrxBioTop10Index {

    /**
     * Yes
     */
    YES('Y'),

    /**
     * No
     */
    NO('N');

    private static final KrxBioTop10Index[] BY_WIRE = new KrxBioTop10Index[256];

    static {
        for (KrxBioTop10Index value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    KrxBioTop10Index(char wire) {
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
    public static KrxBioTop10Index get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
