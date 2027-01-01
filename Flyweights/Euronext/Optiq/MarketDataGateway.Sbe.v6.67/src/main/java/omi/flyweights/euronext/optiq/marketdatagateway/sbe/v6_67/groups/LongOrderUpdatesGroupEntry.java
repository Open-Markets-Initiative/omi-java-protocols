package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_67.groups;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_67.enums.AccountType;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_67.enums.ActionType;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_67.enums.OrderSide;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_67.enums.OrderType;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_67.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_67.types.Flyweight;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_67.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Long Order Updates Group.
 *
 * <p>
 * Orders
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class LongOrderUpdatesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 49;

    /**
     * Where {@link #symbolIndex()} starts, from the entry's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #actionType()} starts, from the entry's start.
     */
    public static final int ACTION_TYPE_OFFSET = 4;

    /**
     * Where {@link #orderPriority()} starts, from the entry's start.
     */
    public static final int ORDER_PRIORITY_OFFSET = 5;

    /**
     * Where {@link #previousPriority()} starts, from the entry's start.
     */
    public static final int PREVIOUS_PRIORITY_OFFSET = 13;

    /**
     * Where {@link #orderType()} starts, from the entry's start.
     */
    public static final int ORDER_TYPE_OFFSET = 21;

    /**
     * Where {@link #orderPx()} starts, from the entry's start.
     */
    public static final int ORDER_PX_OFFSET = 22;

    /**
     * Where {@link #orderSide()} starts, from the entry's start.
     */
    public static final int ORDER_SIDE_OFFSET = 30;

    /**
     * Where {@link #orderQuantity()} starts, from the entry's start.
     */
    public static final int ORDER_QUANTITY_OFFSET = 31;

    /**
     * Where {@link #pegOffset()} starts, from the entry's start.
     */
    public static final int PEG_OFFSET_OFFSET = 39;

    /**
     * Where {@link #firmId()} starts, from the entry's start.
     */
    public static final int FIRM_ID_OFFSET = 40;

    /**
     * Where {@link #accountType()} starts, from the entry's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 48;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public LongOrderUpdatesGroupEntry() {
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
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * actionType
     *
     * @return the value, or null when the protocol declares none for {@link #actionTypeRaw()}
     */
    public ActionType actionType() {
        return ActionType.get(actionTypeRaw());
    }

    /**
     * actionType
     *
     * @return the value as it was sent
     */
    public short actionTypeRaw() {
        return (short) (buffer.getByte(offset + ACTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * orderPriority
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderPriority() {
        return Codec.getLongLE(buffer, offset + ORDER_PRIORITY_OFFSET);
    }

    /**
     * previousPriority
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long previousPriority() {
        return Codec.getLongLE(buffer, offset + PREVIOUS_PRIORITY_OFFSET);
    }

    /**
     * orderType
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * orderType
     *
     * @return the value as it was sent
     */
    public short orderTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * orderPx
     *
     * @return the value
     */
    public long orderPx() {
        return Codec.getLongLE(buffer, offset + ORDER_PX_OFFSET);
    }

    /**
     * orderSide
     *
     * @return the value, or null when the protocol declares none for {@link #orderSideRaw()}
     */
    public OrderSide orderSide() {
        return OrderSide.get(orderSideRaw());
    }

    /**
     * orderSide
     *
     * @return the value as it was sent
     */
    public short orderSideRaw() {
        return (short) (buffer.getByte(offset + ORDER_SIDE_OFFSET) & 0xFF);
    }

    /**
     * orderQuantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderQuantity() {
        return Codec.getLongLE(buffer, offset + ORDER_QUANTITY_OFFSET);
    }

    /**
     * pegOffset
     *
     * @return the value
     */
    public byte pegOffset() {
        return buffer.getByte(offset + PEG_OFFSET_OFFSET);
    }

    /**
     * firmID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * firmID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return Codec.getLongBE(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * accountType
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * accountType
     *
     * @return the value as it was sent
     */
    public short accountTypeRaw() {
        return (short) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        ActionType actionType = actionType();
        if (actionType == null) {
            builder.append(", actionType=").append(actionTypeRaw());
        }
        else {
            builder.append(", actionType=").append(actionType.name());
        }
        builder.append(", orderPriority=").append(Long.toUnsignedString(orderPriority()));
        builder.append(", previousPriority=").append(Long.toUnsignedString(previousPriority()));
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        builder.append(", orderPx=").append(orderPx());
        OrderSide orderSide = orderSide();
        if (orderSide == null) {
            builder.append(", orderSide=").append(orderSideRaw());
        }
        else {
            builder.append(", orderSide=").append(orderSide.name());
        }
        builder.append(", orderQuantity=").append(Long.toUnsignedString(orderQuantity()));
        builder.append(", pegOffset=").append(pegOffset());
        builder.append(", firmId=").append(firmId());
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
