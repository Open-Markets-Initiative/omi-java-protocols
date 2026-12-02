package omi.flyweights.databento.marketdata.normalized.dbn.v2.enums;

/**
 * The classification of the instrument
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentClass {

    /**
     * Bond
     */
    BOND('B'),

    /**
     * Call
     */
    CALL('C'),

    /**
     * Future
     */
    FUTURE('F'),

    /**
     * Index
     */
    INDEX('I'),

    /**
     * Stock
     */
    STOCK('K'),

    /**
     * Mixed Spread
     */
    MIXED_SPREAD('M'),

    /**
     * Put
     */
    PUT('P'),

    /**
     * Future Spread
     */
    FUTURE_SPREAD('S'),

    /**
     * Option Spread
     */
    OPTION_SPREAD('T'),

    /**
     * Fx Spot
     */
    FX_SPOT('X'),

    /**
     * Commodity Spot
     */
    COMMODITY_SPOT('Y');

    private static final InstrumentClass[] BY_WIRE = new InstrumentClass[256];

    static {
        for (InstrumentClass value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InstrumentClass(char wire) {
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
    public static InstrumentClass get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
