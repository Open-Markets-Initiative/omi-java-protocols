package omi.flyweights.finra.finraorf.tdds.dfi.v2_0.messages.application;

import omi.flyweights.finra.finraorf.tdds.dfi.v2_0.enums.PriceChangeIndicator;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_0.enums.SaleConditionLevel;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_0.enums.SessionIdentifier;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_0.types.Codec;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_0.types.Flyweight;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_0.types.Message;
import omi.flyweights.finra.finraorf.tdds.dfi.v2_0.types.TextView;

/**
 * Represents the TradeReportShortFormMessage message from the Tdds protocol.
 *
 * <p>
 * Economized trade report
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeReportShortFormMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Report Short Form Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 50;

    /**
     * Where {@link #sessionIdentifier()} starts, from the message's start.
     */
    public static final int SESSION_IDENTIFIER_OFFSET = 0;

    /**
     * Where {@link #retransmissionRequester()} starts, from the message's start.
     */
    public static final int RETRANSMISSION_REQUESTER_OFFSET = 1;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 3;

    /**
     * Where {@link #marketCenterOriginatorId()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_ORIGINATOR_ID_OFFSET = 11;

    /**
     * Where {@link #year()} starts, from the message's start.
     */
    public static final int YEAR_OFFSET = 13;

    /**
     * Where {@link #month()} starts, from the message's start.
     */
    public static final int MONTH_OFFSET = 17;

    /**
     * Where {@link #day()} starts, from the message's start.
     */
    public static final int DAY_OFFSET = 19;

    /**
     * Where {@link #hour()} starts, from the message's start.
     */
    public static final int HOUR_OFFSET = 21;

    /**
     * Where {@link #minute()} starts, from the message's start.
     */
    public static final int MINUTE_OFFSET = 23;

    /**
     * Where {@link #second()} starts, from the message's start.
     */
    public static final int SECOND_OFFSET = 25;

    /**
     * Where {@link #millisecond()} starts, from the message's start.
     */
    public static final int MILLISECOND_OFFSET = 27;

    /**
     * Where {@link #securitySymbolShort()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_SHORT_OFFSET = 30;

    /**
     * Where {@link #saleConditionLevel()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_LEVEL_OFFSET = 35;

    /**
     * Where {@link #tradePriceDenominator()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_DENOMINATOR_OFFSET = 36;

    /**
     * Where {@link #tradePriceShort()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_SHORT_OFFSET = 37;

    /**
     * Where {@link #reportVolumeShort()} starts, from the message's start.
     */
    public static final int REPORT_VOLUME_SHORT_OFFSET = 43;

    /**
     * Where {@link #priceChangeIndicator()} starts, from the message's start.
     */
    public static final int PRICE_CHANGE_INDICATOR_OFFSET = 49;

    private final TextView retransmissionRequesterView = new TextView(2, (byte) ' ', false, true);

    private final TextView marketCenterOriginatorIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView securitySymbolShortView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeReportShortFormMessage() {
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
     * This field indicates the market session of the message
     *
     * @return the value, or null when the protocol declares none for {@link #sessionIdentifierRaw()}
     */
    public SessionIdentifier sessionIdentifier() {
        return SessionIdentifier.get(sessionIdentifierRaw());
    }

    /**
     * This field indicates the market session of the message
     *
     * @return the value as it was sent
     */
    public char sessionIdentifierRaw() {
        return (char) (buffer.getByte(offset + SESSION_IDENTIFIER_OFFSET) & 0xFF);
    }

    /**
     * This field indicates if the message is an original transmission or retransmission
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView retransmissionRequester() {
        return retransmissionRequesterView.wrap(buffer, offset + RETRANSMISSION_REQUESTER_OFFSET);
    }

    /**
     * This field indicates if the message is an original transmission or retransmission
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long retransmissionRequesterRaw() {
        return (Codec.getShortBE(buffer, offset + RETRANSMISSION_REQUESTER_OFFSET) & 0xFFFFL);
    }

    /**
     * Message Sequence Number, at the beginning of each operational cycle, this number will be set to 00000000 of each data channel
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long messageSequenceNumber() {
        return Codec.getDigits(buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
    }

    /**
     * This field indicates the market center or system that originated the message that follows
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketCenterOriginatorId() {
        return marketCenterOriginatorIdView.wrap(buffer, offset + MARKET_CENTER_ORIGINATOR_ID_OFFSET);
    }

    /**
     * This field indicates the market center or system that originated the message that follows
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketCenterOriginatorIdRaw() {
        return (Codec.getShortBE(buffer, offset + MARKET_CENTER_ORIGINATOR_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * The year the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long year() {
        return Codec.getDigits(buffer, offset + YEAR_OFFSET, 4);
    }

    /**
     * The month the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long month() {
        return Codec.getDigits(buffer, offset + MONTH_OFFSET, 2);
    }

    /**
     * The day of the month the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long day() {
        return Codec.getDigits(buffer, offset + DAY_OFFSET, 2);
    }

    /**
     * The hour of the day the transaction occurred in military time
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long hour() {
        return Codec.getDigits(buffer, offset + HOUR_OFFSET, 2);
    }

    /**
     * The minute of the hour the transaction occurred.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long minute() {
        return Codec.getDigits(buffer, offset + MINUTE_OFFSET, 2);
    }

    /**
     * The second of the minute the transaction occurred
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long second() {
        return Codec.getDigits(buffer, offset + SECOND_OFFSET, 2);
    }

    /**
     * Participant or Processor that generated the message
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long millisecond() {
        return Codec.getDigits(buffer, offset + MILLISECOND_OFFSET, 3);
    }

    /**
     * This Security Symbol field indicates the security identifier assigned by FINRA for a given security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbolShort() {
        return securitySymbolShortView.wrap(buffer, offset + SECURITY_SYMBOL_SHORT_OFFSET);
    }

    /**
     * This Security Symbol field indicates the security identifier assigned by FINRA for a given security
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securitySymbolShortRaw() {
        return Codec.getUnsigned5BE(buffer, offset + SECURITY_SYMBOL_SHORT_OFFSET);
    }

    /**
     * This field is used to denote the sale condition associated with a trade transaction
     *
     * @return the value, or null when the protocol declares none for {@link #saleConditionLevelRaw()}
     */
    public SaleConditionLevel saleConditionLevel() {
        return SaleConditionLevel.get(saleConditionLevelRaw());
    }

    /**
     * This field is used to denote the sale condition associated with a trade transaction
     *
     * @return the value as it was sent
     */
    public char saleConditionLevelRaw() {
        return (char) (buffer.getByte(offset + SALE_CONDITION_LEVEL_OFFSET) & 0xFF);
    }

    /**
     * This field denotes the whole dollar and decimal digit composition for the Trade Price field
     *
     * @return the character
     */
    public char tradePriceDenominator() {
        return (char) (buffer.getByte(offset + TRADE_PRICE_DENOMINATOR_OFFSET) & 0xFF);
    }

    /**
     * This field indicates the trade price for the current transaction.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tradePriceShort() {
        return Codec.getDigits(buffer, offset + TRADE_PRICE_SHORT_OFFSET, 6);
    }

    /**
     * This field denotes the number of shares reported in the current Trade Report
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long reportVolumeShort() {
        return Codec.getDigits(buffer, offset + REPORT_VOLUME_SHORT_OFFSET, 6);
    }

    /**
     * The Price Change Indicator field indicates if the high, low, and/or last sale prices were impacted by the current trade transaction.
     *
     * @return the value, or null when the protocol declares none for {@link #priceChangeIndicatorRaw()}
     */
    public PriceChangeIndicator priceChangeIndicator() {
        return PriceChangeIndicator.get(priceChangeIndicatorRaw());
    }

    /**
     * The Price Change Indicator field indicates if the high, low, and/or last sale prices were impacted by the current trade transaction.
     *
     * @return the value as it was sent
     */
    public char priceChangeIndicatorRaw() {
        return (char) (buffer.getByte(offset + PRICE_CHANGE_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        SessionIdentifier sessionIdentifier = sessionIdentifier();
        if (sessionIdentifier == null) {
            builder.append("sessionIdentifier=").append(sessionIdentifierRaw());
        }
        else {
            builder.append("sessionIdentifier=").append(sessionIdentifier.name());
        }
        builder.append(", retransmissionRequester=").append(retransmissionRequester());
        builder.append(", messageSequenceNumber=");
        Codec.appendText(builder, buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
        builder.append(", marketCenterOriginatorId=").append(marketCenterOriginatorId());
        builder.append(", year=");
        Codec.appendText(builder, buffer, offset + YEAR_OFFSET, 4);
        builder.append(", month=");
        Codec.appendText(builder, buffer, offset + MONTH_OFFSET, 2);
        builder.append(", day=");
        Codec.appendText(builder, buffer, offset + DAY_OFFSET, 2);
        builder.append(", hour=");
        Codec.appendText(builder, buffer, offset + HOUR_OFFSET, 2);
        builder.append(", minute=");
        Codec.appendText(builder, buffer, offset + MINUTE_OFFSET, 2);
        builder.append(", second=");
        Codec.appendText(builder, buffer, offset + SECOND_OFFSET, 2);
        builder.append(", millisecond=");
        Codec.appendText(builder, buffer, offset + MILLISECOND_OFFSET, 3);
        builder.append(", securitySymbolShort=").append(securitySymbolShort());
        SaleConditionLevel saleConditionLevel = saleConditionLevel();
        if (saleConditionLevel == null) {
            builder.append(", saleConditionLevel=").append(saleConditionLevelRaw());
        }
        else {
            builder.append(", saleConditionLevel=").append(saleConditionLevel.name());
        }
        builder.append(", tradePriceDenominator=").append(tradePriceDenominator());
        builder.append(", tradePriceShort=");
        Codec.appendText(builder, buffer, offset + TRADE_PRICE_SHORT_OFFSET, 6);
        builder.append(", reportVolumeShort=");
        Codec.appendText(builder, buffer, offset + REPORT_VOLUME_SHORT_OFFSET, 6);
        PriceChangeIndicator priceChangeIndicator = priceChangeIndicator();
        if (priceChangeIndicator == null) {
            builder.append(", priceChangeIndicator=").append(priceChangeIndicatorRaw());
        }
        else {
            builder.append(", priceChangeIndicator=").append(priceChangeIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
