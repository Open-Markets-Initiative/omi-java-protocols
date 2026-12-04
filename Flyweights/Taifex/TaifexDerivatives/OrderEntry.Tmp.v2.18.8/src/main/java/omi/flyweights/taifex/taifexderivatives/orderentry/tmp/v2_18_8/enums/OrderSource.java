package omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums;

/**
 * Order Source, naming the channel the order came through.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderSource {

    /**
     * Leased Line Or Vpn Or Closed Private Network
     */
    LEASED_LINE_OR_VPN_OR_CLOSED_PRIVATE_NETWORK('D'),

    /**
     * Application Program Interface
     */
    APPLICATION_PROGRAM_INTERFACE('A'),

    /**
     * Mobile Device
     */
    MOBILE_DEVICE('M'),

    /**
     * Web Site
     */
    WEB_SITE('W'),

    /**
     * Personal Computer
     */
    PERSONAL_COMPUTER('P'),

    /**
     * Voice
     */
    VOICE('V'),

    /**
     * In Writing Or By Telephone Or Telegram
     */
    IN_WRITING_OR_BY_TELEPHONE_OR_TELEGRAM('G');

    private static final OrderSource[] BY_WIRE = new OrderSource[256];

    static {
        for (OrderSource value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderSource(char wire) {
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
    public static OrderSource get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
