package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.messages.application;

import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums.Capacity;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums.ClearingAccount;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums.OrderBook;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums.QuoteRespType;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums.Side;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.types.Codec;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.types.Flyweight;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.types.Message;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.types.TextView;

/**
 * Represents the QuoteResponseMessage message from the NativeTradingGatewayRecovery protocol.
 *
 * <p>
 * Carries an RFQ response. Sent by the Requester to execute or cancel an RFQ Quote, and by the server to report quote and RFQ status.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 88;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 0;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 1;

    /**
     * Where {@link #quoteMsgId()} starts, from the message's start.
     */
    public static final int QUOTE_MSG_ID_OFFSET = 5;

    /**
     * Where {@link #rfqId()} starts, from the message's start.
     */
    public static final int RFQ_ID_OFFSET = 25;

    /**
     * Where {@link #quoteRespType()} starts, from the message's start.
     */
    public static final int QUOTE_RESP_TYPE_OFFSET = 35;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 36;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 40;

    /**
     * Where {@link #orderQuantity()} starts, from the message's start.
     */
    public static final int ORDER_QUANTITY_OFFSET = 41;

    /**
     * Where {@link #limitPrice()} starts, from the message's start.
     */
    public static final int LIMIT_PRICE_OFFSET = 45;

    /**
     * The decimal places of {@link #limitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #orderBook()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_OFFSET = 53;

    /**
     * Where {@link #bidId()} starts, from the message's start.
     */
    public static final int BID_ID_OFFSET = 54;

    /**
     * Where {@link #offerId()} starts, from the message's start.
     */
    public static final int OFFER_ID_OFFSET = 66;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 78;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 79;

    private final TextView quoteMsgIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView rfqIdView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView bidIdView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView offerIdView = new TextView(12, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteResponseMessage() {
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
     * The server will stamp the identifier of the matching partition for the instrument
     *
     * @return the value
     */
    public short partitionId() {
        return (short) (buffer.getByte(offset + PARTITION_ID_OFFSET) & 0xFF);
    }

    /**
     * The server will stamp the message sequence number of the matching partition.
     *
     * @return the value
     */
    public int sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * Identifier specified by the client in the RFQ modification/cancellation/execution request.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteMsgId() {
        return quoteMsgIdView.wrap(buffer, offset + QUOTE_MSG_ID_OFFSET);
    }

    /**
     * The unique identifier of the initial RFQ automatically generated via the server.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rfqId() {
        return rfqIdView.wrap(buffer, offset + RFQ_ID_OFFSET);
    }

    /**
     * Quote Resp Type
     *
     * @return the value, or null when the protocol declares none for {@link #quoteRespTypeRaw()}
     */
    public QuoteRespType quoteRespType() {
        return QuoteRespType.get(quoteRespTypeRaw());
    }

    /**
     * Quote Resp Type
     *
     * @return the value as it was sent
     */
    public short quoteRespTypeRaw() {
        return (short) (buffer.getByte(offset + QUOTE_RESP_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Identifier of the instrument the Execution Report is sent for.
     *
     * @return the value
     */
    public int instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * Side of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order.
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Quantity that the Requester is expecting to trade.
     *
     * @return the value
     */
    public int orderQuantity() {
        return Codec.getIntLE(buffer, offset + ORDER_QUANTITY_OFFSET);
    }

    /**
     * When the quote response is used to accept a specific quote (QuoteRespType =1), the bid or offer price of the selected quote should be specified.
     *
     * @return the raw integer, the value times ten to the power of LIMIT_PRICE_DECIMALS
     */
    public long limitPrice() {
        return Codec.getLongLE(buffer, offset + LIMIT_PRICE_OFFSET);
    }

    /**
     * Order Book
     *
     * @return the value, or null when the protocol declares none for {@link #orderBookRaw()}
     */
    public OrderBook orderBook() {
        return OrderBook.get(orderBookRaw());
    }

    /**
     * Order Book
     *
     * @return the value as it was sent
     */
    public short orderBookRaw() {
        return (short) (buffer.getByte(offset + ORDER_BOOK_OFFSET) & 0xFF);
    }

    /**
     * Unique identifier assigned to the bid side of the quote.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidId() {
        return bidIdView.wrap(buffer, offset + BID_ID_OFFSET);
    }

    /**
     * Unique identifier assigned to the offer side of the quote.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView offerId() {
        return offerIdView.wrap(buffer, offset + OFFER_ID_OFFSET);
    }

    /**
     * Capacity of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * Capacity of the order.
     *
     * @return the value as it was sent
     */
    public short capacityRaw() {
        return (short) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Clearing Account Type.
     *
     * @return the value, or null when the protocol declares none for {@link #clearingAccountRaw()}
     */
    public ClearingAccount clearingAccount() {
        return ClearingAccount.get(clearingAccountRaw());
    }

    /**
     * Clearing Account Type.
     *
     * @return the value as it was sent
     */
    public short clearingAccountRaw() {
        return (short) (buffer.getByte(offset + CLEARING_ACCOUNT_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("partitionId=").append(partitionId());
        builder.append(", sequenceNumber=").append(sequenceNumber());
        builder.append(", quoteMsgId=").append(quoteMsgId());
        builder.append(", rfqId=").append(rfqId());
        QuoteRespType quoteRespType = quoteRespType();
        if (quoteRespType == null) {
            builder.append(", quoteRespType=").append(quoteRespTypeRaw());
        }
        else {
            builder.append(", quoteRespType=").append(quoteRespType.name());
        }
        builder.append(", instrumentId=").append(instrumentId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderQuantity=").append(orderQuantity());
        builder.append(", limitPrice=").append(limitPrice());
        OrderBook orderBook = orderBook();
        if (orderBook == null) {
            builder.append(", orderBook=").append(orderBookRaw());
        }
        else {
            builder.append(", orderBook=").append(orderBook.name());
        }
        builder.append(", bidId=").append(bidId());
        builder.append(", offerId=").append(offerId());
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        ClearingAccount clearingAccount = clearingAccount();
        if (clearingAccount == null) {
            builder.append(", clearingAccount=").append(clearingAccountRaw());
        }
        else {
            builder.append(", clearingAccount=").append(clearingAccount.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
