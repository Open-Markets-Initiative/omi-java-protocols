package omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v26_1_2.enums;

/**
 * The type of messages to be replayed.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RecoveryType {

    /**
     * Instrument Directory
     */
    INSTRUMENT_DIRECTORY((short) 0),

    /**
     * Order Book
     */
    ORDER_BOOK((short) 1),

    /**
     * Instrument Status
     */
    INSTRUMENT_STATUS((short) 4),

    /**
     * System Event
     */
    SYSTEM_EVENT((short) 6);

    private static final RecoveryType[] BY_WIRE = new RecoveryType[256];

    static {
        for (RecoveryType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RecoveryType(short wire) {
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
    public static RecoveryType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
