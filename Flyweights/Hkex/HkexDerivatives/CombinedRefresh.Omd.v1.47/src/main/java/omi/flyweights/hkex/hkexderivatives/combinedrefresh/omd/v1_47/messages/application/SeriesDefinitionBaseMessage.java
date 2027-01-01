package omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.messages.application;

import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.enums.FinancialProduct;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.enums.PutOrCall;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.types.Codec;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.types.Message;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.types.TextView;

/**
 * Represents the SeriesDefinitionBaseMessage message from the CombinedRefresh protocol.
 *
 * <p>
 * Describes basic series information
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SeriesDefinitionBaseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Series Definition Base Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 56;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #financialProduct()} starts, from the message's start.
     */
    public static final int FINANCIAL_PRODUCT_OFFSET = 36;

    /**
     * Where {@link #numberOfDecimalsPrice()} starts, from the message's start.
     */
    public static final int NUMBER_OF_DECIMALS_PRICE_OFFSET = 37;

    /**
     * Where {@link #numberOfLegs()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LEGS_OFFSET = 39;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 40;

    /**
     * Where {@link #expirationDate()} starts, from the message's start.
     */
    public static final int EXPIRATION_DATE_OFFSET = 44;

    /**
     * Where {@link #decimalInStrikePrice()} starts, from the message's start.
     */
    public static final int DECIMAL_IN_STRIKE_PRICE_OFFSET = 52;

    /**
     * Where {@link #putOrCall()} starts, from the message's start.
     */
    public static final int PUT_OR_CALL_OFFSET = 54;

    private final TextView symbolView = new TextView(32, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SeriesDefinitionBaseMessage() {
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
     * Uniquely identifies a series
     *
     * @return the value
     */
    public long orderbookId() {
        return Codec.getIntLE(buffer, offset + ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Short Name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Financial Product
     *
     * @return the value, or null when the protocol declares none for {@link #financialProductRaw()}
     */
    public FinancialProduct financialProduct() {
        return FinancialProduct.get(financialProductRaw());
    }

    /**
     * Financial Product
     *
     * @return the value as it was sent
     */
    public short financialProductRaw() {
        return (short) (buffer.getByte(offset + FINANCIAL_PRODUCT_OFFSET) & 0xFF);
    }

    /**
     * The number of decimals used in
     *
     * @return the value
     */
    public int numberOfDecimalsPrice() {
        return Codec.getShortLE(buffer, offset + NUMBER_OF_DECIMALS_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * Number of legs in the series
     *
     * @return the value
     */
    public short numberOfLegs() {
        return (short) (buffer.getByte(offset + NUMBER_OF_LEGS_OFFSET) & 0xFF);
    }

    /**
     * In general, it is the price at which a
     *
     * @return the value
     */
    public int strikePrice() {
        return Codec.getIntLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Expiry date of the series
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long expirationDate() {
        return Codec.getClock(buffer, offset + EXPIRATION_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Number of implicit decimals
     *
     * @return the value
     */
    public int decimalInStrikePrice() {
        return Codec.getShortLE(buffer, offset + DECIMAL_IN_STRIKE_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * Identifies whether the series is a put or call type
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * Identifies whether the series is a put or call type
     *
     * @return the value as it was sent
     */
    public short putOrCallRaw() {
        return (short) (buffer.getByte(offset + PUT_OR_CALL_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderbookId=").append(orderbookId());
        builder.append(", symbol=").append(symbol());
        FinancialProduct financialProduct = financialProduct();
        if (financialProduct == null) {
            builder.append(", financialProduct=").append(financialProductRaw());
        }
        else {
            builder.append(", financialProduct=").append(financialProduct.name());
        }
        builder.append(", numberOfDecimalsPrice=").append(numberOfDecimalsPrice());
        builder.append(", numberOfLegs=").append(numberOfLegs());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", expirationDate=");
        Codec.appendText(builder, buffer, offset + EXPIRATION_DATE_OFFSET, 8);
        builder.append(", decimalInStrikePrice=").append(decimalInStrikePrice());
        PutOrCall putOrCall = putOrCall();
        if (putOrCall == null) {
            builder.append(", putOrCall=").append(putOrCallRaw());
        }
        else {
            builder.append(", putOrCall=").append(putOrCall.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
