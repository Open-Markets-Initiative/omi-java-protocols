package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.messages.application;

import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums.OddLotFlag;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums.OrderVerb;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Codec;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Flyweight;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Message;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.TextView;

/**
 * Represents the AddOrderMessage message from the Retransmission protocol.
 *
 * <p>
 * A new order added to the displayed book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 71;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #orderNumber()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OFFSET = 4;

    /**
     * Where {@link #orderVerb()} starts, from the message's start.
     */
    public static final int ORDER_VERB_OFFSET = 22;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 23;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 27;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 39;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 43;

    /**
     * Where {@link #settlementTerm()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TERM_OFFSET = 46;

    /**
     * Where {@link #oddLotFlag()} starts, from the message's start.
     */
    public static final int ODD_LOT_FLAG_OFFSET = 54;

    /**
     * Where {@link #exchangeTimestamp()} starts, from the message's start.
     */
    public static final int EXCHANGE_TIMESTAMP_OFFSET = 55;

    /**
     * Where {@link #priorityTimestamp()} starts, from the message's start.
     */
    public static final int PRIORITY_TIMESTAMP_OFFSET = 63;

    private final TextView orderNumberView = new TextView(18, (byte) ' ', false, true);

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    private final TextView firmIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView settlementTermView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddOrderMessage() {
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
     * Nanoseconds since last Timestamp-Seconds message.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntBE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique reference number assigned to the new order.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderNumber() {
        return orderNumberView.wrap(buffer, offset + ORDER_NUMBER_OFFSET);
    }

    /**
     * "B" Buy, "S" Sell.
     *
     * @return the value, or null when the protocol declares none for {@link #orderVerbRaw()}
     */
    public OrderVerb orderVerb() {
        return OrderVerb.get(orderVerbRaw());
    }

    /**
     * "B" Buy, "S" Sell.
     *
     * @return the value as it was sent
     */
    public char orderVerbRaw() {
        return (char) (buffer.getByte(offset + ORDER_VERB_OFFSET) & 0xFF);
    }

    /**
     * Total quantity of the order being added to the book.
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Price of the new order.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * 3 digit integer FirmId. "001" means anonymous.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * 3 digit integer FirmId. "001" means anonymous.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * Override Settlement Term. "T" = Cash Today (T+0), "N" = Non-Net, "R" = Non-Resident, or a Special Settlement Date in YYYYMMDD format. Left blank " " if default settlement.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlementTerm() {
        return settlementTermView.wrap(buffer, offset + SETTLEMENT_TERM_OFFSET);
    }

    /**
     * Override Settlement Term. "T" = Cash Today (T+0), "N" = Non-Net, "R" = Non-Resident, or a Special Settlement Date in YYYYMMDD format. Left blank " " if default settlement.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long settlementTermRaw() {
        return Codec.getLongBE(buffer, offset + SETTLEMENT_TERM_OFFSET);
    }

    /**
     * "Y" = Odd lot order, "N" = Not an odd lot.
     *
     * @return the value, or null when the protocol declares none for {@link #oddLotFlagRaw()}
     */
    public OddLotFlag oddLotFlag() {
        return OddLotFlag.get(oddLotFlagRaw());
    }

    /**
     * "Y" = Odd lot order, "N" = Not an odd lot.
     *
     * @return the value as it was sent
     */
    public char oddLotFlagRaw() {
        return (char) (buffer.getByte(offset + ODD_LOT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Official exchange time. Milliseconds since EPOCH (Jan 1, 0:0:0, 1970).
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long exchangeTimestamp() {
        return Codec.getLongBE(buffer, offset + EXCHANGE_TIMESTAMP_OFFSET);
    }

    /**
     * Priority timestamp. Milliseconds since EPOCH (Jan 1, 0:0:0, 1970).
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long priorityTimestamp() {
        return Codec.getLongBE(buffer, offset + PRIORITY_TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", orderNumber=").append(orderNumber());
        OrderVerb orderVerb = orderVerb();
        if (orderVerb == null) {
            builder.append(", orderVerb=").append(orderVerbRaw());
        }
        else {
            builder.append(", orderVerb=").append(orderVerb.name());
        }
        builder.append(", quantity=").append(quantity());
        builder.append(", symbol=").append(symbol());
        builder.append(", price=").append(price());
        builder.append(", firmId=").append(firmId());
        builder.append(", settlementTerm=").append(settlementTerm());
        OddLotFlag oddLotFlag = oddLotFlag();
        if (oddLotFlag == null) {
            builder.append(", oddLotFlag=").append(oddLotFlagRaw());
        }
        else {
            builder.append(", oddLotFlag=").append(oddLotFlag.name());
        }
        builder.append(", exchangeTimestamp=").append(Long.toUnsignedString(exchangeTimestamp()));
        builder.append(", priorityTimestamp=").append(Long.toUnsignedString(priorityTimestamp()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
