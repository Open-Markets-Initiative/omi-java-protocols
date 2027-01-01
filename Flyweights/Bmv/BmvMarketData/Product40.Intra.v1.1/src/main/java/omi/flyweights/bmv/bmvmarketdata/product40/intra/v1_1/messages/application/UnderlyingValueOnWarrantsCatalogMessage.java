package omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.enums.Exchange;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.TextView;

/**
 * Represents the UnderlyingValueOnWarrantsCatalogMessage message from the Product40 protocol.
 *
 * <p>
 * Underlying value on warrants catalog
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UnderlyingValueOnWarrantsCatalogMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Underlying Value On Warrants Catalog Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 63;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #issuer()} starts, from the message's start.
     */
    public static final int ISSUER_OFFSET = 4;

    /**
     * Where {@link #series()} starts, from the message's start.
     */
    public static final int SERIES_OFFSET = 11;

    /**
     * Where {@link #valueType()} starts, from the message's start.
     */
    public static final int VALUE_TYPE_OFFSET = 17;

    /**
     * Where {@link #underlyingIssuer()} starts, from the message's start.
     */
    public static final int UNDERLYING_ISSUER_OFFSET = 19;

    /**
     * Where {@link #underlyingSeries()} starts, from the message's start.
     */
    public static final int UNDERLYING_SERIES_OFFSET = 26;

    /**
     * Where {@link #underlyingValueType()} starts, from the message's start.
     */
    public static final int UNDERLYING_VALUE_TYPE_OFFSET = 32;

    /**
     * Where {@link #numberOfRegisteredValues()} starts, from the message's start.
     */
    public static final int NUMBER_OF_REGISTERED_VALUES_OFFSET = 34;

    /**
     * Where {@link #exchange()} starts, from the message's start.
     */
    public static final int EXCHANGE_OFFSET = 42;

    private final TextView issuerView = new TextView(7, (byte) ' ', false, true);

    private final TextView seriesView = new TextView(6, (byte) ' ', false, true);

    private final TextView valueTypeView = new TextView(2, (byte) ' ', false, true);

    private final TextView underlyingIssuerView = new TextView(7, (byte) ' ', false, true);

    private final TextView underlyingSeriesView = new TextView(6, (byte) ' ', false, true);

    private final TextView underlyingValueTypeView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UnderlyingValueOnWarrantsCatalogMessage() {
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
     * Unique code during instruments life
     *
     * @return the value
     */
    public int instrumentNumber() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * Issuer code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issuer() {
        return issuerView.wrap(buffer, offset + ISSUER_OFFSET);
    }

    /**
     * Issuer code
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
     * Value type code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView valueType() {
        return valueTypeView.wrap(buffer, offset + VALUE_TYPE_OFFSET);
    }

    /**
     * Value type code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long valueTypeRaw() {
        return (Codec.getShortBE(buffer, offset + VALUE_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Underlying value issuer code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingIssuer() {
        return underlyingIssuerView.wrap(buffer, offset + UNDERLYING_ISSUER_OFFSET);
    }

    /**
     * Underlying value issuer code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingIssuerRaw() {
        return Codec.getUnsigned7BE(buffer, offset + UNDERLYING_ISSUER_OFFSET);
    }

    /**
     * Underlying value series code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSeries() {
        return underlyingSeriesView.wrap(buffer, offset + UNDERLYING_SERIES_OFFSET);
    }

    /**
     * Underlying value series code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingSeriesRaw() {
        return Codec.getUnsigned6BE(buffer, offset + UNDERLYING_SERIES_OFFSET);
    }

    /**
     * Underlying value type code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingValueType() {
        return underlyingValueTypeView.wrap(buffer, offset + UNDERLYING_VALUE_TYPE_OFFSET);
    }

    /**
     * Underlying value type code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingValueTypeRaw() {
        return (Codec.getShortBE(buffer, offset + UNDERLYING_VALUE_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Registered value numbers code
     *
     * @return the value
     */
    public long numberOfRegisteredValues() {
        return Codec.getLongBE(buffer, offset + NUMBER_OF_REGISTERED_VALUES_OFFSET);
    }

    /**
     * Exchange where the issuer was listed M-BMV I- BIVA
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeRaw()}
     */
    public Exchange exchange() {
        return Exchange.get(exchangeRaw());
    }

    /**
     * Exchange where the issuer was listed M-BMV I- BIVA
     *
     * @return the value as it was sent
     */
    public char exchangeRaw() {
        return (char) (buffer.getByte(offset + EXCHANGE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", issuer=").append(issuer());
        builder.append(", series=").append(series());
        builder.append(", valueType=").append(valueType());
        builder.append(", underlyingIssuer=").append(underlyingIssuer());
        builder.append(", underlyingSeries=").append(underlyingSeries());
        builder.append(", underlyingValueType=").append(underlyingValueType());
        builder.append(", numberOfRegisteredValues=").append(numberOfRegisteredValues());
        Exchange exchange = exchange();
        if (exchange == null) {
            builder.append(", exchange=").append(exchangeRaw());
        }
        else {
            builder.append(", exchange=").append(exchange.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
