package omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_14.messages.application;

import omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_14.types.Codec;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_14.types.Flyweight;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_14.types.Message;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_14.types.TextView;

/**
 * Represents the ResetRiskUsEquitiesV message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Reset or release Firm, Symbol, or Risk Group ID level lockout conditions resulting from risk profile trips or self-imposed lockouts issued via Purge Orders messages
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ResetRiskUsEquitiesV extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reset Risk Us Equities V";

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
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 28;

    /**
     * Where {@link #targetMatchingUnit()} starts, from the message's start.
     */
    public static final int TARGET_MATCHING_UNIT_OFFSET = 36;

    /**
     * Where {@link #riskGroupId()} starts, from the message's start.
     */
    public static final int RISK_GROUP_ID_OFFSET = 37;

    private final TextView riskStatusIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView riskResetView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ResetRiskUsEquitiesV() {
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
     * For use by customers to release MPID, symbol or RiskGroupID level lockout conditions resulting from self-imposed lockouts issued via Purge Orders messages
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView riskReset() {
        return riskResetView.wrap(buffer, offset + RISK_RESET_OFFSET);
    }

    /**
     * MPID that will clear the trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * Entire Cboe format
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Matching unit number the Purge Orders message will be sent toward
     *
     * @return the value
     */
    public short targetMatchingUnit() {
        return (short) (buffer.getByte(offset + TARGET_MATCHING_UNIT_OFFSET) & 0xFF);
    }

    /**
     * Used to group orders for use in Purge Orders messages where multiple orders can be cancelled by specifying a list of RiskGroupIDs
     *
     * @return the value
     */
    public int riskGroupId() {
        return Codec.getShortLE(buffer, offset + RISK_GROUP_ID_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("riskStatusId=").append(riskStatusId());
        builder.append(", riskReset=").append(riskReset());
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", symbol=").append(symbol());
        builder.append(", targetMatchingUnit=").append(targetMatchingUnit());
        builder.append(", riskGroupId=").append(riskGroupId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
