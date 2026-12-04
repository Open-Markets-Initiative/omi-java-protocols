package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.types.TextView;

/**
 * Represents the ResetRiskMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Reset or release Firm, Risk Root, or Custom Group ID level lockout conditions resulting from risk profile trips or self-imposed lockouts issued via Cancel Order or Purge Orders messages
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ResetRiskMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reset Risk Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 39;

    /**
     * Where {@link #riskStatusId()} starts, from the message's start.
     */
    public static final int RISK_STATUS_ID_OFFSET = 0;

    /**
     * Where {@link #riskReset()} starts, from the message's start.
     */
    public static final int RISK_RESET_OFFSET = 16;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 24;

    /**
     * Where {@link #riskRoot()} starts, from the message's start.
     */
    public static final int RISK_ROOT_OFFSET = 28;

    /**
     * Where {@link #targetMatchingUnit()} starts, from the message's start.
     */
    public static final int TARGET_MATCHING_UNIT_OFFSET = 34;

    /**
     * Where {@link #customGroupId()} starts, from the message's start.
     */
    public static final int CUSTOM_GROUP_ID_OFFSET = 35;

    /**
     * Where {@link #scratchPad()} starts, from the message's start.
     */
    public static final int SCRATCH_PAD_OFFSET = 37;

    private final TextView riskStatusIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView riskResetView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView riskRootView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ResetRiskMessage() {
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
     * User defined identifier of a Reset Risk message
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView riskStatusId() {
        return riskStatusIdView.wrap(buffer, offset + RISK_STATUS_ID_OFFSET);
    }

    /**
     * For use by customers using Cboe's Risk Management tools to reset or release EFID Group, EFID, Risk Root, or Custom Group ID level lockout conditions resulting from risk profile trips or self-imposed lockouts issued via Cancel Orderor Purge Orders messages
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView riskReset() {
        return riskResetView.wrap(buffer, offset + RISK_RESET_OFFSET);
    }

    /**
     * EFID that will clear the trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * The underlying symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView riskRoot() {
        return riskRootView.wrap(buffer, offset + RISK_ROOT_OFFSET);
    }

    /**
     * Matching unit to which the message is to be directed
     *
     * @return the value
     */
    public short targetMatchingUnit() {
        return (short) (buffer.getByte(offset + TARGET_MATCHING_UNIT_OFFSET) & 0xFF);
    }

    /**
     * Used to group orders for use inPurge Ordersmessages where multiple orders can be cancelled by specifying a list of CustomGroupIds
     *
     * @return the value
     */
    public int customGroupId() {
        return Codec.getShortLE(buffer, offset + CUSTOM_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Field ignored by Cboe (any value is accepted)
     *
     * @return the value
     */
    public int scratchPad() {
        return Codec.getShortLE(buffer, offset + SCRATCH_PAD_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("riskStatusId=").append(riskStatusId());
        builder.append(", riskReset=").append(riskReset());
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", riskRoot=").append(riskRoot());
        builder.append(", targetMatchingUnit=").append(targetMatchingUnit());
        builder.append(", customGroupId=").append(customGroupId());
        builder.append(", scratchPad=").append(scratchPad());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
