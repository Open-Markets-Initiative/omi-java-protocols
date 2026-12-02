package omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.enums;

/**
 * T8 Identifier of the message template
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * InstrumentDirectoryMessage
     */
    INSTRUMENT_DIRECTORY_MESSAGE((short) 1),

    /**
     * OptionsInstrumentStatusMessage
     */
    OPTIONS_INSTRUMENT_STATUS_MESSAGE((short) 2),

    /**
     * UnderlierInstrumentStatusMessage
     */
    UNDERLIER_INSTRUMENT_STATUS_MESSAGE((short) 3),

    /**
     * BrokenTradeMessage
     */
    BROKEN_TRADE_MESSAGE((short) 5),

    /**
     * CorrectedTradeMessage
     */
    CORRECTED_TRADE_MESSAGE((short) 6),

    /**
     * SnapshotCompleteMessage
     */
    SNAPSHOT_COMPLETE_MESSAGE((short) 7),

    /**
     * OrderAddedShortMessage
     */
    ORDER_ADDED_SHORT_MESSAGE((short) 10),

    /**
     * OrderAddedLongMessage
     */
    ORDER_ADDED_LONG_MESSAGE((short) 11),

    /**
     * OrderAddedExtendedMessage
     */
    ORDER_ADDED_EXTENDED_MESSAGE((short) 12),

    /**
     * OrderDeletedMessage
     */
    ORDER_DELETED_MESSAGE((short) 13),

    /**
     * OrderReducedMessage
     */
    ORDER_REDUCED_MESSAGE((short) 14),

    /**
     * OrderExecutedMessage
     */
    ORDER_EXECUTED_MESSAGE((short) 15),

    /**
     * ClearBookMessage
     */
    CLEAR_BOOK_MESSAGE((short) 18);

    private static final TemplateId[] BY_WIRE = new TemplateId[256];

    static {
        for (TemplateId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TemplateId(short wire) {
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
    public static TemplateId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
