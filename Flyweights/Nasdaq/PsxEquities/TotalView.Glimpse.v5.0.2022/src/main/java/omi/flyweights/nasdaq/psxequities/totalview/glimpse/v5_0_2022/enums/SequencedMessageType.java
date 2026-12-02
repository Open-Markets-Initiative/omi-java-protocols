package omi.flyweights.nasdaq.psxequities.totalview.glimpse.v5_0_2022.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * PSX GLIMPSE product is designed to support the same system event messages as the PSX TotalView-ITCH feed. On PSX GLIMPSE, PSX will send out system event messages for those events that occurred up to the time of the PSX GLIMPSE snapshot request.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Add Order - No MPID Attribution Message. This message will be generated for unattributed orders accepted by the Nasdaq PSX system. (Note: If a firm wants to display a MPID for unattributed orders, Nasdaq PSX recommends that it use the MPID of "NSDQ".)
     */
    ADD_ORDER_MESSAGE('A'),

    /**
     * Add Order with MPID Attribution Message. This message will be generated for attributed orders and quotations accepted by the Nasdaq PSX system.
     */
    ADD_ORDER_MPID_ATTRIBUTION_MESSAGE('F'),

    /**
     * At the start of each PSX GLIMPSE transmission, Nasdaq PSX will disseminate stock directory messages for all symbols in Nasdaq PSX execution system for the current trading day. Please note that the Symbol Directory spin may include halted issues. Firms must process the Trading Action message for current trading state information.
     */
    STOCK_DIRECTORY_MESSAGE('R'),

    /**
     * In the PSX GLIMPSE transmission, Nasdaq PSX will send out a Stock Trading Action message for only those Nasdaq, NYSE, and other regional exchanges issues that were eligible for trading during the current trading session.
     */
    STOCK_TRADING_ACTION_MESSAGE('H'),

    /**
     * Reg SHO Short Sale Price Test Restricted Indicator
     */
    REG_SHO_RESTRICTION_MESSAGE('Y'),

    /**
     * The Snapshot message reflects the Nasdaq PSX TotalView-ITCH sequence number at the time that the Nasdaq PSX GLIMPSE spin was requested.
     */
    END_OF_SNAPSHOT_MESSAGE('G'),

    /**
     * The Exchange uses this message to indicate the current Operational Status of a security to the trading community. An Operational Halt means that there has been an interruption of service on the identified security impacting only the designated Market Center. PSX GLIMPSE will distribute the Operational Halt message on a last seen basis.
     */
    OPERATIONAL_HALT_MESSAGE('h');

    private static final SequencedMessageType[] BY_WIRE = new SequencedMessageType[256];

    static {
        for (SequencedMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SequencedMessageType(char wire) {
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
    public static SequencedMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
