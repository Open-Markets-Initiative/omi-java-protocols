package omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.messages.application;

import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.enums.ConsolidatedPriceChangeIndicator;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.enums.MarketCenterOriginator;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.enums.ParticipantPriceChangeIndicator;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.enums.SubMarketCenterId;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.enums.TradeThroughExemptFlag;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.types.Codec;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.types.Flyweight;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.types.Message;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_c.types.TextView;

/**
 * Represents the FractionalTradeReportMessageShortFormMessage message from the Output protocol.
 *
 * <p>
 * Fractional Short-format Trade Report Message. Introduced with the Fractional Share Release on February 23, 2026.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FractionalTradeReportMessageShortFormMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fractional Trade Report Message Short Form Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 64;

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
     * Where {@link #timestamp1()} starts, from the message's start.
     */
    public static final int TIMESTAMP_1_OFFSET = 10;

    /**
     * Where {@link #participantToken()} starts, from the message's start.
     */
    public static final int PARTICIPANT_TOKEN_OFFSET = 18;

    /**
     * Where {@link #timestamp2()} starts, from the message's start.
     */
    public static final int TIMESTAMP_2_OFFSET = 26;

    /**
     * Where {@link #symbolShort()} starts, from the message's start.
     */
    public static final int SYMBOL_SHORT_OFFSET = 34;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 39;

    /**
     * Where {@link #tradePriceShort()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_SHORT_OFFSET = 47;

    /**
     * The decimal places of {@link #tradePriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #tradeVolume()} starts, from the message's start.
     */
    public static final int TRADE_VOLUME_OFFSET = 49;

    /**
     * The decimal places of {@link #tradeVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #saleCondition()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_OFFSET = 57;

    /**
     * Where {@link #tradeThroughExemptFlag()} starts, from the message's start.
     */
    public static final int TRADE_THROUGH_EXEMPT_FLAG_OFFSET = 61;

    /**
     * Where {@link #consolidatedPriceChangeIndicator()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_PRICE_CHANGE_INDICATOR_OFFSET = 62;

    /**
     * Where {@link #participantPriceChangeIndicator()} starts, from the message's start.
     */
    public static final int PARTICIPANT_PRICE_CHANGE_INDICATOR_OFFSET = 63;

    private final TextView symbolShortView = new TextView(5, (byte) ' ', false, true);

    private final TextView saleConditionView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FractionalTradeReportMessageShortFormMessage() {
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
    public long timestamp1() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_1_OFFSET);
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
     * FINRA Timestamp, nanoseconds since Epoch. Set to 0 if from an exchange
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp2() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_2_OFFSET);
    }

    /**
     * Security symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolShort() {
        return symbolShortView.wrap(buffer, offset + SYMBOL_SHORT_OFFSET);
    }

    /**
     * Security symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolShortRaw() {
        return Codec.getUnsigned5BE(buffer, offset + SYMBOL_SHORT_OFFSET);
    }

    /**
     * Trade Id, unique per participant per sub market center per symbol per session
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongBE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * Trade Price, 2 implied decimal places
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_SHORT_DECIMALS
     */
    public int tradePriceShort() {
        return Codec.getShortBE(buffer, offset + TRADE_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Trade Volume, 6 implied decimal places
     *
     * @return the raw integer, the value times ten to the power of TRADE_VOLUME_DECIMALS
     */
    public long tradeVolume() {
        return Codec.getLongBE(buffer, offset + TRADE_VOLUME_OFFSET);
    }

    /**
     * Sale Condition, Level1/Level2/Level3/Level4 byte values
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView saleCondition() {
        return saleConditionView.wrap(buffer, offset + SALE_CONDITION_OFFSET);
    }

    /**
     * Sale Condition, Level1/Level2/Level3/Level4 byte values
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long saleConditionRaw() {
        return (Codec.getIntBE(buffer, offset + SALE_CONDITION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Trade Through Exempt Flag
     *
     * @return the value, or null when the protocol declares none for {@link #tradeThroughExemptFlagRaw()}
     */
    public TradeThroughExemptFlag tradeThroughExemptFlag() {
        return TradeThroughExemptFlag.get(tradeThroughExemptFlagRaw());
    }

    /**
     * Trade Through Exempt Flag
     *
     * @return the value as it was sent
     */
    public char tradeThroughExemptFlagRaw() {
        return (char) (buffer.getByte(offset + TRADE_THROUGH_EXEMPT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Consolidated Price Change Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #consolidatedPriceChangeIndicatorRaw()}
     */
    public ConsolidatedPriceChangeIndicator consolidatedPriceChangeIndicator() {
        return ConsolidatedPriceChangeIndicator.get(consolidatedPriceChangeIndicatorRaw());
    }

    /**
     * Consolidated Price Change Indicator
     *
     * @return the value as it was sent
     */
    public char consolidatedPriceChangeIndicatorRaw() {
        return (char) (buffer.getByte(offset + CONSOLIDATED_PRICE_CHANGE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Participant Price Change Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #participantPriceChangeIndicatorRaw()}
     */
    public ParticipantPriceChangeIndicator participantPriceChangeIndicator() {
        return ParticipantPriceChangeIndicator.get(participantPriceChangeIndicatorRaw());
    }

    /**
     * Participant Price Change Indicator
     *
     * @return the value as it was sent
     */
    public char participantPriceChangeIndicatorRaw() {
        return (char) (buffer.getByte(offset + PARTICIPANT_PRICE_CHANGE_INDICATOR_OFFSET) & 0xFF);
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
        builder.append(", timestamp1=").append(timestamp1());
        builder.append(", participantToken=").append(Long.toUnsignedString(participantToken()));
        builder.append(", timestamp2=").append(timestamp2());
        builder.append(", symbolShort=").append(symbolShort());
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", tradePriceShort=").append(tradePriceShort());
        builder.append(", tradeVolume=").append(Long.toUnsignedString(tradeVolume()));
        builder.append(", saleCondition=").append(saleCondition());
        TradeThroughExemptFlag tradeThroughExemptFlag = tradeThroughExemptFlag();
        if (tradeThroughExemptFlag == null) {
            builder.append(", tradeThroughExemptFlag=").append(tradeThroughExemptFlagRaw());
        }
        else {
            builder.append(", tradeThroughExemptFlag=").append(tradeThroughExemptFlag.name());
        }
        ConsolidatedPriceChangeIndicator consolidatedPriceChangeIndicator = consolidatedPriceChangeIndicator();
        if (consolidatedPriceChangeIndicator == null) {
            builder.append(", consolidatedPriceChangeIndicator=").append(consolidatedPriceChangeIndicatorRaw());
        }
        else {
            builder.append(", consolidatedPriceChangeIndicator=").append(consolidatedPriceChangeIndicator.name());
        }
        ParticipantPriceChangeIndicator participantPriceChangeIndicator = participantPriceChangeIndicator();
        if (participantPriceChangeIndicator == null) {
            builder.append(", participantPriceChangeIndicator=").append(participantPriceChangeIndicatorRaw());
        }
        else {
            builder.append(", participantPriceChangeIndicator=").append(participantPriceChangeIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
