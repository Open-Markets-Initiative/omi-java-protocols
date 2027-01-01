package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.messages.application;

import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.OrderBook;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.QuoteStatus;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.RejectCode;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.types.Codec;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.types.Flyweight;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.types.Message;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.types.TextView;

/**
 * Represents the QuoteStatusReportMessage message from the NativeTradingGatewayRecovery protocol.
 *
 * <p>
 * Allows the server to communicate the status of the RFQ to the Requester.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteStatusReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Status Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 143;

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
     * Where {@link #quoteReqId()} starts, from the message's start.
     */
    public static final int QUOTE_REQ_ID_OFFSET = 25;

    /**
     * Where {@link #quoteStatus()} starts, from the message's start.
     */
    public static final int QUOTE_STATUS_OFFSET = 35;

    /**
     * Where {@link #rejectCode()} starts, from the message's start.
     */
    public static final int REJECT_CODE_OFFSET = 36;

    /**
     * Where {@link #orderBook()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_OFFSET = 40;

    /**
     * Where {@link #marketMakers()} starts, from the message's start.
     */
    public static final int MARKET_MAKERS_OFFSET = 41;

    /**
     * Where {@link #rfqId()} starts, from the message's start.
     */
    public static final int RFQ_ID_OFFSET = 101;

    /**
     * Where {@link #expireTime()} starts, from the message's start.
     */
    public static final int EXPIRE_TIME_OFFSET = 111;

    /**
     * Where {@link #bidId()} starts, from the message's start.
     */
    public static final int BID_ID_OFFSET = 115;

    /**
     * Where {@link #offerId()} starts, from the message's start.
     */
    public static final int OFFER_ID_OFFSET = 127;

    /**
     * Where {@link #expireTimeMilliseconds()} starts, from the message's start.
     */
    public static final int EXPIRE_TIME_MILLISECONDS_OFFSET = 139;

    private final TextView quoteMsgIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView quoteReqIdView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView marketMakersView = new TextView(60, (byte) '\u0000', false, true);

    private final TextView rfqIdView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView bidIdView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView offerIdView = new TextView(12, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteStatusReportMessage() {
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
     * Client specified identifier of the RFQ.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteReqId() {
        return quoteReqIdView.wrap(buffer, offset + QUOTE_REQ_ID_OFFSET);
    }

    /**
     * Quote Status
     *
     * @return the value, or null when the protocol declares none for {@link #quoteStatusRaw()}
     */
    public QuoteStatus quoteStatus() {
        return QuoteStatus.get(quoteStatusRaw());
    }

    /**
     * Quote Status
     *
     * @return the value as it was sent
     */
    public short quoteStatusRaw() {
        return (short) (buffer.getByte(offset + QUOTE_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Code specifying the reason for the reject.
     *
     * @return the value, or null when the protocol declares none for {@link #rejectCodeRaw()}
     */
    public RejectCode rejectCode() {
        return RejectCode.get(rejectCodeRaw());
    }

    /**
     * Code specifying the reason for the reject.
     *
     * @return the value as it was sent
     */
    public int rejectCodeRaw() {
        return Codec.getIntLE(buffer, offset + REJECT_CODE_OFFSET);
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
     * Pipe separated list of Firm IDs, if it is required to target this quote request to specific Market Makers.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketMakers() {
        return marketMakersView.wrap(buffer, offset + MARKET_MAKERS_OFFSET);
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
     * Indicates the date or the time the RFQ expires, in Unix (Posix) time format (number of seconds after 1 January 1970).
     *
     * @return the value
     */
    public long expireTime() {
        return Codec.getIntLE(buffer, offset + EXPIRE_TIME_OFFSET) & 0xFFFFFFFFL;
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
     * Indicates the number of milliseconds to be added to the date or the time the RFQ expires on specified in the ‘Expire Time’ field.
     *
     * @return the value
     */
    public long expireTimeMilliseconds() {
        return Codec.getIntLE(buffer, offset + EXPIRE_TIME_MILLISECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("partitionId=").append(partitionId());
        builder.append(", sequenceNumber=").append(sequenceNumber());
        builder.append(", quoteMsgId=").append(quoteMsgId());
        builder.append(", quoteReqId=").append(quoteReqId());
        QuoteStatus quoteStatus = quoteStatus();
        if (quoteStatus == null) {
            builder.append(", quoteStatus=").append(quoteStatusRaw());
        }
        else {
            builder.append(", quoteStatus=").append(quoteStatus.name());
        }
        RejectCode rejectCode = rejectCode();
        if (rejectCode == null) {
            builder.append(", rejectCode=").append(rejectCodeRaw());
        }
        else {
            builder.append(", rejectCode=").append(rejectCode.name());
        }
        OrderBook orderBook = orderBook();
        if (orderBook == null) {
            builder.append(", orderBook=").append(orderBookRaw());
        }
        else {
            builder.append(", orderBook=").append(orderBook.name());
        }
        builder.append(", marketMakers=").append(marketMakers());
        builder.append(", rfqId=").append(rfqId());
        builder.append(", expireTime=").append(expireTime());
        builder.append(", bidId=").append(bidId());
        builder.append(", offerId=").append(offerId());
        builder.append(", expireTimeMilliseconds=").append(expireTimeMilliseconds());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
