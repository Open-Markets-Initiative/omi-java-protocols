package omi.flyweights.cboe.c1options.marketlevel2.csm.v1_0_4.enums;

/**
 * The Template ID is for decoding the message.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * Security definitions describe an exchange’s products by name and trading parameters and associates those products with a product security ID.
     */
    SECURITY_DEFINITION_MESSAGE((short) 13),

    /**
     * Snapshot messages contain the current SecurityTradingStatus for a product and the complete state of the top N levels of the book
     */
    SNAPSHOT_FULL_REFRESH_MESSAGE((short) 17),

    /**
     * IncRefresh messages contain the current SecurityTradingStatus for a product and one or more instructions that indicate how the book structure has incrementally changed since the last book update.
     */
    INCREMENTAL_REFRESH_MESSAGE((short) 18),

    /**
     * Security Status messages contain the SecurityTradingStatus for a product
     */
    SECURITY_STATUS_MESSAGE((short) 19),

    /**
     * This message contains only a standard header. The heartbeat will repeat at a regular interval
     */
    HEARTBEAT_MESSAGE((short) 16);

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
