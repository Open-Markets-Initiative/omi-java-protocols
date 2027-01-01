package omi.flyweights.eurex.t7.eti.fbe.v7_1.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v7_1.enums.Side;
import omi.flyweights.eurex.t7.eti.fbe.v7_1.enums.ValueCheckTypeQuantity;
import omi.flyweights.eurex.t7.eti.fbe.v7_1.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v7_1.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v7_1.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v7_1.types.TextView;

/**
 * Represents the SrqsHitQuoteRequest message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SrqsHitQuoteRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Srqs Hit Quote Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 250;

    /**
     * Where {@link #networkMsgId()} starts, from the message's start.
     */
    public static final int NETWORK_MSG_ID_OFFSET = 0;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 10;

    /**
     * Where {@link #senderSubId()} starts, from the message's start.
     */
    public static final int SENDER_SUB_ID_OFFSET = 14;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 18;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 26;

    /**
     * The decimal places of {@link #orderQty()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_QTY_DECIMALS = 4;

    /**
     * Where {@link #validUntilTime()} starts, from the message's start.
     */
    public static final int VALID_UNTIL_TIME_OFFSET = 34;

    /**
     * Where {@link #underlyingQty()} starts, from the message's start.
     */
    public static final int UNDERLYING_QTY_OFFSET = 42;

    /**
     * The decimal places of {@link #underlyingQty()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_QTY_DECIMALS = 4;

    /**
     * Where {@link #underlyingPriceStipValue()} starts, from the message's start.
     */
    public static final int UNDERLYING_PRICE_STIP_VALUE_OFFSET = 50;

    /**
     * The decimal places of {@link #underlyingPriceStipValue()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_PRICE_STIP_VALUE_DECIMALS = 8;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 58;

    /**
     * Where {@link #negotiationId()} starts, from the message's start.
     */
    public static final int NEGOTIATION_ID_OFFSET = 62;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 66;

    /**
     * Where {@link #valueCheckTypeQuantity()} starts, from the message's start.
     */
    public static final int VALUE_CHECK_TYPE_QUANTITY_OFFSET = 67;

    /**
     * Where {@link #partyExecutingFirm()} starts, from the message's start.
     */
    public static final int PARTY_EXECUTING_FIRM_OFFSET = 68;

    /**
     * Where {@link #partyExecutingTrader()} starts, from the message's start.
     */
    public static final int PARTY_EXECUTING_TRADER_OFFSET = 73;

    /**
     * Where {@link #firmTradeId()} starts, from the message's start.
     */
    public static final int FIRM_TRADE_ID_OFFSET = 79;

    /**
     * Where {@link #freeText1()} starts, from the message's start.
     */
    public static final int FREE_TEXT_1_OFFSET = 99;

    /**
     * Where {@link #freeText5()} starts, from the message's start.
     */
    public static final int FREE_TEXT_5_OFFSET = 111;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView partyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView partyExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView firmTradeIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView freeText1View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText5View = new TextView(132, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SrqsHitQuoteRequest() {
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
     * Network Msg Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView networkMsgId() {
        return networkMsgIdView.wrap(buffer, offset + NETWORK_MSG_ID_OFFSET);
    }

    /**
     * Network Msg Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long networkMsgIdRaw() {
        return Codec.getLongBE(buffer, offset + NETWORK_MSG_ID_OFFSET);
    }

    /**
     * Msg Seq Num
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sender Sub Id
     *
     * @return the value
     */
    public long senderSubId() {
        return Codec.getIntLE(buffer, offset + SENDER_SUB_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quote Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteId() {
        return Codec.getLongLE(buffer, offset + QUOTE_ID_OFFSET);
    }

    /**
     * Order Qty
     *
     * @return the raw integer, the value times ten to the power of ORDER_QTY_DECIMALS
     */
    public long orderQty() {
        return Codec.getLongLE(buffer, offset + ORDER_QTY_OFFSET);
    }

    /**
     * Valid Until Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long validUntilTime() {
        return Codec.getLongLE(buffer, offset + VALID_UNTIL_TIME_OFFSET);
    }

    /**
     * Underlying Qty
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_QTY_DECIMALS
     */
    public long underlyingQty() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_QTY_OFFSET);
    }

    /**
     * Underlying Price Stip Value
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_PRICE_STIP_VALUE_DECIMALS
     */
    public long underlyingPriceStipValue() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_PRICE_STIP_VALUE_OFFSET);
    }

    /**
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Negotiation Id
     *
     * @return the value
     */
    public long negotiationId() {
        return Codec.getIntLE(buffer, offset + NEGOTIATION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Value Check Type Quantity
     *
     * @return the value, or null when the protocol declares none for {@link #valueCheckTypeQuantityRaw()}
     */
    public ValueCheckTypeQuantity valueCheckTypeQuantity() {
        return ValueCheckTypeQuantity.get(valueCheckTypeQuantityRaw());
    }

    /**
     * Value Check Type Quantity
     *
     * @return the value as it was sent
     */
    public short valueCheckTypeQuantityRaw() {
        return (short) (buffer.getByte(offset + VALUE_CHECK_TYPE_QUANTITY_OFFSET) & 0xFF);
    }

    /**
     * Party Executing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyExecutingFirm() {
        return partyExecutingFirmView.wrap(buffer, offset + PARTY_EXECUTING_FIRM_OFFSET);
    }

    /**
     * Party Executing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyExecutingFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + PARTY_EXECUTING_FIRM_OFFSET);
    }

    /**
     * Party Executing Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyExecutingTrader() {
        return partyExecutingTraderView.wrap(buffer, offset + PARTY_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Party Executing Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyExecutingTraderRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PARTY_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Firm Trade Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmTradeId() {
        return firmTradeIdView.wrap(buffer, offset + FIRM_TRADE_ID_OFFSET);
    }

    /**
     * Free Text 1
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText1() {
        return freeText1View.wrap(buffer, offset + FREE_TEXT_1_OFFSET);
    }

    /**
     * Free Text 5
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText5() {
        return freeText5View.wrap(buffer, offset + FREE_TEXT_5_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", quoteId=").append(Long.toUnsignedString(quoteId()));
        builder.append(", orderQty=").append(orderQty());
        builder.append(", validUntilTime=").append(validUntilTime());
        builder.append(", underlyingQty=").append(underlyingQty());
        builder.append(", underlyingPriceStipValue=").append(underlyingPriceStipValue());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", negotiationId=").append(negotiationId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        ValueCheckTypeQuantity valueCheckTypeQuantity = valueCheckTypeQuantity();
        if (valueCheckTypeQuantity == null) {
            builder.append(", valueCheckTypeQuantity=").append(valueCheckTypeQuantityRaw());
        }
        else {
            builder.append(", valueCheckTypeQuantity=").append(valueCheckTypeQuantity.name());
        }
        builder.append(", partyExecutingFirm=").append(partyExecutingFirm());
        builder.append(", partyExecutingTrader=").append(partyExecutingTrader());
        builder.append(", firmTradeId=").append(firmTradeId());
        builder.append(", freeText1=").append(freeText1());
        builder.append(", freeText5=").append(freeText5());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
