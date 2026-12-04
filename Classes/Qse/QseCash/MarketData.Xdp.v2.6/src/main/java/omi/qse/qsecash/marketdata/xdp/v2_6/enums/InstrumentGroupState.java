package omi.qse.qsecash.marketdata.xdp.v2_6.enums;

import java.util.Optional;

/**
 * For NSC traded instrument-groups only
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentGroupState {

    /**
     * Pre Opening
     */
    PRE_OPENING('P', "Pre Opening"),

    /**
     * Beginning Of Day Consultation
     */
    BEGINNING_OF_DAY_CONSULTATION('C', "Beginning Of Day Consultation"),

    /**
     * Opening
     */
    OPENING('O', "Opening"),

    /**
     * Market Session
     */
    MARKET_SESSION('S', "Market Session"),

    /**
     * Trading At Last
     */
    TRADING_AT_LAST('R', "Trading At Last"),

    /**
     * Surveillance Intervention
     */
    SURVEILLANCE_INTERVENTION('N', "Surveillance Intervention"),

    /**
     * End Of Day Inquiry
     */
    END_OF_DAY_INQUIRY('F', "End Of Day Inquiry"),

    /**
     * Interrupted
     */
    INTERRUPTED('Z', "Interrupted"),

    /**
     * Forbidden
     */
    FORBIDDEN('I', "Forbidden");

    private final char wire;

    private final String description;

    InstrumentGroupState(char wire, String description) {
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
    public static Optional<InstrumentGroupState> fromWire(char wire) {
        return switch (wire) {
            case 'P' -> Optional.of(PRE_OPENING);
            case 'C' -> Optional.of(BEGINNING_OF_DAY_CONSULTATION);
            case 'O' -> Optional.of(OPENING);
            case 'S' -> Optional.of(MARKET_SESSION);
            case 'R' -> Optional.of(TRADING_AT_LAST);
            case 'N' -> Optional.of(SURVEILLANCE_INTERVENTION);
            case 'F' -> Optional.of(END_OF_DAY_INQUIRY);
            case 'Z' -> Optional.of(INTERRUPTED);
            case 'I' -> Optional.of(FORBIDDEN);
            default -> Optional.empty();
        };
    }
}
