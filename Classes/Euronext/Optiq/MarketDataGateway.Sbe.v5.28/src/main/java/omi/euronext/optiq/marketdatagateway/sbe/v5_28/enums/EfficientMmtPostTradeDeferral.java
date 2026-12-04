package omi.euronext.optiq.marketdatagateway.sbe.v5_28.enums;

import java.util.Optional;

/**
 * efficientMMTPostTradeDeferral
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EfficientMmtPostTradeDeferral {

    /**
     * LMTF
     */
    LMTF('1', "LMTF"),

    /**
     * DATF
     */
    DATF('2', "DATF"),

    /**
     * VOLO
     */
    VOLO('3', "VOLO"),

    /**
     * FWAF
     */
    FWAF('4', "FWAF"),

    /**
     * IDAF
     */
    IDAF('5', "IDAF"),

    /**
     * VOLW
     */
    VOLW('6', "VOLW"),

    /**
     * FULF
     */
    FULF('7', "FULF"),

    /**
     * FULA
     */
    FULA('8', "FULA"),

    /**
     * FULV
     */
    FULV('9', "FULV"),

    /**
     * FULJ
     */
    FULJ('V', "FULJ"),

    /**
     * COAF
     */
    COAF('W', "COAF"),

    /**
     * Not_Applicable
     */
    NOT_APPLICABLE('-', "Not_Applicable"),

    /**
     * efficientMMTPostTradeDeferral
     */
    NO_VALUE('0', "efficientMMTPostTradeDeferral");

    private final char wire;

    private final String description;

    EfficientMmtPostTradeDeferral(char wire, String description) {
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
    public static Optional<EfficientMmtPostTradeDeferral> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(LMTF);
            case '2' -> Optional.of(DATF);
            case '3' -> Optional.of(VOLO);
            case '4' -> Optional.of(FWAF);
            case '5' -> Optional.of(IDAF);
            case '6' -> Optional.of(VOLW);
            case '7' -> Optional.of(FULF);
            case '8' -> Optional.of(FULA);
            case '9' -> Optional.of(FULV);
            case 'V' -> Optional.of(FULJ);
            case 'W' -> Optional.of(COAF);
            case '-' -> Optional.of(NOT_APPLICABLE);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
