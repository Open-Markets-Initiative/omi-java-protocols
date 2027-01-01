package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.groups;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.StopTriggeredTimeInForce;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.UndisclosedIcebergType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Order Optional Fields Group.
 *
 * <p>
 * OptionalFields
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class OrderOptionalFieldsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 50;

    /**
     * Where {@link #stopPx()} starts, from the entry's start.
     */
    public static final int STOP_PX_OFFSET = 0;

    /**
     * Where {@link #undisclosedPrice()} starts, from the entry's start.
     */
    public static final int UNDISCLOSED_PRICE_OFFSET = 8;

    /**
     * Where {@link #disclosedQty()} starts, from the entry's start.
     */
    public static final int DISCLOSED_QTY_OFFSET = 16;

    /**
     * Where {@link #minOrderQty()} starts, from the entry's start.
     */
    public static final int MIN_ORDER_QTY_OFFSET = 24;

    /**
     * Where {@link #quoteReqIdOptional()} starts, from the entry's start.
     */
    public static final int QUOTE_REQ_ID_OPTIONAL_OFFSET = 32;

    /**
     * Where {@link #orderExpirationTime()} starts, from the entry's start.
     */
    public static final int ORDER_EXPIRATION_TIME_OFFSET = 40;

    /**
     * Where {@link #orderExpirationDate()} starts, from the entry's start.
     */
    public static final int ORDER_EXPIRATION_DATE_OFFSET = 44;

    /**
     * Where {@link #pegOffset()} starts, from the entry's start.
     */
    public static final int PEG_OFFSET_OFFSET = 46;

    /**
     * Where {@link #tradingSession()} starts, from the entry's start.
     */
    public static final int TRADING_SESSION_OFFSET = 47;

    /**
     * Where {@link #undisclosedIcebergType()} starts, from the entry's start.
     */
    public static final int UNDISCLOSED_ICEBERG_TYPE_OFFSET = 48;

    /**
     * Where {@link #stopTriggeredTimeInForce()} starts, from the entry's start.
     */
    public static final int STOP_TRIGGERED_TIME_IN_FORCE_OFFSET = 49;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public OrderOptionalFieldsGroupEntry() {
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
     * stopPx
     *
     * @return the value
     */
    public long stopPx() {
        return Codec.getLongLE(buffer, offset + STOP_PX_OFFSET);
    }

    /**
     * undisclosedPrice
     *
     * @return the value
     */
    public long undisclosedPrice() {
        return Codec.getLongLE(buffer, offset + UNDISCLOSED_PRICE_OFFSET);
    }

    /**
     * disclosedQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long disclosedQty() {
        return Codec.getLongLE(buffer, offset + DISCLOSED_QTY_OFFSET);
    }

    /**
     * minOrderQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long minOrderQty() {
        return Codec.getLongLE(buffer, offset + MIN_ORDER_QTY_OFFSET);
    }

    /**
     * quoteReqID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteReqIdOptional() {
        return Codec.getLongLE(buffer, offset + QUOTE_REQ_ID_OPTIONAL_OFFSET);
    }

    /**
     * orderExpirationTime
     *
     * @return the value
     */
    public long orderExpirationTime() {
        return Codec.getIntLE(buffer, offset + ORDER_EXPIRATION_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * orderExpirationDate
     *
     * @return the value
     */
    public int orderExpirationDate() {
        return Codec.getShortLE(buffer, offset + ORDER_EXPIRATION_DATE_OFFSET) & 0xFFFF;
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
     * TradingSessionValidity_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tradingSession() {
        return buffer.getByte(offset + TRADING_SESSION_OFFSET);
    }

    /**
     * 1 unused bit
     *
     * @return bit 0 of {@link #tradingSession()}
     */
    public boolean tradingSessionUnusedBit() {
        return (tradingSession() & 1L) != 0L;
    }

    /**
     * Session1
     *
     * @return bit 1 of {@link #tradingSession()}
     */
    public boolean tradingSessionSession1() {
        return ((tradingSession() >>> 1) & 1L) != 0L;
    }

    /**
     * Session2
     *
     * @return bit 2 of {@link #tradingSession()}
     */
    public boolean tradingSessionSession2() {
        return ((tradingSession() >>> 2) & 1L) != 0L;
    }

    /**
     * Session3
     *
     * @return bit 3 of {@link #tradingSession()}
     */
    public boolean tradingSessionSession3() {
        return ((tradingSession() >>> 3) & 1L) != 0L;
    }

    /**
     * 4 reserved bits
     *
     * @return bits 4 through 7 of {@link #tradingSession()}
     */
    public int tradingSessionReserved5To() {
        return (int) ((tradingSession() >>> 4) & 0xFL);
    }

    /**
     * undisclosedIcebergType
     *
     * @return the value, or null when the protocol declares none for {@link #undisclosedIcebergTypeRaw()}
     */
    public UndisclosedIcebergType undisclosedIcebergType() {
        return UndisclosedIcebergType.get(undisclosedIcebergTypeRaw());
    }

    /**
     * undisclosedIcebergType
     *
     * @return the value as it was sent
     */
    public short undisclosedIcebergTypeRaw() {
        return (short) (buffer.getByte(offset + UNDISCLOSED_ICEBERG_TYPE_OFFSET) & 0xFF);
    }

    /**
     * stopTriggeredTimeInForce
     *
     * @return the value, or null when the protocol declares none for {@link #stopTriggeredTimeInForceRaw()}
     */
    public StopTriggeredTimeInForce stopTriggeredTimeInForce() {
        return StopTriggeredTimeInForce.get(stopTriggeredTimeInForceRaw());
    }

    /**
     * stopTriggeredTimeInForce
     *
     * @return the value as it was sent
     */
    public short stopTriggeredTimeInForceRaw() {
        return (short) (buffer.getByte(offset + STOP_TRIGGERED_TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("stopPx=").append(stopPx());
        builder.append(", undisclosedPrice=").append(undisclosedPrice());
        builder.append(", disclosedQty=").append(Long.toUnsignedString(disclosedQty()));
        builder.append(", minOrderQty=").append(Long.toUnsignedString(minOrderQty()));
        builder.append(", quoteReqIdOptional=").append(Long.toUnsignedString(quoteReqIdOptional()));
        builder.append(", orderExpirationTime=").append(orderExpirationTime());
        builder.append(", orderExpirationDate=").append(orderExpirationDate());
        builder.append(", pegOffset=").append(pegOffset());
        builder.append(", tradingSession=").append(tradingSession());
        UndisclosedIcebergType undisclosedIcebergType = undisclosedIcebergType();
        if (undisclosedIcebergType == null) {
            builder.append(", undisclosedIcebergType=").append(undisclosedIcebergTypeRaw());
        }
        else {
            builder.append(", undisclosedIcebergType=").append(undisclosedIcebergType.name());
        }
        StopTriggeredTimeInForce stopTriggeredTimeInForce = stopTriggeredTimeInForce();
        if (stopTriggeredTimeInForce == null) {
            builder.append(", stopTriggeredTimeInForce=").append(stopTriggeredTimeInForceRaw());
        }
        else {
            builder.append(", stopTriggeredTimeInForce=").append(stopTriggeredTimeInForce.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
