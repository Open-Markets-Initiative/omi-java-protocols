package omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.messages.application;

import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.enums.OrderBookType;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.types.Codec;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.types.Flyweight;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.types.Message;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.types.TextView;

/**
 * Represents the TradeCorrectionMessage message from the MulticastMarketByPrice protocol.
 *
 * <p>
 * Sent whenever an execution on Cboe Canada NEO is corrected. Applications that simply build a Cboe Canada NEO book can ignore Trade Correction messages.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCorrectionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Correction Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 65;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderBookType()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_TYPE_OFFSET = 8;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 9;

    /**
     * Where {@link #originalQuantity()} starts, from the message's start.
     */
    public static final int ORIGINAL_QUANTITY_OFFSET = 23;

    /**
     * Where {@link #originalPrice()} starts, from the message's start.
     */
    public static final int ORIGINAL_PRICE_OFFSET = 27;

    /**
     * The decimal places of {@link #originalPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_PRICE_DECIMALS = 4;

    /**
     * Where {@link #originalSettlementType()} starts, from the message's start.
     */
    public static final int ORIGINAL_SETTLEMENT_TYPE_OFFSET = 35;

    /**
     * Where {@link #originalSettlementDate()} starts, from the message's start.
     */
    public static final int ORIGINAL_SETTLEMENT_DATE_OFFSET = 36;

    /**
     * Where {@link #correctedQuantity()} starts, from the message's start.
     */
    public static final int CORRECTED_QUANTITY_OFFSET = 40;

    /**
     * Where {@link #correctedPrice()} starts, from the message's start.
     */
    public static final int CORRECTED_PRICE_OFFSET = 44;

    /**
     * The decimal places of {@link #correctedPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CORRECTED_PRICE_DECIMALS = 4;

    /**
     * Where {@link #correctedSettlementType()} starts, from the message's start.
     */
    public static final int CORRECTED_SETTLEMENT_TYPE_OFFSET = 52;

    /**
     * Where {@link #correctedSettlementDate()} starts, from the message's start.
     */
    public static final int CORRECTED_SETTLEMENT_DATE_OFFSET = 53;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 57;

    private final TextView symbolView = new TextView(14, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCorrectionMessage() {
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
     * Time the message was generated.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Order book to which the trading status applies.
     *
     * @return the value, or null when the protocol declares none for {@link #orderBookTypeRaw()}
     */
    public OrderBookType orderBookType() {
        return OrderBookType.get(orderBookTypeRaw());
    }

    /**
     * Order book to which the trading status applies.
     *
     * @return the value as it was sent
     */
    public short orderBookTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_BOOK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Symbol (right padded with spaces).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Original number of shares executed or reported.
     *
     * @return the value
     */
    public long originalQuantity() {
        return Codec.getIntLE(buffer, offset + ORIGINAL_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Original price of the execution.
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_PRICE_DECIMALS
     */
    public long originalPrice() {
        return Codec.getLongLE(buffer, offset + ORIGINAL_PRICE_OFFSET);
    }

    /**
     * Original settlement terms of the order.
     *
     * @return the value
     */
    public short originalSettlementType() {
        return (short) (buffer.getByte(offset + ORIGINAL_SETTLEMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Original date the order would settle.
     *
     * @return the value
     */
    public long originalSettlementDate() {
        return Codec.getIntLE(buffer, offset + ORIGINAL_SETTLEMENT_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Corrected number of shares executed or reported.
     *
     * @return the value
     */
    public long correctedQuantity() {
        return Codec.getIntLE(buffer, offset + CORRECTED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Corrected price of the execution.
     *
     * @return the raw integer, the value times ten to the power of CORRECTED_PRICE_DECIMALS
     */
    public long correctedPrice() {
        return Codec.getLongLE(buffer, offset + CORRECTED_PRICE_OFFSET);
    }

    /**
     * Corrected settlement terms of the order.
     *
     * @return the value
     */
    public short correctedSettlementType() {
        return (short) (buffer.getByte(offset + CORRECTED_SETTLEMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Corrected date the order would settle.
     *
     * @return the value
     */
    public long correctedSettlementDate() {
        return Codec.getIntLE(buffer, offset + CORRECTED_SETTLEMENT_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Cboe Canada NEO generated day-unique execution identifier of this execution. Execution Id is also referenced in the Trade Break and Trade Correction messages.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executionId() {
        return Codec.getLongLE(buffer, offset + EXECUTION_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        OrderBookType orderBookType = orderBookType();
        if (orderBookType == null) {
            builder.append(", orderBookType=").append(orderBookTypeRaw());
        }
        else {
            builder.append(", orderBookType=").append(orderBookType.name());
        }
        builder.append(", symbol=").append(symbol());
        builder.append(", originalQuantity=").append(originalQuantity());
        builder.append(", originalPrice=").append(Long.toUnsignedString(originalPrice()));
        builder.append(", originalSettlementType=").append(originalSettlementType());
        builder.append(", originalSettlementDate=").append(originalSettlementDate());
        builder.append(", correctedQuantity=").append(correctedQuantity());
        builder.append(", correctedPrice=").append(Long.toUnsignedString(correctedPrice()));
        builder.append(", correctedSettlementType=").append(correctedSettlementType());
        builder.append(", correctedSettlementDate=").append(correctedSettlementDate());
        builder.append(", executionId=").append(Long.toUnsignedString(executionId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
