package omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums;

import java.util.Optional;

/**
 * Order Source, naming the channel the order came through.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderSource {

    /**
     * Leased Line Or Vpn Or Closed Private Network
     */
    LEASED_LINE_OR_VPN_OR_CLOSED_PRIVATE_NETWORK('D', "Leased Line Or Vpn Or Closed Private Network"),

    /**
     * Application Program Interface
     */
    APPLICATION_PROGRAM_INTERFACE('A', "Application Program Interface"),

    /**
     * Mobile Device
     */
    MOBILE_DEVICE('M', "Mobile Device"),

    /**
     * Web Site
     */
    WEB_SITE('W', "Web Site"),

    /**
     * Personal Computer
     */
    PERSONAL_COMPUTER('P', "Personal Computer"),

    /**
     * Voice
     */
    VOICE('V', "Voice"),

    /**
     * In Writing Or By Telephone Or Telegram
     */
    IN_WRITING_OR_BY_TELEPHONE_OR_TELEGRAM('G', "In Writing Or By Telephone Or Telegram");

    private final char wire;

    private final String description;

    OrderSource(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<OrderSource> fromWire(char wire) {
        return switch (wire) {
            case 'D' -> Optional.of(LEASED_LINE_OR_VPN_OR_CLOSED_PRIVATE_NETWORK);
            case 'A' -> Optional.of(APPLICATION_PROGRAM_INTERFACE);
            case 'M' -> Optional.of(MOBILE_DEVICE);
            case 'W' -> Optional.of(WEB_SITE);
            case 'P' -> Optional.of(PERSONAL_COMPUTER);
            case 'V' -> Optional.of(VOICE);
            case 'G' -> Optional.of(IN_WRITING_OR_BY_TELEPHONE_OR_TELEGRAM);
            default -> Optional.empty();
        };
    }
}
