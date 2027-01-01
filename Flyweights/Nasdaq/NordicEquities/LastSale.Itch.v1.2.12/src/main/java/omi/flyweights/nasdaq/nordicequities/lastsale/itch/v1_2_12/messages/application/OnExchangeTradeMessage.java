package omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.messages.application;

import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.enums.TradeType;
import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.enums.TransactionToBeCleared;
import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.types.Codec;
import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.types.Message;
import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.types.TextView;

/**
 * Represents the OnExchangeTradeMessage message from the LastSale protocol.
 *
 * <p>
 * Relays on exchange trade transactions executed or deferred to the current business day
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OnExchangeTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "On Exchange Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 92;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 8;

    /**
     * Where {@link #orderBook()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_OFFSET = 10;

    /**
     * Where {@link #executionDate()} starts, from the message's start.
     */
    public static final int EXECUTION_DATE_OFFSET = 14;

    /**
     * Where {@link #executionTime()} starts, from the message's start.
     */
    public static final int EXECUTION_TIME_OFFSET = 18;

    /**
     * Where {@link #agreementDate()} starts, from the message's start.
     */
    public static final int AGREEMENT_DATE_OFFSET = 26;

    /**
     * Where {@link #agreementTime()} starts, from the message's start.
     */
    public static final int AGREEMENT_TIME_OFFSET = 30;

    /**
     * Where {@link #priceOnExchange()} starts, from the message's start.
     */
    public static final int PRICE_ON_EXCHANGE_OFFSET = 38;

    /**
     * The decimal places of {@link #priceOnExchange()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_ON_EXCHANGE_DECIMALS = 6;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 46;

    /**
     * Where {@link #venueOfExecution()} starts, from the message's start.
     */
    public static final int VENUE_OF_EXECUTION_OFFSET = 54;

    /**
     * Where {@link #transactionIdentifierCode()} starts, from the message's start.
     */
    public static final int TRANSACTION_IDENTIFIER_CODE_OFFSET = 58;

    /**
     * Where {@link #mmtTradeFlags()} starts, from the message's start.
     */
    public static final int MMT_TRADE_FLAGS_OFFSET = 68;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 82;

    /**
     * Where {@link #mpidBuyer()} starts, from the message's start.
     */
    public static final int MPID_BUYER_OFFSET = 83;

    /**
     * Where {@link #mpidSeller()} starts, from the message's start.
     */
    public static final int MPID_SELLER_OFFSET = 87;

    /**
     * Where {@link #transactionToBeCleared()} starts, from the message's start.
     */
    public static final int TRANSACTION_TO_BE_CLEARED_OFFSET = 91;

    private final TextView venueOfExecutionView = new TextView(4, (byte) ' ', false, true);

    private final TextView transactionIdentifierCodeView = new TextView(10, (byte) ' ', false, true);

    private final TextView mmtTradeFlagsView = new TextView(14, (byte) ' ', false, true);

    private final TextView mpidBuyerView = new TextView(4, (byte) ' ', false, true);

    private final TextView mpidSellerView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OnExchangeTradeMessage() {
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
     * Nanoseconds since midnight, the publication time
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Nasdaq Nordic internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Order book id
     *
     * @return the value
     */
    public long orderBook() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Date of execution
     *
     * @return the value
     */
    public long executionDate() {
        return Codec.getIntBE(buffer, offset + EXECUTION_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time of execution
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executionTime() {
        return Codec.getLongBE(buffer, offset + EXECUTION_TIME_OFFSET);
    }

    /**
     * Date of agreement
     *
     * @return the value
     */
    public long agreementDate() {
        return Codec.getIntBE(buffer, offset + AGREEMENT_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time of agreement
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long agreementTime() {
        return Codec.getLongBE(buffer, offset + AGREEMENT_TIME_OFFSET);
    }

    /**
     * Execution price
     *
     * @return the raw integer, the value times ten to the power of PRICE_ON_EXCHANGE_DECIMALS
     */
    public long priceOnExchange() {
        return Codec.getLongBE(buffer, offset + PRICE_ON_EXCHANGE_OFFSET);
    }

    /**
     * Execution quantity with runtime decimal places
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Mic code of the execution venue
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView venueOfExecution() {
        return venueOfExecutionView.wrap(buffer, offset + VENUE_OF_EXECUTION_OFFSET);
    }

    /**
     * Mic code of the execution venue
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long venueOfExecutionRaw() {
        return (Codec.getIntBE(buffer, offset + VENUE_OF_EXECUTION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Trade match id assigned to each trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView transactionIdentifierCode() {
        return transactionIdentifierCodeView.wrap(buffer, offset + TRANSACTION_IDENTIFIER_CODE_OFFSET);
    }

    /**
     * Market model typology trade flags
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtTradeFlags() {
        return mmtTradeFlagsView.wrap(buffer, offset + MMT_TRADE_FLAGS_OFFSET);
    }

    /**
     * Type of negotiated trade
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * Type of negotiated trade
     *
     * @return the value as it was sent
     */
    public char tradeTypeRaw() {
        return (char) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The Mpid of the buyer, if public
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpidBuyer() {
        return mpidBuyerView.wrap(buffer, offset + MPID_BUYER_OFFSET);
    }

    /**
     * The Mpid of the buyer, if public
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidBuyerRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_BUYER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * The Mpid of the seller, if public
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpidSeller() {
        return mpidSellerView.wrap(buffer, offset + MPID_SELLER_OFFSET);
    }

    /**
     * The Mpid of the seller, if public
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidSellerRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_SELLER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Whether the transaction is to be cleared
     *
     * @return the value, or null when the protocol declares none for {@link #transactionToBeClearedRaw()}
     */
    public TransactionToBeCleared transactionToBeCleared() {
        return TransactionToBeCleared.get(transactionToBeClearedRaw());
    }

    /**
     * Whether the transaction is to be cleared
     *
     * @return the value as it was sent
     */
    public char transactionToBeClearedRaw() {
        return (char) (buffer.getByte(offset + TRANSACTION_TO_BE_CLEARED_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", trackingNumber=").append(trackingNumber());
        builder.append(", orderBook=").append(orderBook());
        builder.append(", executionDate=").append(executionDate());
        builder.append(", executionTime=").append(Long.toUnsignedString(executionTime()));
        builder.append(", agreementDate=").append(agreementDate());
        builder.append(", agreementTime=").append(Long.toUnsignedString(agreementTime()));
        builder.append(", priceOnExchange=").append(Long.toUnsignedString(priceOnExchange()));
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", venueOfExecution=").append(venueOfExecution());
        builder.append(", transactionIdentifierCode=").append(transactionIdentifierCode());
        builder.append(", mmtTradeFlags=").append(mmtTradeFlags());
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        builder.append(", mpidBuyer=").append(mpidBuyer());
        builder.append(", mpidSeller=").append(mpidSeller());
        TransactionToBeCleared transactionToBeCleared = transactionToBeCleared();
        if (transactionToBeCleared == null) {
            builder.append(", transactionToBeCleared=").append(transactionToBeClearedRaw());
        }
        else {
            builder.append(", transactionToBeCleared=").append(transactionToBeCleared.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
