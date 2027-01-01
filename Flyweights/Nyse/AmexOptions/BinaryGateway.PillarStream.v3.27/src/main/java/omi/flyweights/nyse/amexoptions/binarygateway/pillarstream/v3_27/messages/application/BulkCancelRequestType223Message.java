package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.messages.application;

import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.BulkAction;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.CancelScope;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.SideU;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Codec;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Flyweight;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Message;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.TextView;

/**
 * Represents the BulkCancelRequestType223Message message from the BinaryGateway protocol.
 *
 * <p>
 * Request to cancel orders and/or market maker quotes in bulk based on specified criteria
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BulkCancelRequestType223Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bulk Cancel Request Type 223 Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 61;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 0;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 4;

    /**
     * Where {@link #marketMaker()} starts, from the message's start.
     */
    public static final int MARKET_MAKER_OFFSET = 8;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 18;

    /**
     * Where {@link #mmSentTime()} starts, from the message's start.
     */
    public static final int MM_SENT_TIME_OFFSET = 26;

    /**
     * Where {@link #sideU()} starts, from the message's start.
     */
    public static final int SIDE_U_OFFSET = 34;

    /**
     * Where {@link #groupId()} starts, from the message's start.
     */
    public static final int GROUP_ID_OFFSET = 35;

    /**
     * Where {@link #targetCancelUsername()} starts, from the message's start.
     */
    public static final int TARGET_CANCEL_USERNAME_OFFSET = 39;

    /**
     * Where {@link #bulkAction()} starts, from the message's start.
     */
    public static final int BULK_ACTION_OFFSET = 55;

    /**
     * Where {@link #cancelScope()} starts, from the message's start.
     */
    public static final int CANCEL_SCOPE_OFFSET = 56;

    /**
     * Where {@link #targetCancelMpid()} starts, from the message's start.
     */
    public static final int TARGET_CANCEL_MPID_OFFSET = 57;

    private final TextView mpidView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView marketMakerView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView targetCancelUsernameView = new TextView(16, (byte) ' ', false, true);

    private final TextView targetCancelMpidView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BulkCancelRequestType223Message() {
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
     * Identifier of the security; both sides of a cross must match
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Firm identifier; must match original order on cancel/replace
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Firm identifier; must match original order on cancel/replace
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
     * Market maker identifier required for market maker capacity
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketMaker() {
        return marketMakerView.wrap(buffer, offset + MARKET_MAKER_OFFSET);
    }

    /**
     * Client order identifier unique per Username and MPID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Customer-provided sending time in nanoseconds since epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long mmSentTime() {
        return Codec.getLongLE(buffer, offset + MM_SENT_TIME_OFFSET);
    }

    /**
     * Optional side change; zero indicates no change
     *
     * @return the value, or null when the protocol declares none for {@link #sideURaw()}
     */
    public SideU sideU() {
        return SideU.get(sideURaw());
    }

    /**
     * Optional side change; zero indicates no change
     *
     * @return the value as it was sent
     */
    public short sideURaw() {
        return (short) (buffer.getByte(offset + SIDE_U_OFFSET) & 0xFF);
    }

    /**
     * User-defined takedown group applied to all quotes in the message
     *
     * @return the value
     */
    public long groupId() {
        return Codec.getIntLE(buffer, offset + GROUP_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Optional username to scope cancellations to a specific session
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView targetCancelUsername() {
        return targetCancelUsernameView.wrap(buffer, offset + TARGET_CANCEL_USERNAME_OFFSET);
    }

    /**
     * Specifies cancel, block and cancel, or unblock action
     *
     * @return the value, or null when the protocol declares none for {@link #bulkActionRaw()}
     */
    public BulkAction bulkAction() {
        return BulkAction.get(bulkActionRaw());
    }

    /**
     * Specifies cancel, block and cancel, or unblock action
     *
     * @return the value as it was sent
     */
    public short bulkActionRaw() {
        return (short) (buffer.getByte(offset + BULK_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Specifies whether orders, quotes, or both are affected
     *
     * @return the value, or null when the protocol declares none for {@link #cancelScopeRaw()}
     */
    public CancelScope cancelScope() {
        return CancelScope.get(cancelScopeRaw());
    }

    /**
     * Specifies whether orders, quotes, or both are affected
     *
     * @return the value as it was sent
     */
    public short cancelScopeRaw() {
        return (short) (buffer.getByte(offset + CANCEL_SCOPE_OFFSET) & 0xFF);
    }

    /**
     * Optional MPID to scope cancellations to a specific firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView targetCancelMpid() {
        return targetCancelMpidView.wrap(buffer, offset + TARGET_CANCEL_MPID_OFFSET);
    }

    /**
     * Optional MPID to scope cancellations to a specific firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long targetCancelMpidRaw() {
        return (Codec.getIntBE(buffer, offset + TARGET_CANCEL_MPID_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolId=").append(symbolId());
        builder.append(", mpid=").append(mpid());
        builder.append(", marketMaker=").append(marketMaker());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", mmSentTime=").append(mmSentTime());
        SideU sideU = sideU();
        if (sideU == null) {
            builder.append(", sideU=").append(sideURaw());
        }
        else {
            builder.append(", sideU=").append(sideU.name());
        }
        builder.append(", groupId=").append(groupId());
        builder.append(", targetCancelUsername=").append(targetCancelUsername());
        BulkAction bulkAction = bulkAction();
        if (bulkAction == null) {
            builder.append(", bulkAction=").append(bulkActionRaw());
        }
        else {
            builder.append(", bulkAction=").append(bulkAction.name());
        }
        CancelScope cancelScope = cancelScope();
        if (cancelScope == null) {
            builder.append(", cancelScope=").append(cancelScopeRaw());
        }
        else {
            builder.append(", cancelScope=").append(cancelScope.name());
        }
        builder.append(", targetCancelMpid=").append(targetCancelMpid());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
