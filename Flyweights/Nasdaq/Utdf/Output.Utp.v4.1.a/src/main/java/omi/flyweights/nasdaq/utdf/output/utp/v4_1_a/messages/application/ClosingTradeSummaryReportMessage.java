package omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.messages.application;

import omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.enums.MarketCenterOriginator;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.enums.SubMarketCenterId;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.enums.TradingActionStateIndicator;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.groups.MarketCenterClosingPriceAndVolumeSummaryEntry;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.groups.MarketCenterClosingPriceAndVolumeSummaryList;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.types.Codec;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.types.Flyweight;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.types.Message;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_a.types.TextView;

/**
 * Represents the ClosingTradeSummaryReportMessage message from the Output protocol.
 *
 * <p>
 * Fractional Closing Trade Summary Report Message. Disseminated three times daily, last at End of Trading Reporting event, with attachments per market center
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ClosingTradeSummaryReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Closing Trade Summary Report Message";

    /**
     * The least length of the message in bytes, with no Market Center Closing Price And Volume Summary entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 73;

    /**
     * Where {@link #marketCenterOriginator()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_ORIGINATOR_OFFSET = 0;

    /**
     * Where {@link #subMarketCenterId()} starts, from the message's start.
     */
    public static final int SUB_MARKET_CENTER_ID_OFFSET = 1;

    /**
     * Where {@link #sipTimestamp()} starts, from the message's start.
     */
    public static final int SIP_TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 10;

    /**
     * Where {@link #participantToken()} starts, from the message's start.
     */
    public static final int PARTICIPANT_TOKEN_OFFSET = 18;

    /**
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 26;

    /**
     * Where {@link #dailyConsolidatedHighPrice()} starts, from the message's start.
     */
    public static final int DAILY_CONSOLIDATED_HIGH_PRICE_OFFSET = 37;

    /**
     * The decimal places of {@link #dailyConsolidatedHighPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DAILY_CONSOLIDATED_HIGH_PRICE_DECIMALS = 6;

    /**
     * Where {@link #dailyConsolidatedLowPrice()} starts, from the message's start.
     */
    public static final int DAILY_CONSOLIDATED_LOW_PRICE_OFFSET = 45;

    /**
     * The decimal places of {@link #dailyConsolidatedLowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DAILY_CONSOLIDATED_LOW_PRICE_DECIMALS = 6;

    /**
     * Where {@link #dailyConsolidatedClosingPrice()} starts, from the message's start.
     */
    public static final int DAILY_CONSOLIDATED_CLOSING_PRICE_OFFSET = 53;

    /**
     * The decimal places of {@link #dailyConsolidatedClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DAILY_CONSOLIDATED_CLOSING_PRICE_DECIMALS = 6;

    /**
     * Where {@link #consolidatedLastPriceOriginator()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_LAST_PRICE_ORIGINATOR_OFFSET = 61;

    /**
     * Where {@link #consolidatedVolume()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_VOLUME_OFFSET = 62;

    /**
     * The decimal places of {@link #consolidatedVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #tradingActionStateIndicator()} starts, from the message's start.
     */
    public static final int TRADING_ACTION_STATE_INDICATOR_OFFSET = 70;

    /**
     * Where {@link #numberOfMarketCenterAttachments()} starts, from the message's start.
     */
    public static final int NUMBER_OF_MARKET_CENTER_ATTACHMENTS_OFFSET = 71;

    /**
     * Where {@link #marketCenterClosingPriceAndVolumeSummary()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_CLOSING_PRICE_AND_VOLUME_SUMMARY_OFFSET = 73;

    private final TextView symbolLongView = new TextView(11, (byte) ' ', false, true);

    private final MarketCenterClosingPriceAndVolumeSummaryList marketCenterClosingPriceAndVolumeSummaryList = new MarketCenterClosingPriceAndVolumeSummaryList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ClosingTradeSummaryReportMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Market Center Closing Price And Volume Summary entries as {@link #numberOfMarketCenterAttachments()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = MARKET_CENTER_CLOSING_PRICE_AND_VOLUME_SUMMARY_OFFSET + (long) numberOfMarketCenterAttachments() * MarketCenterClosingPriceAndVolumeSummaryEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Market Center Originator
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterOriginatorRaw()}
     */
    public MarketCenterOriginator marketCenterOriginator() {
        return MarketCenterOriginator.get(marketCenterOriginatorRaw());
    }

    /**
     * Market Center Originator
     *
     * @return the value as it was sent
     */
    public char marketCenterOriginatorRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_ORIGINATOR_OFFSET) & 0xFF);
    }

    /**
     * Sub-Market Center ID
     *
     * @return the value, or null when the protocol declares none for {@link #subMarketCenterIdRaw()}
     */
    public SubMarketCenterId subMarketCenterId() {
        return SubMarketCenterId.get(subMarketCenterIdRaw());
    }

    /**
     * Sub-Market Center ID
     *
     * @return the value as it was sent
     */
    public char subMarketCenterIdRaw() {
        return (char) (buffer.getByte(offset + SUB_MARKET_CENTER_ID_OFFSET) & 0xFF);
    }

    /**
     * SIP Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sipTimestamp() {
        return Codec.getLongBE(buffer, offset + SIP_TIMESTAMP_OFFSET);
    }

    /**
     * Participant Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Participant Token
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long participantToken() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_TOKEN_OFFSET);
    }

    /**
     * Security symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolLong() {
        return symbolLongView.wrap(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * Daily Consolidated High Price
     *
     * @return the raw integer, the value times ten to the power of DAILY_CONSOLIDATED_HIGH_PRICE_DECIMALS
     */
    public long dailyConsolidatedHighPrice() {
        return Codec.getLongBE(buffer, offset + DAILY_CONSOLIDATED_HIGH_PRICE_OFFSET);
    }

    /**
     * Daily Consolidated Low Price
     *
     * @return the raw integer, the value times ten to the power of DAILY_CONSOLIDATED_LOW_PRICE_DECIMALS
     */
    public long dailyConsolidatedLowPrice() {
        return Codec.getLongBE(buffer, offset + DAILY_CONSOLIDATED_LOW_PRICE_OFFSET);
    }

    /**
     * Daily Consolidated Closing Price
     *
     * @return the raw integer, the value times ten to the power of DAILY_CONSOLIDATED_CLOSING_PRICE_DECIMALS
     */
    public long dailyConsolidatedClosingPrice() {
        return Codec.getLongBE(buffer, offset + DAILY_CONSOLIDATED_CLOSING_PRICE_OFFSET);
    }

    /**
     * Market Center Originator for consolidated last price
     *
     * @return the character
     */
    public char consolidatedLastPriceOriginator() {
        return (char) (buffer.getByte(offset + CONSOLIDATED_LAST_PRICE_ORIGINATOR_OFFSET) & 0xFF);
    }

    /**
     * Consolidated Volume, 6 implied decimal places
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_VOLUME_DECIMALS
     */
    public long consolidatedVolume() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_VOLUME_OFFSET);
    }

    /**
     * Trading Action Code
     *
     * @return the value, or null when the protocol declares none for {@link #tradingActionStateIndicatorRaw()}
     */
    public TradingActionStateIndicator tradingActionStateIndicator() {
        return TradingActionStateIndicator.get(tradingActionStateIndicatorRaw());
    }

    /**
     * Trading Action Code
     *
     * @return the value as it was sent
     */
    public char tradingActionStateIndicatorRaw() {
        return (char) (buffer.getByte(offset + TRADING_ACTION_STATE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Number of Market Center Attachments
     *
     * @return the value
     */
    public int numberOfMarketCenterAttachments() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_MARKET_CENTER_ATTACHMENTS_OFFSET) & 0xFFFF;
    }

    /**
     * Market Center Closing Price and Volume Summary attachment following the Closing Trade Summary Report Message. Repeats Number of Market Center Attachments times.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfMarketCenterAttachments()} counts
     */
    public MarketCenterClosingPriceAndVolumeSummaryList marketCenterClosingPriceAndVolumeSummary() {
        return marketCenterClosingPriceAndVolumeSummaryList.wrap(buffer, offset + MARKET_CENTER_CLOSING_PRICE_AND_VOLUME_SUMMARY_OFFSET, numberOfMarketCenterAttachments());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MarketCenterOriginator marketCenterOriginator = marketCenterOriginator();
        if (marketCenterOriginator == null) {
            builder.append("marketCenterOriginator=").append(marketCenterOriginatorRaw());
        }
        else {
            builder.append("marketCenterOriginator=").append(marketCenterOriginator.name());
        }
        SubMarketCenterId subMarketCenterId = subMarketCenterId();
        if (subMarketCenterId == null) {
            builder.append(", subMarketCenterId=").append(subMarketCenterIdRaw());
        }
        else {
            builder.append(", subMarketCenterId=").append(subMarketCenterId.name());
        }
        builder.append(", sipTimestamp=").append(sipTimestamp());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", participantToken=").append(Long.toUnsignedString(participantToken()));
        builder.append(", symbolLong=").append(symbolLong());
        builder.append(", dailyConsolidatedHighPrice=").append(Long.toUnsignedString(dailyConsolidatedHighPrice()));
        builder.append(", dailyConsolidatedLowPrice=").append(Long.toUnsignedString(dailyConsolidatedLowPrice()));
        builder.append(", dailyConsolidatedClosingPrice=").append(Long.toUnsignedString(dailyConsolidatedClosingPrice()));
        builder.append(", consolidatedLastPriceOriginator=").append(consolidatedLastPriceOriginator());
        builder.append(", consolidatedVolume=").append(Long.toUnsignedString(consolidatedVolume()));
        TradingActionStateIndicator tradingActionStateIndicator = tradingActionStateIndicator();
        if (tradingActionStateIndicator == null) {
            builder.append(", tradingActionStateIndicator=").append(tradingActionStateIndicatorRaw());
        }
        else {
            builder.append(", tradingActionStateIndicator=").append(tradingActionStateIndicator.name());
        }
        builder.append(", numberOfMarketCenterAttachments=").append(numberOfMarketCenterAttachments());
        builder.append(", marketCenterClosingPriceAndVolumeSummary=[");
        MarketCenterClosingPriceAndVolumeSummaryList entries = marketCenterClosingPriceAndVolumeSummary();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
