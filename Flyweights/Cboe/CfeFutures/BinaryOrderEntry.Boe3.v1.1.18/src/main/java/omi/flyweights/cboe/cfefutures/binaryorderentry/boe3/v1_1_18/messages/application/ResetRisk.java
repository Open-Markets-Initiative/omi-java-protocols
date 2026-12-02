package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.messages.application;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.types.Codec;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.types.Flyweight;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.types.Message;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.types.TextView;

/**
 * Represents the ResetRisk message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Reset or release Firm/EFID, Product, or Custom Group Id level lockout conditions resulting from risk profile trips or self-imposed lockouts issued viaMass Cancel Order or Purge Orders messages
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ResetRisk extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reset Risk";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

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
     * Where {@link #productName()} starts, from the message's start.
     */
    public static final int PRODUCT_NAME_OFFSET = 28;

    /**
     * Where {@link #customGroupId()} starts, from the message's start.
     */
    public static final int CUSTOM_GROUP_ID_OFFSET = 34;

    private final TextView riskStatusIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView riskResetView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView productNameView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ResetRisk() {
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
     * Unique identifier for this Reset Risk request
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView riskStatusId() {
        return riskStatusIdView.wrap(buffer, offset + RISK_STATUS_ID_OFFSET);
    }

    /**
     * Single Character Values (Values may be combined) S=Product-level risk/lockout reset (Futures only) F=Firm-level risk/lockout reset (Futures only) C=CustomGroupId lockout reset (Futures only) R=Product-level risk/lockout reset (Options only) I=Firm-level risk/lockout reset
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
     * Used to specify product class (e
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productName() {
        return productNameView.wrap(buffer, offset + PRODUCT_NAME_OFFSET);
    }

    /**
     * Used to group orders for use in mass cancels where multiple orders can be cancelled by specifying a list of CustomGroupIds
     *
     * @return the value
     */
    public int customGroupId() {
        return Codec.getShortLE(buffer, offset + CUSTOM_GROUP_ID_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("riskStatusId=").append(riskStatusId());
        builder.append(", riskReset=").append(riskReset());
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", productName=").append(productName());
        builder.append(", customGroupId=").append(customGroupId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
