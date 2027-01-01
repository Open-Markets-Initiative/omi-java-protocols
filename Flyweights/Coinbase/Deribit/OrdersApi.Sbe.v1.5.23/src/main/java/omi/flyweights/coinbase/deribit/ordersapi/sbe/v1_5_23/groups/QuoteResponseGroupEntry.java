package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.groups;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.enums.AskRejectReason;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.enums.AskStatus;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.enums.BidRejectReason;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.enums.BidStatus;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Quote Response Group.
 *
 * <p>
 * quotes
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class QuoteResponseGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 80;

    /**
     * Where {@link #instrumentId()} starts, from the entry's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #bidOrderId()} starts, from the entry's start.
     */
    public static final int BID_ORDER_ID_OFFSET = 8;

    /**
     * Where {@link #askOrderId()} starts, from the entry's start.
     */
    public static final int ASK_ORDER_ID_OFFSET = 16;

    /**
     * Where {@link #bidPrice()} starts, from the entry's start.
     */
    public static final int BID_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 9;

    /**
     * Where {@link #askPrice()} starts, from the entry's start.
     */
    public static final int ASK_PRICE_OFFSET = 32;

    /**
     * The decimal places of {@link #askPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_DECIMALS = 9;

    /**
     * Where {@link #bidQtyMantissa()} starts, from the entry's start.
     */
    public static final int BID_QTY_MANTISSA_OFFSET = 40;

    /**
     * Where {@link #bidQtyExponent()} starts, from the entry's start.
     */
    public static final int BID_QTY_EXPONENT_OFFSET = 48;

    /**
     * Where {@link #askQtyMantissa()} starts, from the entry's start.
     */
    public static final int ASK_QTY_MANTISSA_OFFSET = 49;

    /**
     * Where {@link #askQtyExponent()} starts, from the entry's start.
     */
    public static final int ASK_QTY_EXPONENT_OFFSET = 57;

    /**
     * Where {@link #bidFilledQtyMantissa()} starts, from the entry's start.
     */
    public static final int BID_FILLED_QTY_MANTISSA_OFFSET = 58;

    /**
     * Where {@link #bidFilledQtyExponent()} starts, from the entry's start.
     */
    public static final int BID_FILLED_QTY_EXPONENT_OFFSET = 66;

    /**
     * Where {@link #askFilledQtyMantissa()} starts, from the entry's start.
     */
    public static final int ASK_FILLED_QTY_MANTISSA_OFFSET = 67;

    /**
     * Where {@link #askFilledQtyExponent()} starts, from the entry's start.
     */
    public static final int ASK_FILLED_QTY_EXPONENT_OFFSET = 75;

    /**
     * Where {@link #bidStatus()} starts, from the entry's start.
     */
    public static final int BID_STATUS_OFFSET = 76;

    /**
     * Where {@link #askStatus()} starts, from the entry's start.
     */
    public static final int ASK_STATUS_OFFSET = 77;

    /**
     * Where {@link #bidRejectReason()} starts, from the entry's start.
     */
    public static final int BID_REJECT_REASON_OFFSET = 78;

    /**
     * Where {@link #askRejectReason()} starts, from the entry's start.
     */
    public static final int ASK_REJECT_REASON_OFFSET = 79;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public QuoteResponseGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * instrumentId
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * bidOrderId
     *
     * @return the value
     */
    public long bidOrderId() {
        return Codec.getLongLE(buffer, offset + BID_ORDER_ID_OFFSET);
    }

    /**
     * askOrderId
     *
     * @return the value
     */
    public long askOrderId() {
        return Codec.getLongLE(buffer, offset + ASK_ORDER_ID_OFFSET);
    }

    /**
     * bidPrice
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS
     */
    public long bidPrice() {
        return Codec.getLongLE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * askPrice
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_DECIMALS
     */
    public long askPrice() {
        return Codec.getLongLE(buffer, offset + ASK_PRICE_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long bidQtyMantissa() {
        return Codec.getLongLE(buffer, offset + BID_QTY_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte bidQtyExponent() {
        return buffer.getByte(offset + BID_QTY_EXPONENT_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long askQtyMantissa() {
        return Codec.getLongLE(buffer, offset + ASK_QTY_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte askQtyExponent() {
        return buffer.getByte(offset + ASK_QTY_EXPONENT_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long bidFilledQtyMantissa() {
        return Codec.getLongLE(buffer, offset + BID_FILLED_QTY_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte bidFilledQtyExponent() {
        return buffer.getByte(offset + BID_FILLED_QTY_EXPONENT_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long askFilledQtyMantissa() {
        return Codec.getLongLE(buffer, offset + ASK_FILLED_QTY_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte askFilledQtyExponent() {
        return buffer.getByte(offset + ASK_FILLED_QTY_EXPONENT_OFFSET);
    }

    /**
     * bidStatus
     *
     * @return the value, or null when the protocol declares none for {@link #bidStatusRaw()}
     */
    public BidStatus bidStatus() {
        return BidStatus.get(bidStatusRaw());
    }

    /**
     * bidStatus
     *
     * @return the value as it was sent
     */
    public byte bidStatusRaw() {
        return buffer.getByte(offset + BID_STATUS_OFFSET);
    }

    /**
     * askStatus
     *
     * @return the value, or null when the protocol declares none for {@link #askStatusRaw()}
     */
    public AskStatus askStatus() {
        return AskStatus.get(askStatusRaw());
    }

    /**
     * askStatus
     *
     * @return the value as it was sent
     */
    public byte askStatusRaw() {
        return buffer.getByte(offset + ASK_STATUS_OFFSET);
    }

    /**
     * bidRejectReason
     *
     * @return the value, or null when the protocol declares none for {@link #bidRejectReasonRaw()}
     */
    public BidRejectReason bidRejectReason() {
        return BidRejectReason.get(bidRejectReasonRaw());
    }

    /**
     * bidRejectReason
     *
     * @return the value as it was sent
     */
    public byte bidRejectReasonRaw() {
        return buffer.getByte(offset + BID_REJECT_REASON_OFFSET);
    }

    /**
     * askRejectReason
     *
     * @return the value, or null when the protocol declares none for {@link #askRejectReasonRaw()}
     */
    public AskRejectReason askRejectReason() {
        return AskRejectReason.get(askRejectReasonRaw());
    }

    /**
     * askRejectReason
     *
     * @return the value as it was sent
     */
    public byte askRejectReasonRaw() {
        return buffer.getByte(offset + ASK_REJECT_REASON_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", bidOrderId=").append(bidOrderId());
        builder.append(", askOrderId=").append(askOrderId());
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", askPrice=").append(askPrice());
        builder.append(", bidQtyMantissa=").append(bidQtyMantissa());
        builder.append(", bidQtyExponent=").append(bidQtyExponent());
        builder.append(", askQtyMantissa=").append(askQtyMantissa());
        builder.append(", askQtyExponent=").append(askQtyExponent());
        builder.append(", bidFilledQtyMantissa=").append(bidFilledQtyMantissa());
        builder.append(", bidFilledQtyExponent=").append(bidFilledQtyExponent());
        builder.append(", askFilledQtyMantissa=").append(askFilledQtyMantissa());
        builder.append(", askFilledQtyExponent=").append(askFilledQtyExponent());
        BidStatus bidStatus = bidStatus();
        if (bidStatus == null) {
            builder.append(", bidStatus=").append(bidStatusRaw());
        }
        else {
            builder.append(", bidStatus=").append(bidStatus.name());
        }
        AskStatus askStatus = askStatus();
        if (askStatus == null) {
            builder.append(", askStatus=").append(askStatusRaw());
        }
        else {
            builder.append(", askStatus=").append(askStatus.name());
        }
        BidRejectReason bidRejectReason = bidRejectReason();
        if (bidRejectReason == null) {
            builder.append(", bidRejectReason=").append(bidRejectReasonRaw());
        }
        else {
            builder.append(", bidRejectReason=").append(bidRejectReason.name());
        }
        AskRejectReason askRejectReason = askRejectReason();
        if (askRejectReason == null) {
            builder.append(", askRejectReason=").append(askRejectReasonRaw());
        }
        else {
            builder.append(", askRejectReason=").append(askRejectReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
