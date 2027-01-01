package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application;

import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.ManualActionType;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.ManualOverride;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.Side;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Codec;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Flyweight;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Message;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.TextView;

/**
 * Represents the ManualActionRequestMessage message from the BinaryGateway protocol.
 *
 * <p>
 * Manual action details initiated by a DMM on the NYSE Trading Floor via DBK GUI.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ManualActionRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Manual Action Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 91;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 8;

    /**
     * Where {@link #introducingBadgeId()} starts, from the message's start.
     */
    public static final int INTRODUCING_BADGE_ID_OFFSET = 12;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 16;

    /**
     * Where {@link #mmid()} starts, from the message's start.
     */
    public static final int MMID_OFFSET = 20;

    /**
     * Where {@link #sess()} starts, from the message's start.
     */
    public static final int SESS_OFFSET = 24;

    /**
     * Where {@link #value()} starts, from the message's start.
     */
    public static final int VALUE_OFFSET = 28;

    /**
     * Where {@link #seq()} starts, from the message's start.
     */
    public static final int SEQ_OFFSET = 32;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 40;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 41;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #dmmRequestedQty()} starts, from the message's start.
     */
    public static final int DMM_REQUESTED_QTY_OFFSET = 49;

    /**
     * Where {@link #dmmAvailableQty()} starts, from the message's start.
     */
    public static final int DMM_AVAILABLE_QTY_OFFSET = 53;

    /**
     * Where {@link #dmmAllocatedQty()} starts, from the message's start.
     */
    public static final int DMM_ALLOCATED_QTY_OFFSET = 57;

    /**
     * Where {@link #ssrFilingPrice()} starts, from the message's start.
     */
    public static final int SSR_FILING_PRICE_OFFSET = 61;

    /**
     * The decimal places of {@link #ssrFilingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int SSR_FILING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #manualOverride()} starts, from the message's start.
     */
    public static final int MANUAL_OVERRIDE_OFFSET = 69;

    /**
     * Where {@link #manualOverrideReason()} starts, from the message's start.
     */
    public static final int MANUAL_OVERRIDE_REASON_OFFSET = 70;

    /**
     * Where {@link #manualActionType()} starts, from the message's start.
     */
    public static final int MANUAL_ACTION_TYPE_OFFSET = 90;

    private final TextView introducingBadgeIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mpidView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView manualOverrideReasonView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ManualActionRequestMessage() {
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
     * Exchange application time.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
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
     * NYSE Floor DMM supervisor badge when ManualOverride is 1 or 2.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView introducingBadgeId() {
        return introducingBadgeIdView.wrap(buffer, offset + INTRODUCING_BADGE_ID_OFFSET);
    }

    /**
     * NYSE Floor DMM supervisor badge when ManualOverride is 1 or 2.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long introducingBadgeIdRaw() {
        return (Codec.getIntBE(buffer, offset + INTRODUCING_BADGE_ID_OFFSET) & 0xFFFFFFFFL);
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
     * This value represents the integer representation of a Market Maker, LMM, SLP, SLMM or DMM, agreed upon between the firm and the Exchange
     *
     * @return the value
     */
    public long mmid() {
        return Codec.getIntLE(buffer, offset + MMID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * 32 bit session id (env_id[31:24], sess_num[23:0])
     *
     * @return the value
     */
    public long sess() {
        return Codec.getIntLE(buffer, offset + SESS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Stream identifier value (stream_type[31:24], user_id[23:8], sub_id[7:0])
     *
     * @return the value
     */
    public long value() {
        return Codec.getIntLE(buffer, offset + VALUE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Message sequence number
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long seq() {
        return Codec.getLongLE(buffer, offset + SEQ_OFFSET);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * 0.000001-999999.999999
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Requested quantity associated with the manual action.
     *
     * @return the value
     */
    public long dmmRequestedQty() {
        return Codec.getIntLE(buffer, offset + DMM_REQUESTED_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * DMM available quantity for auction-related actions.
     *
     * @return the value
     */
    public long dmmAvailableQty() {
        return Codec.getIntLE(buffer, offset + DMM_AVAILABLE_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Allocated quantity for the auction trade.
     *
     * @return the value
     */
    public long dmmAllocatedQty() {
        return Codec.getIntLE(buffer, offset + DMM_ALLOCATED_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sell Short Restriction Filing Price used for the auction; set to 0 if not available.
     *
     * @return the raw integer, the value times ten to the power of SSR_FILING_PRICE_DECIMALS
     */
    public long ssrFilingPrice() {
        return Codec.getLongLE(buffer, offset + SSR_FILING_PRICE_OFFSET);
    }

    /**
     * Indicates whether a DBK GUI manual override occurred.
     *
     * @return the value, or null when the protocol declares none for {@link #manualOverrideRaw()}
     */
    public ManualOverride manualOverride() {
        return ManualOverride.get(manualOverrideRaw());
    }

    /**
     * Indicates whether a DBK GUI manual override occurred.
     *
     * @return the value as it was sent
     */
    public short manualOverrideRaw() {
        return (short) (buffer.getByte(offset + MANUAL_OVERRIDE_OFFSET) & 0xFF);
    }

    /**
     * Optional reason provided for a manual override.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView manualOverrideReason() {
        return manualOverrideReasonView.wrap(buffer, offset + MANUAL_OVERRIDE_REASON_OFFSET);
    }

    /**
     * Type of manual action performed by the DMM.
     *
     * @return the value, or null when the protocol declares none for {@link #manualActionTypeRaw()}
     */
    public ManualActionType manualActionType() {
        return ManualActionType.get(manualActionTypeRaw());
    }

    /**
     * Type of manual action performed by the DMM.
     *
     * @return the value as it was sent
     */
    public short manualActionTypeRaw() {
        return (short) (buffer.getByte(offset + MANUAL_ACTION_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", introducingBadgeId=").append(introducingBadgeId());
        builder.append(", mpid=").append(mpid());
        builder.append(", mmid=").append(mmid());
        builder.append(", sess=").append(sess());
        builder.append(", value=").append(value());
        builder.append(", seq=").append(Long.toUnsignedString(seq()));
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", price=").append(price());
        builder.append(", dmmRequestedQty=").append(dmmRequestedQty());
        builder.append(", dmmAvailableQty=").append(dmmAvailableQty());
        builder.append(", dmmAllocatedQty=").append(dmmAllocatedQty());
        builder.append(", ssrFilingPrice=").append(ssrFilingPrice());
        ManualOverride manualOverride = manualOverride();
        if (manualOverride == null) {
            builder.append(", manualOverride=").append(manualOverrideRaw());
        }
        else {
            builder.append(", manualOverride=").append(manualOverride.name());
        }
        builder.append(", manualOverrideReason=").append(manualOverrideReason());
        ManualActionType manualActionType = manualActionType();
        if (manualActionType == null) {
            builder.append(", manualActionType=").append(manualActionTypeRaw());
        }
        else {
            builder.append(", manualActionType=").append(manualActionType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
