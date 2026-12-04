package omi.euronext.optiq.streamproregulatory.sbe.v6_69.enums;

import java.util.Optional;

/**
 * Template ID used to encode the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * HealthStatus
     */
    HEALTH_STATUS_MESSAGE(1103, "HealthStatus"),

    /**
     * Rts 1 Pre Trade Transparency Message
     */
    RTS_1_PRE_TRADE_TRANSPARENCY_MESSAGE(802, "Rts 1 Pre Trade Transparency Message"),

    /**
     * Rts 1 Post Trade Transparency Message
     */
    RTS_1_POST_TRADE_TRANSPARENCY_MESSAGE(803, "Rts 1 Post Trade Transparency Message"),

    /**
     * Rts 2 Post Trade Transparency Message
     */
    RTS_2_POST_TRADE_TRANSPARENCY_MESSAGE(804, "Rts 2 Post Trade Transparency Message"),

    /**
     * ChannelsConfigurationMessage
     */
    CHANNELS_CONFIGURATION_MESSAGE(805, "ChannelsConfigurationMessage");

    private final int wire;

    private final String description;

    TemplateId(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<TemplateId> fromWire(int wire) {
        return switch (wire) {
            case 1103 -> Optional.of(HEALTH_STATUS_MESSAGE);
            case 802 -> Optional.of(RTS_1_PRE_TRADE_TRANSPARENCY_MESSAGE);
            case 803 -> Optional.of(RTS_1_POST_TRADE_TRANSPARENCY_MESSAGE);
            case 804 -> Optional.of(RTS_2_POST_TRADE_TRANSPARENCY_MESSAGE);
            case 805 -> Optional.of(CHANNELS_CONFIGURATION_MESSAGE);
            default -> Optional.empty();
        };
    }
}
