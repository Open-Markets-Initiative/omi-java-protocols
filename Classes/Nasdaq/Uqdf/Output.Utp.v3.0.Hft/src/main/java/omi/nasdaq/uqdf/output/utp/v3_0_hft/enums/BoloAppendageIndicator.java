package omi.nasdaq.uqdf.output.utp.v3_0_hft.enums;

import java.util.Optional;

/**
 * BOLO Appendage Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BoloAppendageIndicator {

    /**
     * No Bolo Change
     */
    NO_BOLO_CHANGE('0', "No Bolo Change"),

    /**
     * No Bolo Can Be Calculated
     */
    NO_BOLO_CAN_BE_CALCULATED('1', "No Bolo Can Be Calculated"),

    /**
     * Short Form Bolo Appendage Attached
     */
    SHORT_FORM_BOLO_APPENDAGE_ATTACHED('2', "Short Form Bolo Appendage Attached"),

    /**
     * Long Form Bolo Appendage Attached
     */
    LONG_FORM_BOLO_APPENDAGE_ATTACHED('3', "Long Form Bolo Appendage Attached"),

    /**
     * Mpid Form Bolo Appendage Attached
     */
    MPID_FORM_BOLO_APPENDAGE_ATTACHED('5', "Mpid Form Bolo Appendage Attached");

    private final char wire;

    private final String description;

    BoloAppendageIndicator(char wire, String description) {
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
    public static Optional<BoloAppendageIndicator> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NO_BOLO_CHANGE);
            case '1' -> Optional.of(NO_BOLO_CAN_BE_CALCULATED);
            case '2' -> Optional.of(SHORT_FORM_BOLO_APPENDAGE_ATTACHED);
            case '3' -> Optional.of(LONG_FORM_BOLO_APPENDAGE_ATTACHED);
            case '5' -> Optional.of(MPID_FORM_BOLO_APPENDAGE_ATTACHED);
            default -> Optional.empty();
        };
    }
}
