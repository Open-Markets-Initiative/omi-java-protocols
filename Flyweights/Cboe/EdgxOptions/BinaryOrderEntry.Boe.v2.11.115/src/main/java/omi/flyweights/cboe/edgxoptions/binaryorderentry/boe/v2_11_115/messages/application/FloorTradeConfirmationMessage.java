package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.PriceType;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.PutOrCall;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.TextView;

/**
 * Represents the FloorTradeConfirmationMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Floor Trade Confirmation Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FloorTradeConfirmationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Floor Trade Confirmation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 73;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 0;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 20;

    /**
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 28;

    /**
     * Where {@link #putOrCall()} starts, from the message's start.
     */
    public static final int PUT_OR_CALL_OFFSET = 36;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 37;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 45;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 49;

    /**
     * Where {@link #priceType()} starts, from the message's start.
     */
    public static final int PRICE_TYPE_OFFSET = 57;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView symbolLongView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FloorTradeConfirmationMessage() {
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
     * Corresponds to ClOrdID (11) in Cboe FIX. ID chosen by the client. Characters in the ASCII range 33-126 are allowed, except for comma, semicolon, pipe, the ‘at’ symbol (@) and double quotes. If the ClOrdID matches a live order, the order will be rejected as duplicate. Note: Cboe only enforces uniqueness of ClOrdID values among currently live orders, which includes long-lived, persisting GTC/GTD orders. However, we strongly recommend that you keep your ClOrdID values unique.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Corresponds to ExecID (17) in Cboe FIX. Execution ID. Unique across all matching units on a given day. Note: ExecIDs will be represented on ODROP and FIXDROP ports as nine character, base 36 ASCII. Leading zeros should be added if the converted base 36 value is shorter than nine characters. Table 2. Example Conversion Decimal Base 36 28294005440239 A1234B567 76335905726621 R248BC23H 728557228187 09AP05V2Z
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * Symbol Long
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolLong() {
        return symbolLongView.wrap(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * Symbol Long
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolLongRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * Put Or Call
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * Put Or Call
     *
     * @return the value as it was sent
     */
    public char putOrCallRaw() {
        return (char) (buffer.getByte(offset + PUT_OR_CALL_OFFSET) & 0xFF);
    }

    /**
     * Strike Price
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Maturity Date
     *
     * @return the value
     */
    public long maturityDate() {
        return Codec.getIntLE(buffer, offset + MATURITY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Report send time (for audit).
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Price Type
     *
     * @return the value, or null when the protocol declares none for {@link #priceTypeRaw()}
     */
    public PriceType priceType() {
        return PriceType.get(priceTypeRaw());
    }

    /**
     * Price Type
     *
     * @return the value as it was sent
     */
    public char priceTypeRaw() {
        return (char) (buffer.getByte(offset + PRICE_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clOrdId=").append(clOrdId());
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        builder.append(", symbolLong=").append(symbolLong());
        PutOrCall putOrCall = putOrCall();
        if (putOrCall == null) {
            builder.append(", putOrCall=").append(putOrCallRaw());
        }
        else {
            builder.append(", putOrCall=").append(putOrCall.name());
        }
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", transactionTime=").append(transactionTime());
        PriceType priceType = priceType();
        if (priceType == null) {
            builder.append(", priceType=").append(priceTypeRaw());
        }
        else {
            builder.append(", priceType=").append(priceType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
