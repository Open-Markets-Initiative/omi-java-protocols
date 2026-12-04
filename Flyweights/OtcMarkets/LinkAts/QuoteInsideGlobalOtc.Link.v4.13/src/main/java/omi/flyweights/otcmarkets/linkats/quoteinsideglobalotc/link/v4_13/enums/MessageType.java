package omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * This message appears on all quote channels and indicates the beginning of a spin message cycle.
     */
    START_OF_SPIN_MESSAGE((short) 11),

    /**
     * This message appears on all quote channels and indicates the end of a spin message cycle.
     */
    END_OF_SPIN_MESSAGE((short) 12),

    /**
     * This message is sent out at 6 AM on all channels. The message can also be sent mid-day if a technical outage caused a temporary closure of the market.
     */
    MARKET_OPEN_MESSAGE((short) 13),

    /**
     * This message is sent out at 5 PM on all channels. The message can also be sent mid-day if a technical outage causes a temporary closure of the market.
     */
    MARKET_CLOSE_MESSAGE((short) 14),

    /**
     * The Security Message is included in all quote channels and provides basic security attribute information.
     */
    SECURITY_MESSAGE((short) 9),

    /**
     * This message is sent on the Quote Inside Channel and the Quote Inside with Global OTC data channel.
     */
    INSIDE_MESSAGE((short) 3),

    /**
     * Quote update information for the Quote Inside channel and the Quote Inside with Global OTC data channel.
     */
    INSIDE_UPDATE_MESSAGE((short) 4),

    /**
     * This message is sent on the Quote Inside Channel and the Quote Inside with Global OTC data channel.
     */
    FRACTIONAL_INSIDE_MESSAGE((short) 21),

    /**
     * Quote update information for the Quote Inside channel and the Quote Inside with Global OTC data channel.
     */
    FRACTIONAL_INSIDE_UPDATE_MESSAGE((short) 22),

    /**
     * The Security Message is included in all the quote channels and provides basic security attribute information.
     */
    FRACTIONAL_SECURITY_MESSAGE((short) 23);

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MessageType(short wire) {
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
    public static MessageType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
