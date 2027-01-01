package omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.messages.application;

import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.enums.BuySellIndicator;
import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.enums.CrossType;
import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.enums.SettlementTerms;
import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.enums.TradeAttribute;
import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.types.Codec;
import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.types.Flyweight;
import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.types.Message;
import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.types.TextView;

/**
 * Represents the LongFormTradeMessage message from the Chixmmd protocol.
 *
 * <p>
 * A Trade Message is sent when a trade occurs against order quantity not visible on the book (i.e. a fully or partially hidden order). They do not affect the book. The Order Reference is always 0 and the Buy/Sell indicator B. Long form messages are used when either the price or size is larger than the standard messages can permit.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LongFormTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Long Form Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 76;

    /**
     * Where {@link #orderReference()} starts, from the message's start.
     */
    public static final int ORDER_REFERENCE_OFFSET = 0;

    /**
     * Where {@link #buySellIndicator()} starts, from the message's start.
     */
    public static final int BUY_SELL_INDICATOR_OFFSET = 9;

    /**
     * Where {@link #longShares()} starts, from the message's start.
     */
    public static final int LONG_SHARES_OFFSET = 10;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 20;

    /**
     * Where {@link #longPrice()} starts, from the message's start.
     */
    public static final int LONG_PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #longPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LONG_PRICE_DECIMALS = 7;

    /**
     * Where {@link #tradeReference()} starts, from the message's start.
     */
    public static final int TRADE_REFERENCE_OFFSET = 49;

    /**
     * Where {@link #contraOrderReference()} starts, from the message's start.
     */
    public static final int CONTRA_ORDER_REFERENCE_OFFSET = 58;

    /**
     * Where {@link #broker()} starts, from the message's start.
     */
    public static final int BROKER_OFFSET = 67;

    /**
     * Where {@link #contraBroker()} starts, from the message's start.
     */
    public static final int CONTRA_BROKER_OFFSET = 70;

    /**
     * Where {@link #tradeAttribute()} starts, from the message's start.
     */
    public static final int TRADE_ATTRIBUTE_OFFSET = 73;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 74;

    /**
     * Where {@link #settlementTerms()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TERMS_OFFSET = 75;

    private final TextView stockView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LongFormTradeMessage() {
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
     * Day unique order reference number
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long orderReference() {
        return Codec.getDigits(buffer, offset + ORDER_REFERENCE_OFFSET, 9);
    }

    /**
     * B = Buy Order; S = Sell Order
     *
     * @return the value, or null when the protocol declares none for {@link #buySellIndicatorRaw()}
     */
    public BuySellIndicator buySellIndicator() {
        return BuySellIndicator.get(buySellIndicatorRaw());
    }

    /**
     * B = Buy Order; S = Sell Order
     *
     * @return the value as it was sent
     */
    public char buySellIndicatorRaw() {
        return (char) (buffer.getByte(offset + BUY_SELL_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Total number of shares being added to the book (may be less than the number of shares entered because part of the order may trade before being posted to the book).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long longShares() {
        return Codec.getDigits(buffer, offset + LONG_SHARES_OFFSET, 10);
    }

    /**
     * Stock symbol right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stock() {
        return stockView.wrap(buffer, offset + STOCK_OFFSET);
    }

    /**
     * The display price of the order. Long form price: 12 whole number places followed by 7 implied decimal digits.
     *
     * @return the raw integer, the value times ten to the power of LONG_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long longPrice() {
        return Codec.getTextDecimal(buffer, offset + LONG_PRICE_OFFSET, 19, 7, false);
    }

    /**
     * Day unique trade reference number
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tradeReference() {
        return Codec.getDigits(buffer, offset + TRADE_REFERENCE_OFFSET, 9);
    }

    /**
     * The reference key of the contra-order that was executed.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long contraOrderReference() {
        return Codec.getDigits(buffer, offset + CONTRA_ORDER_REFERENCE_OFFSET, 9);
    }

    /**
     * The three digit numeric TSX Broker Number or 001 for anonymous.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long broker() {
        return Codec.getDigits(buffer, offset + BROKER_OFFSET, 3);
    }

    /**
     * The three digit numeric TSX Broker Number of the contra order or 001 for anonymous.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long contraBroker() {
        return Codec.getDigits(buffer, offset + CONTRA_BROKER_OFFSET, 3);
    }

    /**
     * C = Market On Close
     *
     * @return the value, or null when the protocol declares none for {@link #tradeAttributeRaw()}
     */
    public TradeAttribute tradeAttribute() {
        return TradeAttribute.get(tradeAttributeRaw());
    }

    /**
     * C = Market On Close
     *
     * @return the value as it was sent
     */
    public char tradeAttributeRaw() {
        return (char) (buffer.getByte(offset + TRADE_ATTRIBUTE_OFFSET) & 0xFF);
    }

    /**
     * I = Internal; B = Basis; C = Contingent; V = VWAP; X = Intentional Cross; D = Derivative Related; N = Net Asset Value
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * I = Internal; B = Basis; C = Contingent; V = VWAP; X = Intentional Cross; D = Derivative Related; N = Net Asset Value
     *
     * @return the value as it was sent
     */
    public char crossTypeRaw() {
        return (char) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * T = Cash Today; D = Delayed Delivery
     *
     * @return the value, or null when the protocol declares none for {@link #settlementTermsRaw()}
     */
    public SettlementTerms settlementTerms() {
        return SettlementTerms.get(settlementTermsRaw());
    }

    /**
     * T = Cash Today; D = Delayed Delivery
     *
     * @return the value as it was sent
     */
    public char settlementTermsRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_TERMS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderReference=");
        Codec.appendText(builder, buffer, offset + ORDER_REFERENCE_OFFSET, 9);
        BuySellIndicator buySellIndicator = buySellIndicator();
        if (buySellIndicator == null) {
            builder.append(", buySellIndicator=").append(buySellIndicatorRaw());
        }
        else {
            builder.append(", buySellIndicator=").append(buySellIndicator.name());
        }
        builder.append(", longShares=");
        Codec.appendText(builder, buffer, offset + LONG_SHARES_OFFSET, 10);
        builder.append(", stock=").append(stock());
        builder.append(", longPrice=");
        Codec.appendText(builder, buffer, offset + LONG_PRICE_OFFSET, 19);
        builder.append(", tradeReference=");
        Codec.appendText(builder, buffer, offset + TRADE_REFERENCE_OFFSET, 9);
        builder.append(", contraOrderReference=");
        Codec.appendText(builder, buffer, offset + CONTRA_ORDER_REFERENCE_OFFSET, 9);
        builder.append(", broker=");
        Codec.appendText(builder, buffer, offset + BROKER_OFFSET, 3);
        builder.append(", contraBroker=");
        Codec.appendText(builder, buffer, offset + CONTRA_BROKER_OFFSET, 3);
        TradeAttribute tradeAttribute = tradeAttribute();
        if (tradeAttribute == null) {
            builder.append(", tradeAttribute=").append(tradeAttributeRaw());
        }
        else {
            builder.append(", tradeAttribute=").append(tradeAttribute.name());
        }
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        SettlementTerms settlementTerms = settlementTerms();
        if (settlementTerms == null) {
            builder.append(", settlementTerms=").append(settlementTermsRaw());
        }
        else {
            builder.append(", settlementTerms=").append(settlementTerms.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
