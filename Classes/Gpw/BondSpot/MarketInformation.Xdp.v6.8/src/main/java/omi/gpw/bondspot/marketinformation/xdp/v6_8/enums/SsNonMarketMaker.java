package omi.gpw.bondspot.marketinformation.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Field should be ignored Short sale eligibility for a capacity different from market maker
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SsNonMarketMaker {

    /**
     * Short Sale Is Authorized
     */
    SHORT_SALE_IS_AUTHORIZED('Y', "Short Sale Is Authorized"),

    /**
     * Short Sale Is Forbidden Which The 561 Session Summary Message Words As Suspended
     */
    SHORT_SALE_IS_FORBIDDEN_WHICH_THE_561_SESSION_SUMMARY_MESSAGE_WORDS_AS_SUSPENDED('N', "Short Sale Is Forbidden Which The 561 Session Summary Message Words As Suspended"),

    /**
     * Not Significant For Warrants And Derivatives Instruments As Well As Instruments Traded On Ipo And To Segments
     */
    NOT_SIGNIFICANT_FOR_WARRANTS_AND_DERIVATIVES_INSTRUMENTS_AS_WELL_AS_INSTRUMENTS_TRADED_ON_IPO_AND_TO_SEGMENTS(' ', "Not Significant For Warrants And Derivatives Instruments As Well As Instruments Traded On Ipo And To Segments");

    private final char wire;

    private final String description;

    SsNonMarketMaker(char wire, String description) {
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
    public static Optional<SsNonMarketMaker> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(SHORT_SALE_IS_AUTHORIZED);
            case 'N' -> Optional.of(SHORT_SALE_IS_FORBIDDEN_WHICH_THE_561_SESSION_SUMMARY_MESSAGE_WORDS_AS_SUSPENDED);
            case ' ' -> Optional.of(NOT_SIGNIFICANT_FOR_WARRANTS_AND_DERIVATIVES_INSTRUMENTS_AS_WELL_AS_INSTRUMENTS_TRADED_ON_IPO_AND_TO_SEGMENTS);
            default -> Optional.empty();
        };
    }
}
