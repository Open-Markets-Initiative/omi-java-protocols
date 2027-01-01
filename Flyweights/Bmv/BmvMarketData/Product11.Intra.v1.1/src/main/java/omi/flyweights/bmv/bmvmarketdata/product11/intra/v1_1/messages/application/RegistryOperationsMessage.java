package omi.flyweights.bmv.bmvmarketdata.product11.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product11.intra.v1_1.enums.Income;
import omi.flyweights.bmv.bmvmarketdata.product11.intra.v1_1.enums.Movement;
import omi.flyweights.bmv.bmvmarketdata.product11.intra.v1_1.enums.OfferType;
import omi.flyweights.bmv.bmvmarketdata.product11.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product11.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product11.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.product11.intra.v1_1.types.TextView;

/**
 * Represents the RegistryOperationsMessage message from the Product11 protocol.
 *
 * <p>
 * Sent whenever there is a debt or capital instrument placement.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RegistryOperationsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Registry Operations Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 61;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #offerType()} starts, from the message's start.
     */
    public static final int OFFER_TYPE_OFFSET = 4;

    /**
     * Where {@link #income()} starts, from the message's start.
     */
    public static final int INCOME_OFFSET = 5;

    /**
     * Where {@link #valueType()} starts, from the message's start.
     */
    public static final int VALUE_TYPE_OFFSET = 6;

    /**
     * Where {@link #issuer()} starts, from the message's start.
     */
    public static final int ISSUER_OFFSET = 10;

    /**
     * Where {@link #series()} starts, from the message's start.
     */
    public static final int SERIES_OFFSET = 17;

    /**
     * Where {@link #maximumVolume()} starts, from the message's start.
     */
    public static final int MAXIMUM_VOLUME_OFFSET = 23;

    /**
     * Where {@link #registeredVolume()} starts, from the message's start.
     */
    public static final int REGISTERED_VOLUME_OFFSET = 31;

    /**
     * Where {@link #priceRate()} starts, from the message's start.
     */
    public static final int PRICE_RATE_OFFSET = 39;

    /**
     * The decimal places of {@link #priceRate()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_RATE_DECIMALS = 8;

    /**
     * Where {@link #settlementDate()} starts, from the message's start.
     */
    public static final int SETTLEMENT_DATE_OFFSET = 47;

    /**
     * Where {@link #firm()} starts, from the message's start.
     */
    public static final int FIRM_OFFSET = 55;

    /**
     * Where {@link #movement()} starts, from the message's start.
     */
    public static final int MOVEMENT_OFFSET = 60;

    private final TextView valueTypeView = new TextView(4, (byte) ' ', false, true);

    private final TextView issuerView = new TextView(7, (byte) ' ', false, true);

    private final TextView seriesView = new TextView(6, (byte) ' ', false, true);

    private final TextView firmView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RegistryOperationsMessage() {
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
     * See the Public Offerings Catalog on the Connections and Appendix document
     *
     * @return the value, or null when the protocol declares none for {@link #offerTypeRaw()}
     */
    public OfferType offerType() {
        return OfferType.get(offerTypeRaw());
    }

    /**
     * See the Public Offerings Catalog on the Connections and Appendix document
     *
     * @return the value as it was sent
     */
    public char offerTypeRaw() {
        return (char) (buffer.getByte(offset + OFFER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * V-Variable income F-Fixed Income W-Warrants
     *
     * @return the value, or null when the protocol declares none for {@link #incomeRaw()}
     */
    public Income income() {
        return Income.get(incomeRaw());
    }

    /**
     * V-Variable income F-Fixed Income W-Warrants
     *
     * @return the value as it was sent
     */
    public char incomeRaw() {
        return (char) (buffer.getByte(offset + INCOME_OFFSET) & 0xFF);
    }

    /**
     * Value type
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView valueType() {
        return valueTypeView.wrap(buffer, offset + VALUE_TYPE_OFFSET);
    }

    /**
     * Value type
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long valueTypeRaw() {
        return (Codec.getIntBE(buffer, offset + VALUE_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Issuers code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issuer() {
        return issuerView.wrap(buffer, offset + ISSUER_OFFSET);
    }

    /**
     * Issuers code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issuerRaw() {
        return Codec.getUnsigned7BE(buffer, offset + ISSUER_OFFSET);
    }

    /**
     * Series code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView series() {
        return seriesView.wrap(buffer, offset + SERIES_OFFSET);
    }

    /**
     * Series code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long seriesRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SERIES_OFFSET);
    }

    /**
     * Maximum Volume
     *
     * @return the value
     */
    public long maximumVolume() {
        return Codec.getLongBE(buffer, offset + MAXIMUM_VOLUME_OFFSET);
    }

    /**
     * Registered Volume
     *
     * @return the value
     */
    public long registeredVolume() {
        return Codec.getLongBE(buffer, offset + REGISTERED_VOLUME_OFFSET);
    }

    /**
     * Operation registry price
     *
     * @return the raw integer, the value times ten to the power of PRICE_RATE_DECIMALS
     */
    public long priceRate() {
        return Codec.getLongBE(buffer, offset + PRICE_RATE_OFFSET);
    }

    /**
     * Settlement date
     *
     * @return the value
     */
    public long settlementDate() {
        return Codec.getLongBE(buffer, offset + SETTLEMENT_DATE_OFFSET);
    }

    /**
     * Managing Brokerage Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firm() {
        return firmView.wrap(buffer, offset + FIRM_OFFSET);
    }

    /**
     * Managing Brokerage Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + FIRM_OFFSET);
    }

    /**
     * A-Registry operation U-Operation authorization C-Placement operation B-Delete operation
     *
     * @return the value, or null when the protocol declares none for {@link #movementRaw()}
     */
    public Movement movement() {
        return Movement.get(movementRaw());
    }

    /**
     * A-Registry operation U-Operation authorization C-Placement operation B-Delete operation
     *
     * @return the value as it was sent
     */
    public char movementRaw() {
        return (char) (buffer.getByte(offset + MOVEMENT_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        OfferType offerType = offerType();
        if (offerType == null) {
            builder.append(", offerType=").append(offerTypeRaw());
        }
        else {
            builder.append(", offerType=").append(offerType.name());
        }
        Income income = income();
        if (income == null) {
            builder.append(", income=").append(incomeRaw());
        }
        else {
            builder.append(", income=").append(income.name());
        }
        builder.append(", valueType=").append(valueType());
        builder.append(", issuer=").append(issuer());
        builder.append(", series=").append(series());
        builder.append(", maximumVolume=").append(maximumVolume());
        builder.append(", registeredVolume=").append(registeredVolume());
        builder.append(", priceRate=").append(priceRate());
        builder.append(", settlementDate=").append(settlementDate());
        builder.append(", firm=").append(firm());
        Movement movement = movement();
        if (movement == null) {
            builder.append(", movement=").append(movementRaw());
        }
        else {
            builder.append(", movement=").append(movement.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
