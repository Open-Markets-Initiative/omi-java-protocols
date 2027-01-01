package omi.flyweights.nasdaq.utdf.output.utp.v1_5.messages.application;

import omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums.ConsolidatedPriceChangeIndicator;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums.Level1;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums.Level2;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums.Level3;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums.MarketCenterOriginatorId;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums.ParticipantPriceChangeIndicator;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums.SubMarketCenterId;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.types.Codec;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.types.Flyweight;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.types.Message;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.types.TextView;

/**
 * Represents the TradeReportMessageShortFormMessage message from the Output protocol.
 *
 * <p>
 * Used to disseminate Trade Reports
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeReportMessageShortFormMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Report Message Short Form Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 58;

    /**
     * Where {@link #marketCenterOriginatorId()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_ORIGINATOR_ID_OFFSET = 0;

    /**
     * Where {@link #subMarketCenterId()} starts, from the message's start.
     */
    public static final int SUB_MARKET_CENTER_ID_OFFSET = 1;

    /**
     * Where {@link #sipTimestamp()} starts, from the message's start.
     */
    public static final int SIP_TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #participantTimestamp()} starts, from the message's start.
     */
    public static final int PARTICIPANT_TIMESTAMP_OFFSET = 10;

    /**
     * Where {@link #participantToken()} starts, from the message's start.
     */
    public static final int PARTICIPANT_TOKEN_OFFSET = 18;

    /**
     * Where {@link #finraTimestamp()} starts, from the message's start.
     */
    public static final int FINRA_TIMESTAMP_OFFSET = 26;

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
     * Where {@link #tradeVolumeShort()} starts, from the message's start.
     */
    public static final int TRADE_VOLUME_SHORT_OFFSET = 49;

    /**
     * Where {@link #level1()} starts, from the message's start.
     */
    public static final int LEVEL_1_OFFSET = 51;

    /**
     * Where {@link #level2()} starts, from the message's start.
     */
    public static final int LEVEL_2_OFFSET = 52;

    /**
     * Where {@link #level3()} starts, from the message's start.
     */
    public static final int LEVEL_3_OFFSET = 53;

    /**
     * Where {@link #level4()} starts, from the message's start.
     */
    public static final int LEVEL_4_OFFSET = 54;

    /**
     * Where {@link #tradeThroughExemptFlag()} starts, from the message's start.
     */
    public static final int TRADE_THROUGH_EXEMPT_FLAG_OFFSET = 55;

    /**
     * Where {@link #consolidatedPriceChangeIndicator()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_PRICE_CHANGE_INDICATOR_OFFSET = 56;

    /**
     * Where {@link #participantPriceChangeIndicator()} starts, from the message's start.
     */
    public static final int PARTICIPANT_PRICE_CHANGE_INDICATOR_OFFSET = 57;

    private final TextView symbolShortView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeReportMessageShortFormMessage() {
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
     * Market Center Originator ID
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterOriginatorIdRaw()}
     */
    public MarketCenterOriginatorId marketCenterOriginatorId() {
        return MarketCenterOriginatorId.get(marketCenterOriginatorIdRaw());
    }

    /**
     * Market Center Originator ID
     *
     * @return the value as it was sent
     */
    public char marketCenterOriginatorIdRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_ORIGINATOR_ID_OFFSET) & 0xFF);
    }

    /**
     * Sub Market Center ID
     *
     * @return the value, or null when the protocol declares none for {@link #subMarketCenterIdRaw()}
     */
    public SubMarketCenterId subMarketCenterId() {
        return SubMarketCenterId.get(subMarketCenterIdRaw());
    }

    /**
     * Sub Market Center ID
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
    public long participantTimestamp() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_TIMESTAMP_OFFSET);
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
     * FINRA Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long finraTimestamp() {
        return Codec.getLongBE(buffer, offset + FINRA_TIMESTAMP_OFFSET);
    }

    /**
     * Security Identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolShort() {
        return symbolShortView.wrap(buffer, offset + SYMBOL_SHORT_OFFSET);
    }

    /**
     * Security Identifier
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
     * Trade Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongBE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * Trade Price Short
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_SHORT_DECIMALS
     */
    public int tradePriceShort() {
        return Codec.getShortBE(buffer, offset + TRADE_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Trade Volume Short
     *
     * @return the value
     */
    public int tradeVolumeShort() {
        return Codec.getShortBE(buffer, offset + TRADE_VOLUME_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Settlement Type
     *
     * @return the value, or null when the protocol declares none for {@link #level1Raw()}
     */
    public Level1 level1() {
        return Level1.get(level1Raw());
    }

    /**
     * Settlement Type
     *
     * @return the value as it was sent
     */
    public char level1Raw() {
        return (char) (buffer.getByte(offset + LEVEL_1_OFFSET) & 0xFF);
    }

    /**
     * Reason for TT Exemption
     *
     * @return the value, or null when the protocol declares none for {@link #level2Raw()}
     */
    public Level2 level2() {
        return Level2.get(level2Raw());
    }

    /**
     * Reason for TT Exemption
     *
     * @return the value as it was sent
     */
    public char level2Raw() {
        return (char) (buffer.getByte(offset + LEVEL_2_OFFSET) & 0xFF);
    }

    /**
     * Extended Hours or Sold
     *
     * @return the value, or null when the protocol declares none for {@link #level3Raw()}
     */
    public Level3 level3() {
        return Level3.get(level3Raw());
    }

    /**
     * Extended Hours or Sold
     *
     * @return the value as it was sent
     */
    public char level3Raw() {
        return (char) (buffer.getByte(offset + LEVEL_3_OFFSET) & 0xFF);
    }

    /**
     * SRO Trade Detail
     *
     * @return the character
     */
    public char level4() {
        return (char) (buffer.getByte(offset + LEVEL_4_OFFSET) & 0xFF);
    }

    /**
     * Trade Through Exempt Flag
     *
     * @return the character
     */
    public char tradeThroughExemptFlag() {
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
        MarketCenterOriginatorId marketCenterOriginatorId = marketCenterOriginatorId();
        if (marketCenterOriginatorId == null) {
            builder.append("marketCenterOriginatorId=").append(marketCenterOriginatorIdRaw());
        }
        else {
            builder.append("marketCenterOriginatorId=").append(marketCenterOriginatorId.name());
        }
        SubMarketCenterId subMarketCenterId = subMarketCenterId();
        if (subMarketCenterId == null) {
            builder.append(", subMarketCenterId=").append(subMarketCenterIdRaw());
        }
        else {
            builder.append(", subMarketCenterId=").append(subMarketCenterId.name());
        }
        builder.append(", sipTimestamp=").append(sipTimestamp());
        builder.append(", participantTimestamp=").append(participantTimestamp());
        builder.append(", participantToken=").append(Long.toUnsignedString(participantToken()));
        builder.append(", finraTimestamp=").append(finraTimestamp());
        builder.append(", symbolShort=").append(symbolShort());
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", tradePriceShort=").append(tradePriceShort());
        builder.append(", tradeVolumeShort=").append(tradeVolumeShort());
        Level1 level1 = level1();
        if (level1 == null) {
            builder.append(", level1=").append(level1Raw());
        }
        else {
            builder.append(", level1=").append(level1.name());
        }
        Level2 level2 = level2();
        if (level2 == null) {
            builder.append(", level2=").append(level2Raw());
        }
        else {
            builder.append(", level2=").append(level2.name());
        }
        Level3 level3 = level3();
        if (level3 == null) {
            builder.append(", level3=").append(level3Raw());
        }
        else {
            builder.append(", level3=").append(level3.name());
        }
        builder.append(", level4=").append(level4());
        builder.append(", tradeThroughExemptFlag=").append(tradeThroughExemptFlag());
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
