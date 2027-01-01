package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.CurrencyType;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Settlement;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.TextView;

/**
 * Represents the PublicOfferingsMessage message from the Snapshot protocol.
 *
 * <p>
 * Trade from a Public offering.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PublicOfferingsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Public Offerings Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 66;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #number()} starts, from the message's start.
     */
    public static final int NUMBER_OFFSET = 4;

    /**
     * Where {@link #volumeLong()} starts, from the message's start.
     */
    public static final int VOLUME_LONG_OFFSET = 8;

    /**
     * Where {@link #discountRateOrPrice()} starts, from the message's start.
     */
    public static final int DISCOUNT_RATE_OR_PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #discountRateOrPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DISCOUNT_RATE_OR_PRICE_DECIMALS = 8;

    /**
     * Where {@link #rateOfReturn()} starts, from the message's start.
     */
    public static final int RATE_OF_RETURN_OFFSET = 24;

    /**
     * The decimal places of {@link #rateOfReturn()}: its raw integer is the value times ten to this power.
     */
    public static final int RATE_OF_RETURN_DECIMALS = 4;

    /**
     * Where {@link #termDays()} starts, from the message's start.
     */
    public static final int TERM_DAYS_OFFSET = 28;

    /**
     * Where {@link #currencyType()} starts, from the message's start.
     */
    public static final int CURRENCY_TYPE_OFFSET = 30;

    /**
     * Where {@link #settlement()} starts, from the message's start.
     */
    public static final int SETTLEMENT_OFFSET = 31;

    /**
     * Where {@link #buyBroker()} starts, from the message's start.
     */
    public static final int BUY_BROKER_OFFSET = 32;

    /**
     * Where {@link #sellBroker()} starts, from the message's start.
     */
    public static final int SELL_BROKER_OFFSET = 37;

    /**
     * Where {@link #placementDate()} starts, from the message's start.
     */
    public static final int PLACEMENT_DATE_OFFSET = 42;

    /**
     * Where {@link #issueDate()} starts, from the message's start.
     */
    public static final int ISSUE_DATE_OFFSET = 50;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 58;

    private final TextView buyBrokerView = new TextView(5, (byte) ' ', false, true);

    private final TextView sellBrokerView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PublicOfferingsMessage() {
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
     * Always zero
     *
     * @return the value
     */
    public int instrumentNumber() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * Virtual trade number
     *
     * @return the value
     */
    public int number() {
        return Codec.getIntBE(buffer, offset + NUMBER_OFFSET);
    }

    /**
     * Traded volume
     *
     * @return the value
     */
    public long volumeLong() {
        return Codec.getLongBE(buffer, offset + VOLUME_LONG_OFFSET);
    }

    /**
     * Discount rate or price
     *
     * @return the raw integer, the value times ten to the power of DISCOUNT_RATE_OR_PRICE_DECIMALS
     */
    public long discountRateOrPrice() {
        return Codec.getLongBE(buffer, offset + DISCOUNT_RATE_OR_PRICE_OFFSET);
    }

    /**
     * Rate of return
     *
     * @return the raw integer, the value times ten to the power of RATE_OF_RETURN_DECIMALS
     */
    public int rateOfReturn() {
        return Codec.getIntBE(buffer, offset + RATE_OF_RETURN_OFFSET);
    }

    /**
     * Term Days
     *
     * @return the value
     */
    public short termDays() {
        return Codec.getShortBE(buffer, offset + TERM_DAYS_OFFSET);
    }

    /**
     * N – Mexican currency D-Dollar
     *
     * @return the value, or null when the protocol declares none for {@link #currencyTypeRaw()}
     */
    public CurrencyType currencyType() {
        return CurrencyType.get(currencyTypeRaw());
    }

    /**
     * N – Mexican currency D-Dollar
     *
     * @return the value as it was sent
     */
    public char currencyTypeRaw() {
        return (char) (buffer.getByte(offset + CURRENCY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * See the table of Settlement Type Catalog on the Connections and Appendix document
     *
     * @return the value, or null when the protocol declares none for {@link #settlementRaw()}
     */
    public Settlement settlement() {
        return Settlement.get(settlementRaw());
    }

    /**
     * See the table of Settlement Type Catalog on the Connections and Appendix document
     *
     * @return the value as it was sent
     */
    public char settlementRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_OFFSET) & 0xFF);
    }

    /**
     * Buyers’ brokerage house short key
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyBroker() {
        return buyBrokerView.wrap(buffer, offset + BUY_BROKER_OFFSET);
    }

    /**
     * Buyers’ brokerage house short key
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long buyBrokerRaw() {
        return Codec.getUnsigned5BE(buffer, offset + BUY_BROKER_OFFSET);
    }

    /**
     * Seller’s brokerage house short key
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellBroker() {
        return sellBrokerView.wrap(buffer, offset + SELL_BROKER_OFFSET);
    }

    /**
     * Seller’s brokerage house short key
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sellBrokerRaw() {
        return Codec.getUnsigned5BE(buffer, offset + SELL_BROKER_OFFSET);
    }

    /**
     * Placement date
     *
     * @return the value
     */
    public long placementDate() {
        return Codec.getLongBE(buffer, offset + PLACEMENT_DATE_OFFSET);
    }

    /**
     * Issue date
     *
     * @return the value
     */
    public long issueDate() {
        return Codec.getLongBE(buffer, offset + ISSUE_DATE_OFFSET);
    }

    /**
     * Maturity date
     *
     * @return the value
     */
    public long maturityDate() {
        return Codec.getLongBE(buffer, offset + MATURITY_DATE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", number=").append(number());
        builder.append(", volumeLong=").append(volumeLong());
        builder.append(", discountRateOrPrice=").append(discountRateOrPrice());
        builder.append(", rateOfReturn=").append(rateOfReturn());
        builder.append(", termDays=").append(termDays());
        CurrencyType currencyType = currencyType();
        if (currencyType == null) {
            builder.append(", currencyType=").append(currencyTypeRaw());
        }
        else {
            builder.append(", currencyType=").append(currencyType.name());
        }
        Settlement settlement = settlement();
        if (settlement == null) {
            builder.append(", settlement=").append(settlementRaw());
        }
        else {
            builder.append(", settlement=").append(settlement.name());
        }
        builder.append(", buyBroker=").append(buyBroker());
        builder.append(", sellBroker=").append(sellBroker());
        builder.append(", placementDate=").append(placementDate());
        builder.append(", issueDate=").append(issueDate());
        builder.append(", maturityDate=").append(maturityDate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
