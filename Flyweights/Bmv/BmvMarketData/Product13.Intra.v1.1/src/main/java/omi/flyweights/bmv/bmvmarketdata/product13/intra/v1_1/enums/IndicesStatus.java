package omi.flyweights.bmv.bmvmarketdata.product13.intra.v1_1.enums;

/**
 * See Indices Status Catalog on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IndicesStatus {

    /**
     * Previous
     */
    PREVIOUS('A'),

    /**
     * Preliminary
     */
    PRELIMINARY('P'),

    /**
     * Preliminary Figures
     */
    PRELIMINARY_FIGURES('C'),

    /**
     * Final
     */
    FINAL('D');

    private static final IndicesStatus[] BY_WIRE = new IndicesStatus[256];

    static {
        for (IndicesStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IndicesStatus(char wire) {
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
    public static IndicesStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
