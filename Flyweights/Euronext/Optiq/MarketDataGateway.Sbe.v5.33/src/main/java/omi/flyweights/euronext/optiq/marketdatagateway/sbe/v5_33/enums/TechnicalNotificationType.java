package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_33.enums;

/**
 * technicalNotificationType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TechnicalNotificationType {

    /**
     * Instrument_Book_Retransmission_End
     */
    INSTRUMENT_BOOK_RETRANSMISSION_END((short) 1),

    /**
     * Trade_Retransmission_Start
     */
    TRADE_RETRANSMISSION_START((short) 10),

    /**
     * Trade_Retransmission_End
     */
    TRADE_RETRANSMISSION_END((short) 11);

    private static final TechnicalNotificationType[] BY_WIRE = new TechnicalNotificationType[256];

    static {
        for (TechnicalNotificationType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TechnicalNotificationType(short wire) {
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
    public static TechnicalNotificationType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
