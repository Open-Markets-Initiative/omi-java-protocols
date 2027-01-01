package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application;

import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.RiskActionType;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.RiskControlType;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.RiskUserType;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Codec;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Flyweight;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Message;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.TextView;

/**
 * Represents the RiskActionRequestMessage message from the BinaryGateway protocol.
 *
 * <p>
 * Risk Action Request Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RiskActionRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Risk Action Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 246;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 0;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 4;

    /**
     * Where {@link #marketMakerNul()} starts, from the message's start.
     */
    public static final int MARKET_MAKER_NUL_OFFSET = 8;

    /**
     * Where {@link #mpsubid()} starts, from the message's start.
     */
    public static final int MPSUBID_OFFSET = 18;

    /**
     * Where {@link #clearingNumber()} starts, from the message's start.
     */
    public static final int CLEARING_NUMBER_OFFSET = 26;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 31;

    /**
     * Where {@link #riskUserCrd()} starts, from the message's start.
     */
    public static final int RISK_USER_CRD_OFFSET = 39;

    /**
     * Where {@link #riskUserType()} starts, from the message's start.
     */
    public static final int RISK_USER_TYPE_OFFSET = 43;

    /**
     * Where {@link #riskControlType()} starts, from the message's start.
     */
    public static final int RISK_CONTROL_TYPE_OFFSET = 44;

    /**
     * Where {@link #riskActionType()} starts, from the message's start.
     */
    public static final int RISK_ACTION_TYPE_OFFSET = 45;

    /**
     * Where {@link #riskRangeId()} starts, from the message's start.
     */
    public static final int RISK_RANGE_ID_OFFSET = 46;

    private final TextView mpidView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView marketMakerNulView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView mpsubidView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingNumberView = new TextView(5, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RiskActionRequestMessage() {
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
     * Identification number assigned to the security
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Firm Identifier – MPID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Firm Identifier – MPID.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Risk Entity. Options Market Maker identifier – alphanumeric MMID associated with the specified MPID. Populate if applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketMakerNul() {
        return marketMakerNulView.wrap(buffer, offset + MARKET_MAKER_NUL_OFFSET);
    }

    /**
     * Risk Entity – SubID associated with the specified MPID. Populate if applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpsubid() {
        return mpsubidView.wrap(buffer, offset + MPSUBID_OFFSET);
    }

    /**
     * Risk Entity – SubID associated with the specified MPID. Populate if applicable.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpsubidRaw() {
        return (Codec.getIntBE(buffer, offset + MPSUBID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Reserved for future use. Risk Entity – Clearing Number associated with the specified MPID. Populate if applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingNumber() {
        return clearingNumberView.wrap(buffer, offset + CLEARING_NUMBER_OFFSET);
    }

    /**
     * Reserved for future use. Risk Entity – Clearing Number associated with the specified MPID. Populate if applicable.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingNumberRaw() {
        return Codec.getUnsigned5BE(buffer, offset + CLEARING_NUMBER_OFFSET);
    }

    /**
     * Unique ID of the new Order, Cancel/Replace, Cancel, Modify, or Bulk Cancel request as assigned by the firm.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Risk User – CRD of the firm that owns the risk control represented by this message.
     *
     * @return the value
     */
    public long riskUserCrd() {
        return Codec.getIntLE(buffer, offset + RISK_USER_CRD_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Risk User – type of firm that owns the risk control represented by this message. E = Entering Firm, C = Clearing Firm, O = Options Market Maker Firm.
     *
     * @return the value, or null when the protocol declares none for {@link #riskUserTypeRaw()}
     */
    public RiskUserType riskUserType() {
        return RiskUserType.get(riskUserTypeRaw());
    }

    /**
     * Risk User – type of firm that owns the risk control represented by this message. E = Entering Firm, C = Clearing Firm, O = Options Market Maker Firm.
     *
     * @return the value as it was sent
     */
    public char riskUserTypeRaw() {
        return (char) (buffer.getByte(offset + RISK_USER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Risk Control Type enum
     *
     * @return the value, or null when the protocol declares none for {@link #riskControlTypeRaw()}
     */
    public RiskControlType riskControlType() {
        return RiskControlType.get(riskControlTypeRaw());
    }

    /**
     * Risk Control Type enum
     *
     * @return the value as it was sent
     */
    public short riskControlTypeRaw() {
        return (short) (buffer.getByte(offset + RISK_CONTROL_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Risk action to perform, including query, kill switch actions, reinstatement, and symbol-level entity management.
     *
     * @return the value, or null when the protocol declares none for {@link #riskActionTypeRaw()}
     */
    public RiskActionType riskActionType() {
        return RiskActionType.get(riskActionTypeRaw());
    }

    /**
     * Risk action to perform, including query, kill switch actions, reinstatement, and symbol-level entity management.
     *
     * @return the value as it was sent
     */
    public short riskActionTypeRaw() {
        return (short) (buffer.getByte(offset + RISK_ACTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Quantity or price range to which the risk limit is applied. 0=Not Applicable/Optional per RiskControlType, 1..10=[see below]. Range meanings depend on RiskControlType (e.g., ADV buckets for RiskControlType 22; price buckets for RiskControlType 23).
     *
     * @return the value
     */
    public short riskRangeId() {
        return (short) (buffer.getByte(offset + RISK_RANGE_ID_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolId=").append(symbolId());
        builder.append(", mpid=").append(mpid());
        builder.append(", marketMakerNul=").append(marketMakerNul());
        builder.append(", mpsubid=").append(mpsubid());
        builder.append(", clearingNumber=").append(clearingNumber());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", riskUserCrd=").append(riskUserCrd());
        RiskUserType riskUserType = riskUserType();
        if (riskUserType == null) {
            builder.append(", riskUserType=").append(riskUserTypeRaw());
        }
        else {
            builder.append(", riskUserType=").append(riskUserType.name());
        }
        RiskControlType riskControlType = riskControlType();
        if (riskControlType == null) {
            builder.append(", riskControlType=").append(riskControlTypeRaw());
        }
        else {
            builder.append(", riskControlType=").append(riskControlType.name());
        }
        RiskActionType riskActionType = riskActionType();
        if (riskActionType == null) {
            builder.append(", riskActionType=").append(riskActionTypeRaw());
        }
        else {
            builder.append(", riskActionType=").append(riskActionType.name());
        }
        builder.append(", riskRangeId=").append(riskRangeId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
