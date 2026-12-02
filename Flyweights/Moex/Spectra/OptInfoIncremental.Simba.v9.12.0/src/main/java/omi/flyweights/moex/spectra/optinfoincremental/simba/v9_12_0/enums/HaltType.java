package omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.enums;

/**
 * HaltType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum HaltType {

    /**
     * Empty all halts on client
     */
    EMPTY_HALTS((short) 0),

    /**
     * Session
     */
    SESSION((short) 1),

    /**
     * Section
     */
    SECTION((short) 2),

    /**
     * Section and trade mode
     */
    SECTION_AND_TRADE_MODE((short) 3),

    /**
     * Futures base contract
     */
    FUT_BASE_CONTRACT((short) 4),

    /**
     * Instruments from trade mode
     */
    INSTRUMENTS_FROM_TRADE_MODE((short) 5),

    /**
     * Instruments from trade mode and futures base contract
     */
    INSTRUMENTS_FROM_TRADE_MODE_AND_FUT_BASE_CONTRACT((short) 6),

    /**
     * Group instruments
     */
    GROUP_INSTRUMENTS((short) 7),

    /**
     * Group instruments and futures base contract
     */
    GROUP_INSTRUMENTS_AND_FUT_BASE_CONTRACT((short) 8);

    private static final HaltType[] BY_WIRE = new HaltType[256];

    static {
        for (HaltType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    HaltType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static HaltType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
