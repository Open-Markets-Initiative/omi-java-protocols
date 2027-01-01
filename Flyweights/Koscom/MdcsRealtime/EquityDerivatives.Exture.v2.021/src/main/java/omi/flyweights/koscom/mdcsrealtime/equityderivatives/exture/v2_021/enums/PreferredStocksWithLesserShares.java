package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * Y/N to possibility of lack of listed shares on a certain time compared to the standard.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PreferredStocksWithLesserShares {

    /**
     * Yes
     */
    YES('Y'),

    /**
     * No
     */
    NO('N');

    private static final PreferredStocksWithLesserShares[] BY_WIRE = new PreferredStocksWithLesserShares[256];

    static {
        for (PreferredStocksWithLesserShares value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PreferredStocksWithLesserShares(char wire) {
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
    public static PreferredStocksWithLesserShares get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
