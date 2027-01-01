package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums;

/**
 * tradingGroupOrderEntryQualifier
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingGroupOrderEntryQualifier {

    /**
     * Order_EntryCancelModify_Disabled
     */
    ORDER_ENTRY_CANCEL_MODIFY_DISABLED((short) 0),

    /**
     * Order_EntryCancelModify_Enabled
     */
    ORDER_ENTRY_CANCEL_MODIFY_ENABLED((short) 1),

    /**
     * Cancel_and_Modify_Only
     */
    CANCEL_AND_MODIFY_ONLY((short) 2),

    /**
     * Cancel_Only
     */
    CANCEL_ONLY((short) 3),

    /**
     * tradingGroupOrderEntryQualifier
     */
    NO_VALUE((short) 255);

    private static final TradingGroupOrderEntryQualifier[] BY_WIRE = new TradingGroupOrderEntryQualifier[256];

    static {
        for (TradingGroupOrderEntryQualifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingGroupOrderEntryQualifier(short wire) {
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
    public static TradingGroupOrderEntryQualifier get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
