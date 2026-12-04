package omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.messages.application;

import omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.enums.ClosingPriceRule;
import omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.enums.SendingIndicator;
import omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.enums.SystemId;
import omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.types.Codec;
import omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.types.Flyweight;
import omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.types.Message;

/**
 * Represents the VwapClosingPriceMessage message from the PricesAndTrades protocol.
 *
 * <p>
 * This message contains the Volume-Weighted Average Price for an instrument, along with few statistical information related to the cumulated traded value and volume
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class VwapClosingPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Vwap Closing Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 4;

    /**
     * Where {@link #sourceSeqNum()} starts, from the message's start.
     */
    public static final int SOURCE_SEQ_NUM_OFFSET = 8;

    /**
     * Where {@link #sendingIndicator()} starts, from the message's start.
     */
    public static final int SENDING_INDICATOR_OFFSET = 12;

    /**
     * Where {@link #closingPriceRule()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_RULE_OFFSET = 14;

    /**
     * Where {@link #closingPrice()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_OFFSET = 16;

    /**
     * Where {@link #adjustedClosingPrice()} starts, from the message's start.
     */
    public static final int ADJUSTED_CLOSING_PRICE_OFFSET = 20;

    /**
     * Where {@link #nbTrades()} starts, from the message's start.
     */
    public static final int NB_TRADES_OFFSET = 24;

    /**
     * Where {@link #amountTraded()} starts, from the message's start.
     */
    public static final int AMOUNT_TRADED_OFFSET = 28;

    /**
     * Where {@link #qtyShares()} starts, from the message's start.
     */
    public static final int QTY_SHARES_OFFSET = 36;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 40;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 44;

    /**
     * Where {@link #scaleCode()} starts, from the message's start.
     */
    public static final int SCALE_CODE_OFFSET = 46;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public VwapClosingPriceMessage() {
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
     * UTP-MD proprietary identification of the instrument
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntBE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the Trade generation time
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntBE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the value
     */
    public long sourceSeqNum() {
        return Codec.getIntBE(buffer, offset + SOURCE_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the "sending mode"
     *
     * @return the value, or null when the protocol declares none for {@link #sendingIndicatorRaw()}
     */
    public SendingIndicator sendingIndicator() {
        return SendingIndicator.get(sendingIndicatorRaw());
    }

    /**
     * Indicates the "sending mode"
     *
     * @return the value as it was sent
     */
    public int sendingIndicatorRaw() {
        return Codec.getShortBE(buffer, offset + SENDING_INDICATOR_OFFSET) & 0xFFFF;
    }

    /**
     * Indicates the Closing Price calculation rule
     *
     * @return the value, or null when the protocol declares none for {@link #closingPriceRuleRaw()}
     */
    public ClosingPriceRule closingPriceRule() {
        return ClosingPriceRule.get(closingPriceRuleRaw());
    }

    /**
     * Indicates the Closing Price calculation rule
     *
     * @return the value as it was sent
     */
    public int closingPriceRuleRaw() {
        return Codec.getShortBE(buffer, offset + CLOSING_PRICE_RULE_OFFSET) & 0xFFFF;
    }

    /**
     * Current VWAP/Closing Price (To be calculated with the ScaleCode) Not Provided for Derivatives
     *
     * @return the value
     */
    public long closingPrice() {
        return Codec.getIntBE(buffer, offset + CLOSING_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Adjusted VWAP/Closing Price (To be calculated with the ScaleCode)
     *
     * @return the value
     */
    public long adjustedClosingPrice() {
        return Codec.getIntBE(buffer, offset + ADJUSTED_CLOSING_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of Trades executed on this Instrument since the beginning of the Trading Day
     *
     * @return the value
     */
    public long nbTrades() {
        return Codec.getIntBE(buffer, offset + NB_TRADES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total cumulated amount traded on this instrument since the beginning of the Trading day (To be calculated with the ScaleCode) Not Provided for Derivatives
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long amountTraded() {
        return Codec.getLongBE(buffer, offset + AMOUNT_TRADED_OFFSET);
    }

    /**
     * Cumulated Quantity traded (number of securities) on this instrument since the beginning of the Trading Day Not Provided for Derivatives
     *
     * @return the value
     */
    public long qtyShares() {
        return Codec.getIntBE(buffer, offset + QTY_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value, or null when the protocol declares none for {@link #systemIdRaw()}
     */
    public SystemId systemId() {
        return SystemId.get(systemIdRaw());
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value as it was sent
     */
    public long systemIdRaw() {
        return Codec.getIntBE(buffer, offset + SYSTEM_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of micro seconds
     *
     * @return the value
     */
    public int sourceTimeMicroSecs() {
        return Codec.getShortBE(buffer, offset + SOURCE_TIME_MICRO_SECS_OFFSET) & 0xFFFF;
    }

    /**
     * Applicable to ClosingPrice, AdjustedClosingPrice and AmountTraded
     *
     * @return the value
     */
    public short scaleCode() {
        return (short) (buffer.getByte(offset + SCALE_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", sourceTime=").append(sourceTime());
        builder.append(", sourceSeqNum=").append(sourceSeqNum());
        SendingIndicator sendingIndicator = sendingIndicator();
        if (sendingIndicator == null) {
            builder.append(", sendingIndicator=").append(sendingIndicatorRaw());
        }
        else {
            builder.append(", sendingIndicator=").append(sendingIndicator.name());
        }
        ClosingPriceRule closingPriceRule = closingPriceRule();
        if (closingPriceRule == null) {
            builder.append(", closingPriceRule=").append(closingPriceRuleRaw());
        }
        else {
            builder.append(", closingPriceRule=").append(closingPriceRule.name());
        }
        builder.append(", closingPrice=").append(closingPrice());
        builder.append(", adjustedClosingPrice=").append(adjustedClosingPrice());
        builder.append(", nbTrades=").append(nbTrades());
        builder.append(", amountTraded=").append(Long.toUnsignedString(amountTraded()));
        builder.append(", qtyShares=").append(qtyShares());
        SystemId systemId = systemId();
        if (systemId == null) {
            builder.append(", systemId=").append(systemIdRaw());
        }
        else {
            builder.append(", systemId=").append(systemId.name());
        }
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        builder.append(", scaleCode=").append(scaleCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
