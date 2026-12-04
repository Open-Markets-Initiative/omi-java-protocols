package omi.flyweights.euronext.optiq.streamproregulatory.sbe.v6_69.enums;

/**
 * Template ID used to encode the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * HealthStatus
     */
    HEALTH_STATUS_MESSAGE(1103),

    /**
     * Rts 1 Pre Trade Transparency Message
     */
    RTS_1_PRE_TRADE_TRANSPARENCY_MESSAGE(802),

    /**
     * Rts 1 Post Trade Transparency Message
     */
    RTS_1_POST_TRADE_TRANSPARENCY_MESSAGE(803),

    /**
     * Rts 2 Post Trade Transparency Message
     */
    RTS_2_POST_TRADE_TRANSPARENCY_MESSAGE(804),

    /**
     * ChannelsConfigurationMessage
     */
    CHANNELS_CONFIGURATION_MESSAGE(805);

    private static final TemplateId[] VALUES = values();

    private final int wire;

    TemplateId(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TemplateId get(int wire) {
        for (TemplateId value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
