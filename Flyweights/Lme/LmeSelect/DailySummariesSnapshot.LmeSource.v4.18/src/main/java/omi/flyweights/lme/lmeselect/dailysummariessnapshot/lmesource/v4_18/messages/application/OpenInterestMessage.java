package omi.flyweights.lme.lmeselect.dailysummariessnapshot.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.dailysummariessnapshot.lmesource.v4_18.enums.ContractType;
import omi.flyweights.lme.lmeselect.dailysummariessnapshot.lmesource.v4_18.enums.OpenInterestType;
import omi.flyweights.lme.lmeselect.dailysummariessnapshot.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.dailysummariessnapshot.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.dailysummariessnapshot.lmesource.v4_18.types.Message;
import omi.flyweights.lme.lmeselect.dailysummariessnapshot.lmesource.v4_18.types.TextView;

/**
 * Represents the OpenInterestMessage message from the DailySummariesSnapshot protocol.
 *
 * <p>
 * Reports Exchange and Market Open Interest for open positions in futures and options contracts. Exchange open interest volumes are provided per currency, by contract code, and not aggregated across currencies, whereas market open interest volumes are aggregated across currencies and reported against USD denominated instruments.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OpenInterestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Open Interest Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #businessDate()} starts, from the message's start.
     */
    public static final int BUSINESS_DATE_OFFSET = 0;

    /**
     * Where {@link #openInterestType()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_TYPE_OFFSET = 4;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 5;

    /**
     * Where {@link #productCode()} starts, from the message's start.
     */
    public static final int PRODUCT_CODE_OFFSET = 13;

    /**
     * Where {@link #contractCode()} starts, from the message's start.
     */
    public static final int CONTRACT_CODE_OFFSET = 15;

    /**
     * Where {@link #contractType()} starts, from the message's start.
     */
    public static final int CONTRACT_TYPE_OFFSET = 27;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 28;

    private final TextView productCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView contractCodeView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OpenInterestMessage() {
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
     * The business date for which the open interest is being reported, as YYYYMMDD.
     *
     * @return the value
     */
    public long businessDate() {
        return Codec.getIntLE(buffer, offset + BUSINESS_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Type of open interest. The specification names this field Type; it is qualified here because the Reference FX Rate and Warrant Band messages give a Type of their own carrying different sets of values.
     *
     * @return the value, or null when the protocol declares none for {@link #openInterestTypeRaw()}
     */
    public OpenInterestType openInterestType() {
        return OpenInterestType.get(openInterestTypeRaw());
    }

    /**
     * Type of open interest. The specification names this field Type; it is qualified here because the Reference FX Rate and Warrant Band messages give a Type of their own carrying different sets of values.
     *
     * @return the value as it was sent
     */
    public char openInterestTypeRaw() {
        return (char) (buffer.getByte(offset + OPEN_INTEREST_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Instrument to which the open interest applies.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrumentId() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * The product code. This identifies the metal for the instrument.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productCode() {
        return productCodeView.wrap(buffer, offset + PRODUCT_CODE_OFFSET);
    }

    /**
     * The product code. This identifies the metal for the instrument.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long productCodeRaw() {
        return (Codec.getShortBE(buffer, offset + PRODUCT_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Contract to which the instrument belongs.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contractCode() {
        return contractCodeView.wrap(buffer, offset + CONTRACT_CODE_OFFSET);
    }

    /**
     * Constant contract type.
     *
     * @return the value, or null when the protocol declares none for {@link #contractTypeRaw()}
     */
    public ContractType contractType() {
        return ContractType.get(contractTypeRaw());
    }

    /**
     * Constant contract type.
     *
     * @return the value as it was sent
     */
    public char contractTypeRaw() {
        return (char) (buffer.getByte(offset + CONTRACT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Number of open positions expressed in lots.
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("businessDate=").append(businessDate());
        OpenInterestType openInterestType = openInterestType();
        if (openInterestType == null) {
            builder.append(", openInterestType=").append(openInterestTypeRaw());
        }
        else {
            builder.append(", openInterestType=").append(openInterestType.name());
        }
        builder.append(", instrumentId=").append(Long.toUnsignedString(instrumentId()));
        builder.append(", productCode=").append(productCode());
        builder.append(", contractCode=").append(contractCode());
        ContractType contractType = contractType();
        if (contractType == null) {
            builder.append(", contractType=").append(contractTypeRaw());
        }
        else {
            builder.append(", contractType=").append(contractType.name());
        }
        builder.append(", volume=").append(volume());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
