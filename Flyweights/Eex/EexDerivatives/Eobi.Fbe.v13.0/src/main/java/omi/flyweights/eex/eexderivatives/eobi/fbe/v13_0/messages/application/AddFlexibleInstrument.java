package omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application;

import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.enums.ExerciseStyle;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.enums.PutOrCall;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.enums.SecurityType;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.enums.SettlMethod;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.types.Codec;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.types.Flyweight;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.types.Message;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.types.TextView;

/**
 * Represents the AddFlexibleInstrument message from the Eobi protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddFlexibleInstrument extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Flexible Instrument";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 88;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 8;

    /**
     * Where {@link #securityDesc()} starts, from the message's start.
     */
    public static final int SECURITY_DESC_OFFSET = 16;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 56;

    /**
     * Where {@link #putOrCall()} starts, from the message's start.
     */
    public static final int PUT_OR_CALL_OFFSET = 57;

    /**
     * Where {@link #exerciseStyle()} starts, from the message's start.
     */
    public static final int EXERCISE_STYLE_OFFSET = 58;

    /**
     * Where {@link #settlMethod()} starts, from the message's start.
     */
    public static final int SETTL_METHOD_OFFSET = 59;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 60;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 64;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #optAttribute()} starts, from the message's start.
     */
    public static final int OPT_ATTRIBUTE_OFFSET = 72;

    /**
     * Where {@link #contractDate()} starts, from the message's start.
     */
    public static final int CONTRACT_DATE_OFFSET = 76;

    /**
     * Where {@link #securityReferenceDataSupplement()} starts, from the message's start.
     */
    public static final int SECURITY_REFERENCE_DATA_SUPPLEMENT_OFFSET = 80;

    private final TextView securityDescView = new TextView(40, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddFlexibleInstrument() {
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
     * Unique instrument identifier
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Matching-engine transaction time in nanoseconds since Unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Security Desc
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityDesc() {
        return securityDescView.wrap(buffer, offset + SECURITY_DESC_OFFSET);
    }

    /**
     * Security Type
     *
     * @return the value, or null when the protocol declares none for {@link #securityTypeRaw()}
     */
    public SecurityType securityType() {
        return SecurityType.get(securityTypeRaw());
    }

    /**
     * Security Type
     *
     * @return the value as it was sent
     */
    public short securityTypeRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TYPE_OFFSET) & 0xFF);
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
    public short putOrCallRaw() {
        return (short) (buffer.getByte(offset + PUT_OR_CALL_OFFSET) & 0xFF);
    }

    /**
     * Exercise Style
     *
     * @return the value, or null when the protocol declares none for {@link #exerciseStyleRaw()}
     */
    public ExerciseStyle exerciseStyle() {
        return ExerciseStyle.get(exerciseStyleRaw());
    }

    /**
     * Exercise Style
     *
     * @return the value as it was sent
     */
    public short exerciseStyleRaw() {
        return (short) (buffer.getByte(offset + EXERCISE_STYLE_OFFSET) & 0xFF);
    }

    /**
     * Settl Method
     *
     * @return the value, or null when the protocol declares none for {@link #settlMethodRaw()}
     */
    public SettlMethod settlMethod() {
        return SettlMethod.get(settlMethodRaw());
    }

    /**
     * Settl Method
     *
     * @return the value as it was sent
     */
    public short settlMethodRaw() {
        return (short) (buffer.getByte(offset + SETTL_METHOD_OFFSET) & 0xFF);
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
     * Strike Price
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Opt Attribute
     *
     * @return the value
     */
    public long optAttribute() {
        return Codec.getIntLE(buffer, offset + OPT_ATTRIBUTE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Contract Date
     *
     * @return the value
     */
    public long contractDate() {
        return Codec.getIntLE(buffer, offset + CONTRACT_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Security Reference Data Supplement
     *
     * @return the value
     */
    public long securityReferenceDataSupplement() {
        return Codec.getIntLE(buffer, offset + SECURITY_REFERENCE_DATA_SUPPLEMENT_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(securityId());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", securityDesc=").append(securityDesc());
        SecurityType securityType = securityType();
        if (securityType == null) {
            builder.append(", securityType=").append(securityTypeRaw());
        }
        else {
            builder.append(", securityType=").append(securityType.name());
        }
        PutOrCall putOrCall = putOrCall();
        if (putOrCall == null) {
            builder.append(", putOrCall=").append(putOrCallRaw());
        }
        else {
            builder.append(", putOrCall=").append(putOrCall.name());
        }
        ExerciseStyle exerciseStyle = exerciseStyle();
        if (exerciseStyle == null) {
            builder.append(", exerciseStyle=").append(exerciseStyleRaw());
        }
        else {
            builder.append(", exerciseStyle=").append(exerciseStyle.name());
        }
        SettlMethod settlMethod = settlMethod();
        if (settlMethod == null) {
            builder.append(", settlMethod=").append(settlMethodRaw());
        }
        else {
            builder.append(", settlMethod=").append(settlMethod.name());
        }
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", optAttribute=").append(optAttribute());
        builder.append(", contractDate=").append(contractDate());
        builder.append(", securityReferenceDataSupplement=").append(securityReferenceDataSupplement());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
