package omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.enums;

/**
 * Instrument Type.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentType {

    /**
     * Common Stock
     */
    COMMON_STOCK('C'),

    /**
     * Preferred Stock
     */
    PREFERRED_STOCK('P'),

    /**
     * Warrant
     */
    WARRANT('W'),

    /**
     * ETF
     */
    ETF('E'),

    /**
     * PDR
     */
    PDR('D'),

    /**
     * Index
     */
    INDEX('I');

    private static final InstrumentType[] BY_WIRE = new InstrumentType[256];

    static {
        for (InstrumentType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InstrumentType(char wire) {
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
    public static InstrumentType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
