package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.TradeAddendum;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Spread Leg Trade Events Group.
 *
 * <p>
 * Number of fills which comprise fill quantity
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class SpreadLegTradeEventsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 45;

    /**
     * Where {@link #orderEventPx()} starts, from the entry's start.
     */
    public static final int ORDER_EVENT_PX_OFFSET = 0;

    /**
     * The decimal places of {@link #orderEventPx()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_EVENT_PX_DECIMALS = 9;

    /**
     * Where {@link #orderEventText()} starts, from the entry's start.
     */
    public static final int ORDER_EVENT_TEXT_OFFSET = 8;

    /**
     * Where {@link #orderEventExecId()} starts, from the entry's start.
     */
    public static final int ORDER_EVENT_EXEC_ID_OFFSET = 13;

    /**
     * Where {@link #orderEventQty()} starts, from the entry's start.
     */
    public static final int ORDER_EVENT_QTY_OFFSET = 17;

    /**
     * Where {@link #tradeAddendum()} starts, from the entry's start.
     */
    public static final int TRADE_ADDENDUM_OFFSET = 21;

    /**
     * Where {@link #orderEventReason()} starts, from the entry's start.
     */
    public static final int ORDER_EVENT_REASON_OFFSET = 22;

    /**
     * Where {@link #originalOrderEventExecId()} starts, from the entry's start.
     */
    public static final int ORIGINAL_ORDER_EVENT_EXEC_ID_OFFSET = 23;

    /**
     * Where {@link #contraGrossTradeAmtMantissa()} starts, from the entry's start.
     */
    public static final int CONTRA_GROSS_TRADE_AMT_MANTISSA_OFFSET = 27;

    /**
     * Where {@link #contraGrossTradeAmtExponent()} starts, from the entry's start.
     */
    public static final int CONTRA_GROSS_TRADE_AMT_EXPONENT_OFFSET = 35;

    /**
     * Where {@link #contraCalculatedCcyLastQtyMantissa()} starts, from the entry's start.
     */
    public static final int CONTRA_CALCULATED_CCY_LAST_QTY_MANTISSA_OFFSET = 36;

    /**
     * Where {@link #contraCalculatedCcyLastQtyExponent()} starts, from the entry's start.
     */
    public static final int CONTRA_CALCULATED_CCY_LAST_QTY_EXPONENT_OFFSET = 44;

    private final TextView orderEventTextView = new TextView(5, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public SpreadLegTradeEventsGroupEntry() {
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
     * Refers to the fill price; same as LastPx (Tag 31)
     *
     * @return the raw integer, the value times ten to the power of ORDER_EVENT_PX_DECIMALS
     */
    public long orderEventPx() {
        return Codec.getLongLE(buffer, offset + ORDER_EVENT_PX_OFFSET);
    }

    /**
     * Will not be present for BrokerTec US; Will be populated with the firm ID of the opposite order for BrokerTec EU bilateral trades
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderEventText() {
        return orderEventTextView.wrap(buffer, offset + ORDER_EVENT_TEXT_OFFSET);
    }

    /**
     * Will not be present for BrokerTec US; Will be populated with the firm ID of the opposite order for BrokerTec EU bilateral trades
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long orderEventTextRaw() {
        return Codec.getUnsigned5BE(buffer, offset + ORDER_EVENT_TEXT_OFFSET);
    }

    /**
     * This is a unique ID which ties together a specific fill between two orders; It will be unique per instrument per day
     *
     * @return the value
     */
    public long orderEventExecId() {
        return Codec.getIntLE(buffer, offset + ORDER_EVENT_EXEC_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Refers to the specific fill quantity between this order and the opposite order
     *
     * @return the value
     */
    public long orderEventQty() {
        return Codec.getIntLE(buffer, offset + ORDER_EVENT_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The type of event affecting an order
     *
     * @return the value, or null when the protocol declares none for {@link #tradeAddendumRaw()}
     */
    public TradeAddendum tradeAddendum() {
        return TradeAddendum.get(tradeAddendumRaw());
    }

    /**
     * The type of event affecting an order
     *
     * @return the value as it was sent
     */
    public short tradeAddendumRaw() {
        return (short) (buffer.getByte(offset + TRADE_ADDENDUM_OFFSET) & 0xFF);
    }

    /**
     * Action that caused the event to ocurr. 100=Binary Trade Reporting
     *
     * @return the value
     */
    public short orderEventReason() {
        return (short) (buffer.getByte(offset + ORDER_EVENT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Contains the previous OrderEventExecID value (Tag 1797) of the trade being adjusted or busted
     *
     * @return the value
     */
    public long originalOrderEventExecId() {
        return Codec.getIntLE(buffer, offset + ORIGINAL_ORDER_EVENT_EXEC_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long contraGrossTradeAmtMantissa() {
        return Codec.getLongLE(buffer, offset + CONTRA_GROSS_TRADE_AMT_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte contraGrossTradeAmtExponent() {
        return buffer.getByte(offset + CONTRA_GROSS_TRADE_AMT_EXPONENT_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long contraCalculatedCcyLastQtyMantissa() {
        return Codec.getLongLE(buffer, offset + CONTRA_CALCULATED_CCY_LAST_QTY_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte contraCalculatedCcyLastQtyExponent() {
        return buffer.getByte(offset + CONTRA_CALCULATED_CCY_LAST_QTY_EXPONENT_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("orderEventPx=").append(orderEventPx());
        builder.append(", orderEventText=").append(orderEventText());
        builder.append(", orderEventExecId=").append(orderEventExecId());
        builder.append(", orderEventQty=").append(orderEventQty());
        TradeAddendum tradeAddendum = tradeAddendum();
        if (tradeAddendum == null) {
            builder.append(", tradeAddendum=").append(tradeAddendumRaw());
        }
        else {
            builder.append(", tradeAddendum=").append(tradeAddendum.name());
        }
        builder.append(", orderEventReason=").append(orderEventReason());
        builder.append(", originalOrderEventExecId=").append(originalOrderEventExecId());
        builder.append(", contraGrossTradeAmtMantissa=").append(contraGrossTradeAmtMantissa());
        builder.append(", contraGrossTradeAmtExponent=").append(contraGrossTradeAmtExponent());
        builder.append(", contraCalculatedCcyLastQtyMantissa=").append(contraCalculatedCcyLastQtyMantissa());
        builder.append(", contraCalculatedCcyLastQtyExponent=").append(contraCalculatedCcyLastQtyExponent());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
