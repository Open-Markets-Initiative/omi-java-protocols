package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.messages.application;

import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.enums.EQuoteAction;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.enums.EQuoteType;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.enums.Side;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.enums.StockSellShortIndicator;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.types.Codec;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.types.Flyweight;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.types.Message;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.types.TextView;

/**
 * Represents the ComplexEnhancedQuoteEQuoteMessage message from the ExpressInterface protocol.
 *
 * <p>
 * This is the format for a Complex eQuote message that can be sent either to match with complex book or when responding to a complex auction liquidity seeking event.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexEnhancedQuoteEQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Enhanced Quote E Quote Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 59;

    /**
     * Where {@link #clientMessageId()} starts, from the message's start.
     */
    public static final int CLIENT_MESSAGE_ID_OFFSET = 0;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 4;

    /**
     * Where {@link #clientSendTime()} starts, from the message's start.
     */
    public static final int CLIENT_SEND_TIME_OFFSET = 8;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 16;

    /**
     * Where {@link #eQuoteAction()} starts, from the message's start.
     */
    public static final int E_QUOTE_ACTION_OFFSET = 20;

    /**
     * Where {@link #eQuoteType()} starts, from the message's start.
     */
    public static final int E_QUOTE_TYPE_OFFSET = 21;

    /**
     * Where {@link #complexEventId()} starts, from the message's start.
     */
    public static final int COMPLEX_EVENT_ID_OFFSET = 22;

    /**
     * Where {@link #targetMessageId()} starts, from the message's start.
     */
    public static final int TARGET_MESSAGE_ID_OFFSET = 26;

    /**
     * Where {@link #netPrice()} starts, from the message's start.
     */
    public static final int NET_PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #netPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NET_PRICE_DECIMALS = 4;

    /**
     * Where {@link #size()} starts, from the message's start.
     */
    public static final int SIZE_OFFSET = 38;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 42;

    /**
     * Where {@link #stockSellShortIndicator()} starts, from the message's start.
     */
    public static final int STOCK_SELL_SHORT_INDICATOR_OFFSET = 43;

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexEnhancedQuoteEQuoteMessage() {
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
     * Unique message ID assigned by the firm
     *
     * @return the value
     */
    public long clientMessageId() {
        return Codec.getIntLE(buffer, offset + CLIENT_MESSAGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Emerald assigned ID of the Market Maker
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Emerald assigned ID of the Market Maker
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Firm’s send time for the Quotes. Nanoseconds since Epoch.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long clientSendTime() {
        return Codec.getLongLE(buffer, offset + CLIENT_SEND_TIME_OFFSET);
    }

    /**
     * Emerald Strategy ID is assigned per trading day and is valid only for that day. ID is not unique between Series Product ID.
     *
     * @return the value
     */
    public long strategyId() {
        return Codec.getIntLE(buffer, offset + STRATEGY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * eQuote Action
     *
     * @return the value, or null when the protocol declares none for {@link #eQuoteActionRaw()}
     */
    public EQuoteAction eQuoteAction() {
        return EQuoteAction.get(eQuoteActionRaw());
    }

    /**
     * eQuote Action
     *
     * @return the value as it was sent
     */
    public char eQuoteActionRaw() {
        return (char) (buffer.getByte(offset + E_QUOTE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Type of eQuote
     *
     * @return the value, or null when the protocol declares none for {@link #eQuoteTypeRaw()}
     */
    public EQuoteType eQuoteType() {
        return EQuoteType.get(eQuoteTypeRaw());
    }

    /**
     * Type of eQuote
     *
     * @return the value as it was sent
     */
    public char eQuoteTypeRaw() {
        return (char) (buffer.getByte(offset + E_QUOTE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * When complex eQuote Type = “A”: For Auction events, Event ID must match the Event ID of the event in progress (Emerald Event ID that was published in the Complex Liquidity seeking event notification) When complex eQuote Type is other than “A”: Emerald will ignore Event ID. Firms can send an Event ID of zero.
     *
     * @return the value
     */
    public long complexEventId() {
        return Codec.getIntLE(buffer, offset + COMPLEX_EVENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Zero if this is a new request. Otherwise, Client Message ID of the pending eQuote that is being replaced.
     *
     * @return the value
     */
    public long targetMessageId() {
        return Codec.getIntLE(buffer, offset + TARGET_MESSAGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The net limit price for the strategy If Side is “B”: • Positive number represents net debit • Negative number represents net credit If Side is “A”: • Positive number represents net credit • Negative number represents a net debit Price of zero is net neutral transaction for either side.
     *
     * @return the raw integer, the value times ten to the power of NET_PRICE_DECIMALS
     */
    public long netPrice() {
        return Codec.getLongLE(buffer, offset + NET_PRICE_OFFSET);
    }

    /**
     * Number of contracts. Max Size: 999,999 This can be changed in a replacement eQuote. Not applicable for eQuote cancel because eQuote cancel request will result in entire remaining size to be canceled.
     *
     * @return the value
     */
    public long size() {
        return Codec.getIntLE(buffer, offset + SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side of this eQuote
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of this eQuote
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Sell Short indicator if this complex eQuote sells the stock leg of the strategy
     *
     * @return the value, or null when the protocol declares none for {@link #stockSellShortIndicatorRaw()}
     */
    public StockSellShortIndicator stockSellShortIndicator() {
        return StockSellShortIndicator.get(stockSellShortIndicatorRaw());
    }

    /**
     * Sell Short indicator if this complex eQuote sells the stock leg of the strategy
     *
     * @return the value as it was sent
     */
    public char stockSellShortIndicatorRaw() {
        return (char) (buffer.getByte(offset + STOCK_SELL_SHORT_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientMessageId=").append(clientMessageId());
        builder.append(", mpid=").append(mpid());
        builder.append(", clientSendTime=").append(clientSendTime());
        builder.append(", strategyId=").append(strategyId());
        EQuoteAction eQuoteAction = eQuoteAction();
        if (eQuoteAction == null) {
            builder.append(", eQuoteAction=").append(eQuoteActionRaw());
        }
        else {
            builder.append(", eQuoteAction=").append(eQuoteAction.name());
        }
        EQuoteType eQuoteType = eQuoteType();
        if (eQuoteType == null) {
            builder.append(", eQuoteType=").append(eQuoteTypeRaw());
        }
        else {
            builder.append(", eQuoteType=").append(eQuoteType.name());
        }
        builder.append(", complexEventId=").append(complexEventId());
        builder.append(", targetMessageId=").append(targetMessageId());
        builder.append(", netPrice=").append(netPrice());
        builder.append(", size=").append(size());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        StockSellShortIndicator stockSellShortIndicator = stockSellShortIndicator();
        if (stockSellShortIndicator == null) {
            builder.append(", stockSellShortIndicator=").append(stockSellShortIndicatorRaw());
        }
        else {
            builder.append(", stockSellShortIndicator=").append(stockSellShortIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
