package omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v4_0_2026.messages.application;

import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v4_0_2026.enums.SecurityClass;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v4_0_2026.types.Codec;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v4_0_2026.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v4_0_2026.types.Message;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v4_0_2026.types.TextView;

/**
 * Represents the EndOfDayTradeSummaryMessage message from the NlsPlus protocol.
 *
 * <p>
 * At the close of each trading day, Nasdaq will disseminate end of day trade summary messages for all active Nasdaq- and non-Nasdaq-listed securities.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EndOfDayTradeSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "End Of Day Trade Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 57;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #issueSymbol()} starts, from the message's start.
     */
    public static final int ISSUE_SYMBOL_OFFSET = 8;

    /**
     * Where {@link #securityClass()} starts, from the message's start.
     */
    public static final int SECURITY_CLASS_OFFSET = 16;

    /**
     * Where {@link #consolidatedHighPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_HIGH_PRICE_OFFSET = 17;

    /**
     * The decimal places of {@link #consolidatedHighPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_HIGH_PRICE_DECIMALS = 4;

    /**
     * Where {@link #consolidatedLowPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_LOW_PRICE_OFFSET = 25;

    /**
     * The decimal places of {@link #consolidatedLowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_LOW_PRICE_DECIMALS = 4;

    /**
     * Where {@link #consolidatedClosingPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_CLOSING_PRICE_OFFSET = 33;

    /**
     * The decimal places of {@link #consolidatedClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_CLOSING_PRICE_DECIMALS = 4;

    /**
     * Where {@link #consolidatedVolume()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_VOLUME_OFFSET = 41;

    /**
     * The decimal places of {@link #consolidatedVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #consolidatedOpenPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_OPEN_PRICE_OFFSET = 49;

    /**
     * The decimal places of {@link #consolidatedOpenPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_OPEN_PRICE_DECIMALS = 4;

    private final TextView issueSymbolView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EndOfDayTradeSummaryMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Nasdaq internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Timestamp
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsigned6BE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Denotes the Nasdaq-assigned issue symbol of the security for which the trade report is being generated.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueSymbol() {
        return issueSymbolView.wrap(buffer, offset + ISSUE_SYMBOL_OFFSET);
    }

    /**
     * Denotes the Nasdaq-assigned issue symbol of the security for which the trade report is being generated.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issueSymbolRaw() {
        return Codec.getLongBE(buffer, offset + ISSUE_SYMBOL_OFFSET);
    }

    /**
     * Indicates the primary listing market for the issue.
     *
     * @return the value, or null when the protocol declares none for {@link #securityClassRaw()}
     */
    public SecurityClass securityClass() {
        return SecurityClass.get(securityClassRaw());
    }

    /**
     * Indicates the primary listing market for the issue.
     *
     * @return the value as it was sent
     */
    public char securityClassRaw() {
        return (char) (buffer.getByte(offset + SECURITY_CLASS_OFFSET) & 0xFF);
    }

    /**
     * The highest price of any high/low eligible transaction on Tapes A, B or C received on the trading day.
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_HIGH_PRICE_DECIMALS
     */
    public long consolidatedHighPrice() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_HIGH_PRICE_OFFSET);
    }

    /**
     * The lowest price of any high/low eligible transaction on Tapes A, B or C received on the trading day.
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_LOW_PRICE_DECIMALS
     */
    public long consolidatedLowPrice() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_LOW_PRICE_OFFSET);
    }

    /**
     * The final last sale eligible transaction on Tapes A, B or C received on the trading day.
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_CLOSING_PRICE_DECIMALS
     */
    public long consolidatedClosingPrice() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_CLOSING_PRICE_OFFSET);
    }

    /**
     * Reflects the volume for the Issue Symbol as reported on the consolidated market data feed at the time that the trade message was generated.
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_VOLUME_DECIMALS
     */
    public long consolidatedVolume() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_VOLUME_OFFSET);
    }

    /**
     * The first last sale eligible transactions received on the trading day for Tapes A, B or C.
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_OPEN_PRICE_DECIMALS
     */
    public long consolidatedOpenPrice() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_OPEN_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", issueSymbol=").append(issueSymbol());
        SecurityClass securityClass = securityClass();
        if (securityClass == null) {
            builder.append(", securityClass=").append(securityClassRaw());
        }
        else {
            builder.append(", securityClass=").append(securityClass.name());
        }
        builder.append(", consolidatedHighPrice=").append(Long.toUnsignedString(consolidatedHighPrice()));
        builder.append(", consolidatedLowPrice=").append(Long.toUnsignedString(consolidatedLowPrice()));
        builder.append(", consolidatedClosingPrice=").append(Long.toUnsignedString(consolidatedClosingPrice()));
        builder.append(", consolidatedVolume=").append(Long.toUnsignedString(consolidatedVolume()));
        builder.append(", consolidatedOpenPrice=").append(Long.toUnsignedString(consolidatedOpenPrice()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
