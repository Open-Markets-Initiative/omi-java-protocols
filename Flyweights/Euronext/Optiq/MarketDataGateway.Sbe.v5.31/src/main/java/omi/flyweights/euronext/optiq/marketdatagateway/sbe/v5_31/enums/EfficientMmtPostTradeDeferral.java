package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.enums;

/**
 * efficientMMTPostTradeDeferral
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EfficientMmtPostTradeDeferral {

    /**
     * LMTF
     */
    LMTF('1'),

    /**
     * DATF
     */
    DATF('2'),

    /**
     * VOLO
     */
    VOLO('3'),

    /**
     * FWAF
     */
    FWAF('4'),

    /**
     * IDAF
     */
    IDAF('5'),

    /**
     * VOLW
     */
    VOLW('6'),

    /**
     * FULF
     */
    FULF('7'),

    /**
     * FULA
     */
    FULA('8'),

    /**
     * FULV
     */
    FULV('9'),

    /**
     * FULJ
     */
    FULJ('V'),

    /**
     * COAF
     */
    COAF('W'),

    /**
     * Not_Applicable
     */
    NOT_APPLICABLE('-'),

    /**
     * efficientMMTPostTradeDeferral
     */
    NO_VALUE('0');

    private static final EfficientMmtPostTradeDeferral[] BY_WIRE = new EfficientMmtPostTradeDeferral[256];

    static {
        for (EfficientMmtPostTradeDeferral value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EfficientMmtPostTradeDeferral(char wire) {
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
    public static EfficientMmtPostTradeDeferral get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
