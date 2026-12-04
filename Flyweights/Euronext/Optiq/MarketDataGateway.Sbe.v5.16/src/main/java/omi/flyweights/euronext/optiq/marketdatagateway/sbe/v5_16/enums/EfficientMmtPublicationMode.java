package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_16.enums;

/**
 * efficientMMTPublicationMode
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EfficientMmtPublicationMode {

    /**
     * Non_Immediate_Publication
     */
    NON_IMMEDIATE_PUBLICATION('1'),

    /**
     * LRGS
     */
    LRGS('2'),

    /**
     * ILQD
     */
    ILQD('3'),

    /**
     * SIZE
     */
    SIZE('4'),

    /**
     * ILQD_SIZE
     */
    ILQD_SIZE('5'),

    /**
     * ILQD_LRGS
     */
    ILQD_LRGS('6'),

    /**
     * Immediate_Publication
     */
    IMMEDIATE_PUBLICATION('-'),

    /**
     * efficientMMTPublicationMode
     */
    NO_VALUE('0');

    private static final EfficientMmtPublicationMode[] BY_WIRE = new EfficientMmtPublicationMode[256];

    static {
        for (EfficientMmtPublicationMode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EfficientMmtPublicationMode(char wire) {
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
    public static EfficientMmtPublicationMode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
