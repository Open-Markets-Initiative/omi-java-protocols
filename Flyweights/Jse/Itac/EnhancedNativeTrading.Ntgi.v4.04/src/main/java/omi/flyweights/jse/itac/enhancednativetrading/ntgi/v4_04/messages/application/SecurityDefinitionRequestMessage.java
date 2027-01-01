package omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.messages.application;

import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.enums.ReferenceInstrumentIdentifier;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.enums.SecurityType;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.types.Codec;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.types.Flyweight;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.types.Message;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.types.TextView;

/**
 * Represents the SecurityDefinitionRequestMessage message from the EnhancedNativeTrading protocol.
 *
 * <p>
 * Allows the client to request an instrument creation intra-day.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityDefinitionRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Definition Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 77;

    /**
     * Where {@link #securityRequestId()} starts, from the message's start.
     */
    public static final int SECURITY_REQUEST_ID_OFFSET = 0;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 10;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 11;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 19;

    /**
     * Where {@link #referenceInstrumentIdentifier()} starts, from the message's start.
     */
    public static final int REFERENCE_INSTRUMENT_IDENTIFIER_OFFSET = 27;

    /**
     * Where {@link #referenceInstrument()} starts, from the message's start.
     */
    public static final int REFERENCE_INSTRUMENT_OFFSET = 28;

    /**
     * Where {@link #referencePrice()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_OFFSET = 53;

    /**
     * The decimal places of {@link #referencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int REFERENCE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #nearMonthType()} starts, from the message's start.
     */
    public static final int NEAR_MONTH_TYPE_OFFSET = 61;

    /**
     * Where {@link #farMonthType()} starts, from the message's start.
     */
    public static final int FAR_MONTH_TYPE_OFFSET = 65;

    /**
     * Where {@link #farMaturityDate()} starts, from the message's start.
     */
    public static final int FAR_MATURITY_DATE_OFFSET = 69;

    private final TextView securityRequestIdView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView referenceInstrumentView = new TextView(25, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityDefinitionRequestMessage() {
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
     * Client specified identifier of the request
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityRequestId() {
        return securityRequestIdView.wrap(buffer, offset + SECURITY_REQUEST_ID_OFFSET);
    }

    /**
     * Type of security
     *
     * @return the value, or null when the protocol declares none for {@link #securityTypeRaw()}
     */
    public SecurityType securityType() {
        return SecurityType.get(securityTypeRaw());
    }

    /**
     * Type of security
     *
     * @return the value as it was sent
     */
    public short securityTypeRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Strike price of the option
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Maturity date in the YYYYMMDD format
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long maturityDate() {
        return Codec.getClock(buffer, offset + MATURITY_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Whether the Reference Instrument carries a symbol or an instrument id
     *
     * @return the value, or null when the protocol declares none for {@link #referenceInstrumentIdentifierRaw()}
     */
    public ReferenceInstrumentIdentifier referenceInstrumentIdentifier() {
        return ReferenceInstrumentIdentifier.get(referenceInstrumentIdentifierRaw());
    }

    /**
     * Whether the Reference Instrument carries a symbol or an instrument id
     *
     * @return the value as it was sent
     */
    public short referenceInstrumentIdentifierRaw() {
        return (short) (buffer.getByte(offset + REFERENCE_INSTRUMENT_IDENTIFIER_OFFSET) & 0xFF);
    }

    /**
     * Identifier of the underlying Symbol or Instrument ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView referenceInstrument() {
        return referenceInstrumentView.wrap(buffer, offset + REFERENCE_INSTRUMENT_OFFSET);
    }

    /**
     * Price the trader intends to submit the trade at
     *
     * @return the raw integer, the value times ten to the power of REFERENCE_PRICE_DECIMALS
     */
    public long referencePrice() {
        return Codec.getLongLE(buffer, offset + REFERENCE_PRICE_OFFSET);
    }

    /**
     * Near month type of the reference instrument
     *
     * @return the value
     */
    public int nearMonthType() {
        return Codec.getIntLE(buffer, offset + NEAR_MONTH_TYPE_OFFSET);
    }

    /**
     * Far month type of the reference instrument
     *
     * @return the value
     */
    public int farMonthType() {
        return Codec.getIntLE(buffer, offset + FAR_MONTH_TYPE_OFFSET);
    }

    /**
     * Far maturity date in the YYYYMMDD format
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long farMaturityDate() {
        return Codec.getClock(buffer, offset + FAR_MATURITY_DATE_OFFSET, 8, "yyyyoodd");
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityRequestId=").append(securityRequestId());
        SecurityType securityType = securityType();
        if (securityType == null) {
            builder.append(", securityType=").append(securityTypeRaw());
        }
        else {
            builder.append(", securityType=").append(securityType.name());
        }
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", maturityDate=");
        Codec.appendText(builder, buffer, offset + MATURITY_DATE_OFFSET, 8);
        ReferenceInstrumentIdentifier referenceInstrumentIdentifier = referenceInstrumentIdentifier();
        if (referenceInstrumentIdentifier == null) {
            builder.append(", referenceInstrumentIdentifier=").append(referenceInstrumentIdentifierRaw());
        }
        else {
            builder.append(", referenceInstrumentIdentifier=").append(referenceInstrumentIdentifier.name());
        }
        builder.append(", referenceInstrument=").append(referenceInstrument());
        builder.append(", referencePrice=").append(referencePrice());
        builder.append(", nearMonthType=").append(nearMonthType());
        builder.append(", farMonthType=").append(farMonthType());
        builder.append(", farMaturityDate=");
        Codec.appendText(builder, buffer, offset + FAR_MATURITY_DATE_OFFSET, 8);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
