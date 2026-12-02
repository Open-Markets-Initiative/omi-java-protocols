package omi.flyweights.databento.marketdata.normalized.dbn.v3.enums;

/**
 * The classification of the leg instrument
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LegInstrumentClass {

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

    private static final LegInstrumentClass[] BY_WIRE = new LegInstrumentClass[256];

    static {
        for (LegInstrumentClass value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LegInstrumentClass(char wire) {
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
    public static LegInstrumentClass get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
