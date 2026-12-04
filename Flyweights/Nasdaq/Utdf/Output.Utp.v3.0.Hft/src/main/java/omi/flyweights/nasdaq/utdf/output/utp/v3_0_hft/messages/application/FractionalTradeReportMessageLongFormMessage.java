package omi.flyweights.nasdaq.utdf.output.utp.v3_0_hft.messages.application;

import omi.flyweights.nasdaq.utdf.output.utp.v3_0_hft.enums.ConsolidatedPriceChangeIndicator;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_hft.enums.ParticipantPriceChangeIndicator;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_hft.enums.TradeThroughExemptFlag;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_hft.types.Codec;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_hft.types.Flyweight;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_hft.types.Message;
import omi.flyweights.nasdaq.utdf.output.utp.v3_0_hft.types.TextView;

/**
 * Represents the FractionalTradeReportMessageLongFormMessage message from the Output protocol.
 *
 * <p>
 * Fractional Long-format Trade Report Message. Introduced with the Fractional Share Release on February 23, 2026.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FractionalTradeReportMessageLongFormMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fractional Trade Report Message Long Form Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 8;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 19;

    /**
     * Where {@link #tradePriceLong()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_LONG_OFFSET = 27;

    /**
     * The decimal places of {@link #tradePriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_LONG_DECIMALS = 6;

    /**
     * Where {@link #tradeVolume()} starts, from the message's start.
     */
    public static final int TRADE_VOLUME_OFFSET = 35;

    /**
     * The decimal places of {@link #tradeVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #saleCondition()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_OFFSET = 43;

    /**
     * Where {@link #tradeThroughExemptFlag()} starts, from the message's start.
     */
    public static final int TRADE_THROUGH_EXEMPT_FLAG_OFFSET = 47;

    /**
     * Where {@link #sellersSaleDays()} starts, from the message's start.
     */
    public static final int SELLERS_SALE_DAYS_OFFSET = 48;

    /**
     * Where {@link #consolidatedPriceChangeIndicator()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_PRICE_CHANGE_INDICATOR_OFFSET = 50;

    /**
     * Where {@link #participantPriceChangeIndicator()} starts, from the message's start.
     */
    public static final int PARTICIPANT_PRICE_CHANGE_INDICATOR_OFFSET = 51;

    private final TextView symbolLongView = new TextView(11, (byte) ' ', false, true);

    private final TextView saleConditionView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FractionalTradeReportMessageLongFormMessage() {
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
     * FINRA Timestamp, nanoseconds since Epoch. Set to 0 if from an exchange
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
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
     * Trade Id, unique per participant per sub market center per symbol per session
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongBE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * Trade Price, 6 implied decimal places
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_LONG_DECIMALS
     */
    public long tradePriceLong() {
        return Codec.getLongBE(buffer, offset + TRADE_PRICE_LONG_OFFSET);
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
     * Seller's Sale Days. Zero filled unless Sale Condition is R (Seller)
     *
     * @return the value
     */
    public int sellersSaleDays() {
        return Codec.getShortBE(buffer, offset + SELLERS_SALE_DAYS_OFFSET) & 0xFFFF;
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
        builder.append("timestamp=").append(timestamp());
        builder.append(", symbolLong=").append(symbolLong());
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", tradePriceLong=").append(Long.toUnsignedString(tradePriceLong()));
        builder.append(", tradeVolume=").append(Long.toUnsignedString(tradeVolume()));
        builder.append(", saleCondition=").append(saleCondition());
        TradeThroughExemptFlag tradeThroughExemptFlag = tradeThroughExemptFlag();
        if (tradeThroughExemptFlag == null) {
            builder.append(", tradeThroughExemptFlag=").append(tradeThroughExemptFlagRaw());
        }
        else {
            builder.append(", tradeThroughExemptFlag=").append(tradeThroughExemptFlag.name());
        }
        builder.append(", sellersSaleDays=").append(sellersSaleDays());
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
